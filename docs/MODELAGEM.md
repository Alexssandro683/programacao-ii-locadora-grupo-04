# Modelagem do sistema

O sistema utiliza dois pacotes: `model`, com as classes de domínio,
coordenação das operações e persistência JDBC; e `application`,
com a inicialização e a interação pelo console.

## Classes e responsabilidades

| Classe/interface | Papel | Atributos e métodos principais | Relacionamentos |
|---|---|---|---|
| `Cliente` | Representar e validar um cliente | `id`, `nome`, `cpf`, getters e `atribuirId()` | Associado a `Locacao` |
| `Locavel` | Definir o contrato de cálculo | `calcularValorLocacao(int dias)` | Implementada por `Veiculo` |
| `Veiculo` | Reunir dados e comportamentos comuns dos veículos | `id`, `placa`, `modelo`, `valorDiaria`, `disponivel`, `ocupar()`, `liberar()` e `getTipo()` | Implementa `Locavel`; classe abstrata |
| `Carro` | Representar carro e calcular sua locação | `getTipo()` e `calcularValorLocacao()` | Herda de `Veiculo` |
| `Moto` | Representar moto e calcular sua locação | `getTipo()` e `calcularValorLocacao()` | Herda de `Veiculo` |
| `Van` | Representar van e calcular sua locação | `getTipo()` e `calcularValorLocacao()` | Herda de `Veiculo` |
| `Quadriciclo` | Representar quadriciclo e calcular sua locação | `getTipo()` e `calcularValorLocacao()` | Herda de `Veiculo` |
| `Locacao` | Relacionar cliente, veículo e condições contratadas | `id`, `cliente`, `veiculo`, `diasContratados`, `valorTotal`, `ativa`, `atribuirId()` e `encerrar()` | Possui um `Cliente` e um `Veiculo` |
| `SistemaLocacao` | Coordenar cadastros, consultas, locações e devoluções | Métodos de cadastro, busca, listagem, registro e devolução | Utiliza modelos e classes Banco |
| `ConexaoBanco` | Ler a configuração e abrir a conexão JDBC | `conectar()` | Utilizada pelas classes Banco |
| `ClienteBanco` | Persistir e consultar clientes | `salvar()`, `buscarPorCpf()`, `buscarPorId()` e `listarTodos()` | Utiliza `Cliente` e `ConexaoBanco` |
| `VeiculoBanco` | Persistir e consultar veículos | `salvar()`, `buscarPorPlaca()`, `listarTodos()` e `montarVeiculo()` | Utiliza veículos e `ConexaoBanco` |
| `LocacaoBanco` | Persistir locações e devoluções | `salvar()`, `encerrar()`, `buscarAtivaPorVeiculo()` e `listarTodas()` | Utiliza `Locacao`, cliente, veículo e conexão |
| `RegraNegocioException` | Comunicar operações ou dados inválidos | Construtor com mensagem | Herda de `RuntimeException` |
| `BancoException` | Comunicar falhas de persistência | Construtor com mensagem e causa | Herda de `RuntimeException` |
| `Menu` | Receber entradas e mostrar resultados | `executar()` e métodos das opções | Utiliza `Scanner` e `SistemaLocacao` |
| `Main` | Iniciar a aplicação | `main()` | Cria `Menu` e chama `executar()` |

## Decisões de projeto

- **Herança:** `Carro`, `Moto`, `Van` e `Quadriciclo` herdam de
  `Veiculo`, reaproveitando atributos, validações e controle de disponibilidade.

- **Classe e métodos abstratos:** `Veiculo` é abstrata, pois os objetos
  cadastrados são de tipos específicos. Seus métodos abstratos
  `getTipo()` e `calcularValorLocacao()` são implementados pelas filhas.

- **Polimorfismo:** `Locacao` chama
  `veiculo.calcularValorLocacao(diasContratados)`. A implementação
  executada depende do tipo real do veículo.

- **Interface Java:** `Locavel` estabelece o contrato
  `double calcularValorLocacao(int dias)`. `Veiculo` implementa
  a interface e suas filhas fornecem os cálculos.

- **Exceções personalizadas:** `RegraNegocioException` representa
  violações como dias inválidos, CPF duplicado ou veículo ocupado.
  `BancoException` representa falhas de conexão ou SQL.
  O Menu captura essas exceções para mostrar mensagens ao usuário.

- **Persistência JDBC:** as classes Banco concentram o SQL.
  O SistemaLocacao coordena as operações sem executar comandos SQL.

- **Transações:** o registro salva a locação e ocupa o veículo juntos.
  A devolução encerra a locação e libera o veículo juntos.
  Se uma alteração falhar, a transação é desfeita.

- **Histórico:** uma locação encerrada permanece salva.
  O construtor de recuperação recebe o total e a situação do banco,
  sem recalcular o valor contratado.

## Regras de cálculo

| Veículo | Regra |
|---|---|
| Carro | Diária × dias + R$ 40 por locação |
| Moto | Diária × dias, com 10% de desconto para sete dias ou mais |
| Van | Diária × dias + R$ 60 por locação |
| Quadriciclo | Diária × dias, com 5% de desconto para três dias ou mais |

As regras de Carro e Moto seguem o enunciado.
As regras de Van e Quadriciclo foram definidas pelo grupo.
Todos os cálculos rejeitam dias menores ou iguais a zero.

## Relacionamentos principais

```mermaid
classDiagram
    Locavel <|.. Veiculo
    Veiculo <|-- Carro
    Veiculo <|-- Moto
    Veiculo <|-- Van
    Veiculo <|-- Quadriciclo

    Locacao --> Cliente
    Locacao --> Veiculo

    Main ..> Menu
    Menu --> SistemaLocacao

    SistemaLocacao --> ClienteBanco
    SistemaLocacao --> VeiculoBanco
    SistemaLocacao --> LocacaoBanco

    ClienteBanco --> ConexaoBanco
    VeiculoBanco --> ConexaoBanco
    LocacaoBanco --> ConexaoBanco
```

## Modelagem do banco

### Modelo ER

![Modelo ER](Modelo-er.png)

### Modelo lógico

![Modelo lógico](Modelo-logico.png)
