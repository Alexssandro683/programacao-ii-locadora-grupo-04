package model;

import java.util.List;
import java.util.Locale;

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

    // Cadastro de veículos
    public Veiculo cadastrarVeiculo(String tipo, String placa,
                                    String modelo, double diaria) {

        if (tipo == null || tipo.isBlank()) {
            throw new RegraNegocioException(
                    "Informe o tipo de veículo."
            );
        }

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
                throw new RegraNegocioException(
                        "Tipo de veículo inválido."
                );
        }

        if (buscarVeiculoPorPlaca(veiculo.getPlaca()) != null) {
            throw new RegraNegocioException(
                    "Já existe um veículo cadastrado com essa placa."
            );
        }

        veiculoBanco.salvar(veiculo);

        return veiculo;
    }

    public Veiculo buscarVeiculoPorPlaca(String placa) {

        if (placa == null || placa.isBlank()) {
            throw new RegraNegocioException("Informe a placa.");
        }

        String placaLimpa = placa.trim()
                .replace("-", "")
                .toUpperCase(Locale.ROOT);

        return veiculoBanco.buscarPorPlaca(placaLimpa);
    }

    public List<Veiculo> listarVeiculos() {
        return veiculoBanco.listarTodos();
    }
}
