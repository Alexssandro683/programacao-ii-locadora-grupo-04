package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VeiculoBanco {

    private final ConexaoBanco banco = new ConexaoBanco();

    public void salvar(Veiculo veiculo) {
        String sql = """
                INSERT INTO veiculo
                    (placa, modelo, valor_diaria, tipo, disponivel)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conexao = banco.conectar();
             PreparedStatement comando = conexao.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            comando.setString(1, veiculo.getPlaca());
            comando.setString(2, veiculo.getModelo());
            comando.setDouble(3, veiculo.getValorDiaria());
            comando.setString(4, veiculo.getTipo());
            comando.setBoolean(5, veiculo.isDisponivel());

            comando.executeUpdate();

            try (ResultSet resultado = comando.getGeneratedKeys()) {
                if (resultado.next()) {
                    veiculo.definirId(
                            resultado.getLong("id_veiculo")
                    );
                } else {
                    throw new SQLException(
                            "O banco não retornou o ID do veículo."
                    );
                }
            }

        } catch (SQLException erro) {
            if ("23505".equals(erro.getSQLState())) {
                throw new RegraNegocioException(
                        "Já existe um veículo com essa placa."
                );
            }

            throw new BancoException(
                    "Não foi possível cadastrar o veículo.",
                    erro
            );
        }
    }

    public Veiculo buscarPorPlaca(String placa) {
        String sql = "SELECT * FROM veiculo WHERE placa = ?";

        try (Connection conexao = banco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, placa);

            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    return montarVeiculo(resultado);
                }

                return null;
            }

        } catch (SQLException erro) {
            throw new BancoException(
                    "Não foi possível buscar o veículo.",
                    erro
            );
        }
    }

    public List<Veiculo> listarTodos() {
        String sql = "SELECT * FROM veiculo ORDER BY id_veiculo";

        List<Veiculo> veiculos = new ArrayList<>();

        try (Connection conexao = banco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                Veiculo veiculo = montarVeiculo(resultado);
                veiculos.add(veiculo);
            }

            return veiculos;

        } catch (SQLException erro) {
            throw new BancoException(
                    "Não foi possível listar os veículos.",
                    erro
            );
        }
    }


    static Veiculo montarVeiculo(ResultSet resultado)
            throws SQLException {

        String tipo = resultado.getString("tipo");
        String placa = resultado.getString("placa");
        String modelo = resultado.getString("modelo");
        double diaria = resultado.getDouble("valor_diaria");

        Veiculo veiculo;

        switch (tipo) {
            case "CARRO":
                veiculo = new Carro(placa, modelo, diaria);
                break;

            case "MOTO":
                veiculo = new Moto(placa, modelo, diaria);
                break;

            case "VAN":
                veiculo = new Van(placa, modelo, diaria);
                break;

            case "QUADRICICLO":
                veiculo = new Quadriciclo(placa, modelo, diaria);
                break;

            default:
                throw new SQLException(
                        "Tipo de veículo inválido no banco."
                );
        }

        veiculo.definirId(resultado.getLong("id_veiculo"));

        if (!resultado.getBoolean("disponivel")) {
            veiculo.ocupar();
        }

        return veiculo;
    }
}
