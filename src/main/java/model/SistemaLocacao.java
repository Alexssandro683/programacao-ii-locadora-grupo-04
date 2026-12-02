package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SistemaLocacao {

    private final ClienteBanco clienteBanco = new ClienteBanco();
    private final VeiculoBanco veiculoBanco = new VeiculoBanco();
    private final LocacaoBanco locacaoBanco = new LocacaoBanco();

    // Clientes: (Karla)
    public Cliente cadastrarCliente(String nome, String cpf) {
        Cliente cliente = new Cliente(nome, cpf);

        if (clienteBanco.buscarPorCpf(cliente.getCpf()) != null) {
            throw new RegraNegocioException("Já existe um cliente cadastrado com esse CPF.");
        }

        clienteBanco.salvar(cliente);
        return cliente;
    }

    public Cliente buscarClientePorCpf(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            throw new RegraNegocioException("Informe o CPF.");
        }

        String cpfLimpo = cpf.replaceAll("[^0-9]", "");

        if (cpfLimpo.length() != 11) {
            throw new RegraNegocioException("O CPF deve possuir 11 números.");
        }

        return clienteBanco.buscarPorCpf(cpfLimpo);
    }

    public List<Cliente> listarClientes() {
        return clienteBanco.listarTodos();
    }

    // Operações de veículos (Nicolas)
    public Veiculo cadastrarVeiculo(String tipo, String placa, String modelo, double diaria) {
        if (tipo == null || tipo.isBlank()) {
            throw new RegraNegocioException("Informe o tipo de veículo.");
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
                throw new RegraNegocioException("Tipo de veículo inválido.");
        }

        if (buscarVeiculoPorPlaca(veiculo.getPlaca()) != null) {
            throw new RegraNegocioException("Já existe um veículo cadastrado com essa placa.");
        }

        veiculoBanco.salvar(veiculo);
        return veiculo;
    }

    public Veiculo buscarVeiculoPorPlaca(String placa) {
        if (placa == null || placa.isBlank()) {
            throw new RegraNegocioException("Informe a placa.");
        }

        String placaLimpa = placa.trim().replace("-", "").toUpperCase(Locale.ROOT);

        return veiculoBanco.buscarPorPlaca(placaLimpa);
    }

    public List<Veiculo> listarVeiculos() {
        return veiculoBanco.listarTodos();
    }

    // Registro de locação (Alex)
    public Locacao registrarLocacao(long idCliente, String placa, int dias) {
        Cliente cliente = clienteBanco.buscarPorId(idCliente);

        if (cliente == null) {
            throw new RegraNegocioException("Cliente não encontrado.");
        }

        Veiculo veiculo = buscarVeiculoPorPlaca(placa);

        if (veiculo == null) {
            throw new RegraNegocioException("Veículo não encontrado.");
        }

        if (!veiculo.isDisponivel()) {
            throw new RegraNegocioException("O veículo não está disponível.");
        }

        Locacao locacao = new Locacao(cliente, veiculo, dias);
        locacaoBanco.salvar(locacao);

        return locacao;
    }

    // Devoluções e consultas de locações (Jair)

    // Buscar locação por ID
    public Locacao buscarLocacaoPorId(long id) {
        for (Locacao locacao : listarLocacoes()) {
            if (locacao.getId() == id) {
                return locacao;
            }
        }
        return null;
    }

    // Devolução do veículo
    public void devolverVeiculo(String placa) {
        Veiculo veiculo = buscarVeiculoPorPlaca(placa);

        if (veiculo == null) {
            throw new RegraNegocioException("Veículo não encontrado.");
        }

        Locacao locacao = locacaoBanco.buscarAtivaPorVeiculo(veiculo.getId());

        if (locacao == null) {
            throw new RegraNegocioException("Este veículo não possui uma locação ativa.");
        }

        locacaoBanco.encerrar(locacao);
    }

    // Listar todas as locações
    public List<Locacao> listarLocacoes() {
        return locacaoBanco.listarTodas();
    }

    // Listar as locações ativas
    public List<Locacao> listarLocacoesAtivas() {
        List<Locacao> ativas = new ArrayList<>();

        for (Locacao locacao : listarLocacoes()) {
            if (locacao.isAtiva()) {
                ativas.add(locacao);
            }
        }
        return ativas;
    }

    // Listar as locações encerradas
    public List<Locacao> listarLocacoesEncerradas() {
        List<Locacao> encerradas = new ArrayList<>();

        for (Locacao locacao : listarLocacoes()) {
            if (!locacao.isAtiva()) {
                encerradas.add(locacao);
            }
        }
        return encerradas;
    }
}