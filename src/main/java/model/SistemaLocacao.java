package model;
import java.util.List;

public class SistemaLocacao {

    private final ClienteBanco clienteBanco = new ClienteBanco();
    private final VeiculoBanco veiculoBanco = new VeiculoBanco();
    private final LocacaoBanco locacaoBanco = new LocacaoBanco();

    public Cliente cadastrarCliente(String nome, String cpf){

        Cliente cliente = new Cliente(nome, cpf);

        if (clienteBanco.buscarPorCpf(cliente.getCpf()) != null){
            throw new RegraNegocioException("Já existe um cliente cadastrado com esse CPF.");
        }
        clienteBanco.salvar(cliente);

        return cliente;
    }

    public Cliente buscarClientePorCpf(String cpf){

        if (cpf == null || cpf.isBlank()){
            throw new RegraNegocioException("Informe o CPF.");
        }

        String cpfLimpo = cpf.replaceAll("[^0-9]", "");

        if (cpfLimpo.length() != 11){
            throw new RegraNegocioException("O CPF deve possuir 11 números.");
        }
        return clienteBanco.buscarPorCpf(cpfLimpo);
    }

    public List<Cliente> listarClientes(){
        return clienteBanco.listarTodos();
    }


}
