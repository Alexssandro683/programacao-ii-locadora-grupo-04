package application;
import model.Locacao;
import model.Cliente;
import model.Veiculo;
import model.SistemaLocacao;
import model.RegraNegocioException;
import java.util.List;
import java.util.Scanner;

public class MenuLocacoes {

        public static void exibirLocacao(Locacao locacao) {

            Cliente cliente = locacao.getCliente();
            Veiculo veiculo = locacao.getVeiculo();

            System.out.println("------Dados da Locação------");

            System.out.println("ID: " + locacao.getId());
            System.out.println("Cliente: " + cliente.getNome());
            System.out.println("CPF: " + cliente.getCpf());
            System.out.println("Veículo: " + veiculo.getModelo());
            System.out.println("Placa: " + veiculo.getPlaca());
            System.out.println("Tipo: " + veiculo.getTipo());
            System.out.println("Dias contratados: " + locacao.getDiasContratados());
            System.out.printf("Valor total: R$ %.2f%n", locacao.getValorTotal());

            if (locacao.isAtiva()) {
                System.out.println("Situação: Ativa");
            } else {
                System.out.println("Situação: Encerrada");
            }
        }

        public static void exibirLocacoes(List<Locacao> locacoes) {
            if (locacoes.isEmpty()) {
                System.out.println("Nenhuma locação foi encontrada.");
                return;
            }

            for (Locacao locacao: locacoes) {
                exibirLocacao(locacao);
            }
        }

        public static void consultarLocacaoPorId(Scanner scan, SistemaLocacao sistema) {
            System.out.println("Informe o ID da locação: ");
            long id = scan.nextLong();

            Locacao locacao = sistema.buscarLocacaoPorId(id);

            if (locacao == null) {
                System.out.println("A locação não foi encontrada.");
            } else {
                exibirLocacao(locacao);
            }
        }

        public static void realizarDevolucao(Scanner scan, SistemaLocacao sistema) {
            System.out.println("Informe o ID da locação.");
            long id = scan.nextLong();

            try {
                sistema.devolverVeiculo(id);
                System.out.println("O veículo foi devolvido com sucesso!");
            } catch(RegraNegocioException e) {
                System.out.println(e.getMessage());
            }
        }
}
