package model;

public class SistemaLocacao {

    private final ClienteBanco clienteBanco = new ClienteBanco();
    private final VeiculoBanco veiculoBanco = new VeiculoBanco();
    private final LocacaoBanco locacaoBanco = new LocacaoBanco();



//implementação Registrar locação (Alex)
    public Locacao registrarLocacao(long idCliente, String placa, int dias){

        Cliente cliente = clienteBanco.buscarPorId(idCliente);
        if(cliente == null){
            throw new RegraNegocioException("cliente não encontrado.");
        }
        Veiculo veiculo = buscarVeiculoPorPlaca(placa);
        if(veiculo == null){
            throw new RegraNegocioException("veiculo não encontrado.");
        }
        if(!veiculo.isDisponivel()){
            throw new RegraNegocioException("o veículo não está disponível.");
        }
        Locacao locacao = new Locacao(cliente, veiculo, dias );
        locacaoBanco.salvar(locacao);
        return locacao;
    }
}
