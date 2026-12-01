package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClienteBanco {

    private final ConexaoBanco banco = new ConexaoBanco();

    public void salvar(Cliente cliente) {
        String sql = "INSERT INTO cliente (nome, cpf) VALUES (?, ?)";

        try (Connection conexao = banco.conectar();
             PreparedStatement comando = conexao.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            comando.setString(1, cliente.getNome());
            comando.setString(2, cliente.getCpf());

            comando.executeUpdate();

            try (ResultSet resultado = comando.getGeneratedKeys()) {
                if (resultado.next()) {
                    cliente.atribuirId(
                            resultado.getLong("id_cliente")
                    );
                } else {
                    throw new SQLException(
                            "O banco não retornou o ID do cliente."
                    );
                }
            }

        } catch (SQLException erro) {
            if ("23505".equals(erro.getSQLState())) {
                throw new RegraNegocioException(
                        "Já existe um cliente com esse CPF."
                );
            }

            throw new BancoException(
                    "Não foi possível cadastrar o cliente.",
                    erro
            );
        }
    }

    public Cliente buscarPorCpf(String cpf) {
        String sql = "SELECT * FROM cliente WHERE cpf = ?";

        try (Connection conexao = banco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, cpf);

            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    return montarCliente(resultado);
                }

                return null;
            }

        } catch (SQLException erro) {
            throw new BancoException(
                    "Não foi possível buscar o cliente pelo CPF.",
                    erro
            );
        }
    }

    public Cliente buscarPorId(long id) {
        String sql = "SELECT * FROM cliente WHERE id_cliente = ?";

        try (Connection conexao = banco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setLong(1, id);

            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    return montarCliente(resultado);
                }

                return null;
            }

        } catch (SQLException erro) {
            throw new BancoException(
                    "Não foi possível buscar o cliente pelo ID.",
                    erro
            );
        }
    }

    public List<Cliente> listarTodos() {
        String sql = "SELECT * FROM cliente ORDER BY id_cliente";

        List<Cliente> clientes = new ArrayList<>();

        try (Connection conexao = banco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                Cliente cliente = montarCliente(resultado);
                clientes.add(cliente);
            }

            return clientes;

        } catch (SQLException erro) {
            throw new BancoException(
                    "Não foi possível listar os clientes.",
                    erro
            );
        }
    }

    private Cliente montarCliente(ResultSet resultado)
            throws SQLException {

        String nome = resultado.getString("nome");
        String cpf = resultado.getString("cpf");

        Cliente cliente = new Cliente(nome, cpf);

        cliente.atribuirId(resultado.getLong("id_cliente"));

        return cliente;
    }
}