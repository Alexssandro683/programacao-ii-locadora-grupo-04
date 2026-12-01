package model;
import java.util.ArrayList;
import java.util.List;

public class SistemaLocacao {

    private final ClienteBanco clienteBanco = new ClienteBanco();
    private final VeiculoBanco veiculoBanco = new VeiculoBanco();
    private final LocacaoBanco locacaoBanco = new LocacaoBanco();


    //Buscar locação por ID
    public Locacao buscarLocacaoPorId(long id) {
        for (Locacao locacao : listarLocacoes()) {
            if (locacao.getId() == id) {
                return locacao;
            }
        }
        return null;
    }

    //Devolução do veículo
    public void devolverVeiculo(String placa) {
        Veiculo veiculo = veiculoBanco.buscarPorPlaca(placa.trim().toUpperCase());

        if (veiculo == null) {
            throw new RegraNegocioException("Veículo não encontrado.");
        }

        Locacao locacao = locacaoBanco.buscarAtivaPorVeiculo(veiculo.getId());

        if (locacao == null) {
            throw new RegraNegocioException("Este veículo não possui uma locação ativa.");
        }

        locacaoBanco.encerrar(locacao);
    }

    //Listar todas as locações
    public List<Locacao> listarLocacoes() {
        return locacaoBanco.listarTodas();
    }

    //Listar as locações ativas
    public List<Locacao> listarLocacoesAtivas() {
        List<Locacao> ativas = new ArrayList<>();

        for (Locacao locacao : listarLocacoes()) {
            if (locacao.isAtiva()) {
                ativas.add(locacao);
            }
        }
        return ativas;
    }

    //Listar as locações encerradas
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
