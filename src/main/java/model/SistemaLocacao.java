package model;
import java.util.List;
import java.util.Locale;

public class SistemaLocacao {


    private final ClienteBanco clienteBanco = new ClienteBanco();
    private final VeiculoBanco veiculoBanco = new VeiculoBanco();
    private final LocacaoBanco locacaoBanco = new LocacaoBanco();

    // Nicolas: cadastro de veículos
    public Veiculo cadastrarVeiculo(String tipo, String placa,
                                    String modelo, double diaria) {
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
            throw new RegraNegocioException(
                    "Já existe um veículo cadastrado com essa placa."
            );
        }

        veiculoBanco.salvar(veiculo);
        return veiculo;
    }

    // Nicolas: busca de veículos pela placa
    public Veiculo buscarVeiculoPorPlaca(String placa) {
        if (placa == null || placa.isBlank()) {
            throw new RegraNegocioException("Informe a placa.");
        }

        String placaLimpa = placa.trim()
                .replace("-", "")
                .toUpperCase(Locale.ROOT);

        return veiculoBanco.buscarPorPlaca(placaLimpa);
    }

    // Nicolas: listagem de veículos
    public List<Veiculo> listarVeiculos() {
        return veiculoBanco.listarTodos();
    }

    // Alex: registro de locação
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
}
