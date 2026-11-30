package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LocacaoBanco {

    private final ConexaoBanco banco = new ConexaoBanco();

    public void salvar(Locacao locacao) {
        try (Connection conexao = banco.conectar()) {
            conexao.setAutoCommit(false);

            long idGerado;

            try {
                long idVeiculo = locacao.getVeiculo().getId();

                bloquearVeiculo(conexao, idVeiculo);

                if (!estaDisponivel(conexao, idVeiculo)) {
                    throw new RegraNegocioException(
                            "O veículo já está ocupado."
                    );
                }

                idGerado = inserirLocacao(conexao, locacao);

                atualizarDisponibilidade(conexao, idVeiculo, false);

                conexao.commit();

            } catch (SQLException | RuntimeException erro) {
                desfazer(conexao, erro);
                throw erro;
            }

            locacao.atribuirId(idGerado);
            locacao.getVeiculo().ocupar();

        } catch (SQLException erro) {
            if ("23505".equals(erro.getSQLState())) {
                throw new RegraNegocioException(
                        "O veículo já possui uma locação ativa."
                );
            }

            throw new BancoException(
                    "Não foi possível registrar a locação.",
                    erro
            );
        }
    }

    public void encerrar(Locacao locacao) {
        try (Connection conexao = banco.conectar()) {
            conexao.setAutoCommit(false);

            try {
                long idVeiculo = locacao.getVeiculo().getId();

                bloquearVeiculo(conexao, idVeiculo);

                String sql = """
                        UPDATE locacao
                        SET ativa = FALSE
                        WHERE id_locacao = ? AND ativa = TRUE
                        """;

                try (PreparedStatement comando =
                             conexao.prepareStatement(sql)) {

                    comando.setLong(1, locacao.getId());

                    if (comando.executeUpdate() != 1) {
                        throw new RegraNegocioException(
                                "Esta locação já foi encerrada."
                        );
                    }
                }

                atualizarDisponibilidade(conexao, idVeiculo, true);

                conexao.commit();

            } catch (SQLException | RuntimeException erro) {
                desfazer(conexao, erro);
                throw erro;
            }

            locacao.encerrar();

            if (!locacao.getVeiculo().isDisponivel()) {
                locacao.getVeiculo().liberar();
            }

        } catch (SQLException erro) {
            throw new BancoException(
                    "Não foi possível devolver o veículo.",
                    erro
            );
        }
    }

    public Locacao buscarAtivaPorVeiculo(long idVeiculo) {
        List<Locacao> locacoes = consultar(
                "WHERE l.id_veiculo = ? AND l.ativa = TRUE",
                idVeiculo
        );

        if (locacoes.isEmpty()) {
            return null;
        }

        return locacoes.get(0);
    }

    public List<Locacao> listarTodas() {
        return consultar("", null);
    }

    private List<Locacao> consultar(String filtro, Long idVeiculo) {
        String sql = """
                SELECT
                    l.id_locacao,
                    l.dias_contratados,
                    l.valor_total,
                    l.ativa,
                    c.id_cliente,
                    c.nome,
                    c.cpf,
                    v.id_veiculo,
                    v.placa,
                    v.modelo,
                    v.valor_diaria,
                    v.tipo,
                    v.disponivel
                FROM locacao l
                JOIN cliente c ON c.id_cliente = l.id_cliente
                JOIN veiculo v ON v.id_veiculo = l.id_veiculo
                """ + filtro + " ORDER BY l.id_locacao";

        List<Locacao> locacoes = new ArrayList<>();

        try (Connection conexao = banco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            if (idVeiculo != null) {
                comando.setLong(1, idVeiculo);
            }

            try (ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {
                    Locacao locacao = montarLocacao(resultado);
                    locacoes.add(locacao);
                }
            }

            return locacoes;

        } catch (SQLException erro) {
            throw new BancoException(
                    "Não foi possível consultar as locações.",
                    erro
            );
        }
    }

    private Locacao montarLocacao(ResultSet resultado)
            throws SQLException {

        Cliente cliente = new Cliente(
                resultado.getString("nome"),
                resultado.getString("cpf")
        );

        cliente.atribuirId(resultado.getLong("id_cliente"));

        Veiculo veiculo = VeiculoBanco.montarVeiculo(resultado);

        return new Locacao(
                resultado.getLong("id_locacao"),
                cliente,
                veiculo,
                resultado.getInt("dias_contratados"),
                resultado.getDouble("valor_total"),
                resultado.getBoolean("ativa")
        );
    }

    private long inserirLocacao(
            Connection conexao, Locacao locacao) throws SQLException {

        String sql = """
                INSERT INTO locacao
                    (id_cliente, id_veiculo, dias_contratados, valor_total)
                VALUES (?, ?, ?, ?)
                """;

        try (PreparedStatement comando = conexao.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            comando.setLong(1, locacao.getCliente().getId());
            comando.setLong(2, locacao.getVeiculo().getId());
            comando.setInt(3, locacao.getDiasContratados());
            comando.setDouble(4, locacao.getValorTotal());

            comando.executeUpdate();

            try (ResultSet resultado = comando.getGeneratedKeys()) {
                if (resultado.next()) {
                    return resultado.getLong("id_locacao");
                }

                throw new SQLException(
                        "O banco não retornou o ID da locação."
                );
            }
        }
    }

    private void bloquearVeiculo(
            Connection conexao, long idVeiculo) throws SQLException {

        String sql = """
                SELECT id_veiculo
                FROM veiculo
                WHERE id_veiculo = ?
                FOR UPDATE
                """;

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setLong(1, idVeiculo);

            try (ResultSet resultado = comando.executeQuery()) {
                if (!resultado.next()) {
                    throw new RegraNegocioException(
                            "Veículo não encontrado."
                    );
                }
            }
        }
    }

    private boolean estaDisponivel(
            Connection conexao, long idVeiculo) throws SQLException {

        String sql = """
                SELECT disponivel
                FROM veiculo
                WHERE id_veiculo = ?
                """;

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setLong(1, idVeiculo);

            try (ResultSet resultado = comando.executeQuery()) {
                if (!resultado.next()) {
                    throw new RegraNegocioException(
                            "Veículo não encontrado."
                    );
                }

                return resultado.getBoolean("disponivel");
            }
        }
    }

    private void atualizarDisponibilidade(
            Connection conexao,
            long idVeiculo,
            boolean disponivel) throws SQLException {

        String sql = """
                UPDATE veiculo
                SET disponivel = ?
                WHERE id_veiculo = ?
                """;

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setBoolean(1, disponivel);
            comando.setLong(2, idVeiculo);

            if (comando.executeUpdate() != 1) {
                throw new SQLException(
                        "Não foi possível atualizar a disponibilidade."
                );
            }
        }
    }

    private void desfazer(Connection conexao, Exception erroOriginal) {
        try {
            conexao.rollback();

        } catch (SQLException erroAoDesfazer) {
            erroOriginal.addSuppressed(erroAoDesfazer);
        }
    }
}
