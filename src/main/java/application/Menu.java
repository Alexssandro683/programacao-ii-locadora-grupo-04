package application;

import java.util.List;
import java.util.Scanner;
import model.BancoException;
import model.Cliente;
import model.Locacao;
import model.RegraNegocioException;
import model.SistemaLocacao;
import model.Veiculo;

public class Menu {

    private final Scanner scan = new Scanner(System.in);
    private final SistemaLocacao sistema = new SistemaLocacao();

    public void executar() {
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n====== LOCADORA ======");
            System.out.println("Pressione um número de acordo com o atendimento que deseja.");
            System.out.println("1 - Cadastrar Cliente.");
            System.out.println("2 - Buscar Cliente por CPF.");
            System.out.println("3 - Listar Clientes.");
            System.out.println("4 - Cadastrar Veículo.");
            System.out.println("5 - Buscar Veículo por Placa.");
            System.out.println("6 - Listar Veículos.");
            System.out.println("7 - Registrar Locação.");
            System.out.println("8 - Devolver Veículo.");
            System.out.println("9 - Listar Locações.");
            System.out.println("0 - Sair");

            if (!scan.hasNextLine()) {
                return;
            } try {
                int opcao = Integer.parseInt(scan.nextLine().trim());

                switch (opcao) {
                    case 1:
                        cadastrarCliente();
                        break;

                    case 2:
                        buscarCliente();
                        break;

                    case 3:
                        listarClientes();
                        break;

                    case 4:
                        cadastrarVeiculo();
                        break;

                    case 5:
                        buscarVeiculo();
                        break;

                    case 6:
                        listarVeiculos();
                        break;

                    case 7:
                        registrarLocacao();
                        break;

                    case 8:
                        devolverVeiculo();
                        break;

                    case 9:
                        listarLocacoes();
                        break;

                    case 0:
                        continuar = false;
                        break;

                    default:
                        System.out.println("Opção Inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Informe um número válido.");
            } catch (RegraNegocioException e) {
                System.out.println(e.getMessage());
            } catch (BancoException e) {
                System.out.println(e.getMessage());
            } catch (java.util.NoSuchElementException e) {
                return;
            }

        }

        System.out.println("Programa Encerrado.");
    }

    private void cadastrarCliente() {
        System.out.print("Informe o nome do cliente: ");
        String nome = scan.nextLine();

        System.out.print("Informe o CPF do cliente: ");
        String cpf = scan.nextLine();

        Cliente cadastrado = sistema.cadastrarCliente(nome, cpf);

        System.out.println("Cliente cadastrado com sucesso!!");
        System.out.println("ID: " + cadastrado.getId());
    }

    private void buscarCliente() {
        System.out.print("Informe o CPF do cliente: ");
        String cpf = scan.nextLine();

        Cliente cliente = sistema.buscarClientePorCpf(cpf);

        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        mostrarCliente(cliente);
    }

    private void listarClientes() {
        List<Cliente> clientes = sistema.listarClientes();

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        for (Cliente cliente : clientes) {
            mostrarCliente(cliente);
        }
    }

    private void mostrarCliente(Cliente cliente) {
        System.out.println("====== DADOS DO CLIENTE ======");
        System.out.println("ID: " + cliente.getId());
        System.out.println("Nome: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());
    }

    private void cadastrarVeiculo() {
        System.out.println("====== CADASTRO DE VEÍCULOS ======");
        System.out.println("1 - Carro");
        System.out.println("2 - Moto");
        System.out.println("3 - Van");
        System.out.println("4 - Quadriciclo");
        System.out.print("Informe o tipo de veículos: ");
        int opcao = Integer.parseInt(scan.nextLine().trim());

        String tipo;

        switch (opcao) {
            case 1:
                tipo = "CARRO";
                break;

            case 2:
                tipo = "MOTO";
                break;

            case 3:
                tipo = "VAN";
                break;

            case 4:
                tipo = "QUADRICICLO";
                break;

            default:
                System.out.println("Tipo de veículo inválido.");
                return;
        }

        System.out.println("Modelo válido: (ABC1234 ou ABC1D23)");
        System.out.print("Informe a placa do veículo: ");
        String placa = scan.nextLine().trim();

        System.out.print("Informe o modelo do veículo: ");
        String modelo = scan.nextLine().trim();

        System.out.print("Informe o valor da diária: R$ ");
        double diaria = Double.parseDouble(scan.nextLine().trim().replace(',', '.'));

        Veiculo cadastrado = sistema.cadastrarVeiculo(tipo, placa, modelo, diaria);

        System.out.println("Veículo cadastrado com sucesso!!");
        System.out.println("ID: " + cadastrado.getId());
    }

    private void buscarVeiculo() {
        System.out.print("Informe a placa do veículo: ");
        String placa = scan.nextLine();

        Veiculo veiculo = sistema.buscarVeiculoPorPlaca(placa);

        if (veiculo == null) {
            System.out.println("Veículo não encontrado.");
            return;
        }

        mostrarVeiculo(veiculo);
    }

    private void listarVeiculos() {
        List<Veiculo> veiculos = sistema.listarVeiculos();

        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
            return;
        }

        for (Veiculo veiculo : veiculos) {
            mostrarVeiculo(veiculo);
        }
    }

    private void mostrarVeiculo(Veiculo veiculo) {
        String situacao;

        if (veiculo.isDisponivel()) {
            situacao = "Disponível";
        } else {
            situacao = "Locado";
        }

        System.out.println("====== DADOS DO VEÍCULO ======");
        System.out.println("ID: " + veiculo.getId());
        System.out.println("Tipo: " + veiculo.getTipo());
        System.out.println("Placa: " + veiculo.getPlaca());
        System.out.println("Modelo: " + veiculo.getModelo());
        System.out.printf("Diária: R$ %.2f%n", veiculo.getValorDiaria());
        System.out.println("Situação: " + situacao);
    }

    private void registrarLocacao() {
        System.out.print("Informe o ID do cliente: ");
        long idCliente = Long.parseLong(scan.nextLine().trim());

        System.out.print("Informe a placa do veículo: ");
        String placa = scan.nextLine();

        System.out.print("Informe a quantidade de dias contratados: ");
        int dias = Integer.parseInt(scan.nextLine().trim());

        Locacao locacao = sistema.registrarLocacao(idCliente, placa, dias);

        System.out.println("Locação registrada com sucesso!!");
        System.out.println("ID: " + locacao.getId());
        System.out.printf("Valor total: R$ %.2f%n", locacao.getValorTotal());
    }

    private void devolverVeiculo() {
        System.out.print("Informe a placa do veículo: ");
        String placa = scan.nextLine();

        sistema.devolverVeiculo(placa);

        System.out.println("Veículo devolvido com sucesso!!");
    }

    private void listarLocacoes() {
        List<Locacao> locacoes = sistema.listarLocacoes();

        if (locacoes.isEmpty()) {
            System.out.println("Nenhuma locação registrada. ");
            return;
        }

        for (Locacao locacao : locacoes) {
            mostrarLocacao(locacao);
        }
    }

    private void mostrarLocacao(Locacao locacao) {
        Cliente cliente = locacao.getCliente();
        Veiculo veiculo = locacao.getVeiculo();

        String situacao;

        if (locacao.isAtiva()) {
            situacao = "Ativa";
        } else {
            situacao = "Encerrada";
        }

        System.out.println("====== DADOS DA LOCAÇÃO ======");
        System.out.println("ID: " + locacao.getId());
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Veículo: " + veiculo.getPlaca());
        System.out.println("Dias contratados: " + locacao.getDiasContratados());
        System.out.printf("Valor total: R$ %.2f%n", locacao.getValorTotal());
        System.out.println("Situação: " + situacao);
    }
}
