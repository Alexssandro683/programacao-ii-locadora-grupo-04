# Sistema de Locação de Veículos
**Universidade de Pernambuco — Campus Garanhuns**  
**Curso:** Licenciatura em Computação  
**Disciplina:** Programação II — 2026.2  
**Professor:** Victor Ferreira  
**Grupo:** Alexssandro Ferreira, Andrisson Heitor, Ana Karla Lemos, Jair Calado, Nikolas Edward

> **Repositório-modelo.** Substitua os campos entre colchetes, registre as decisões reais do grupo e implemente o projeto. Este modelo não contém a solução do sistema.

## 1. Identificação e prazos

| Marco | Prazo | Entrega esperada |
|---|---|---|
| Divulgação do GitHub | **23/11/2026** | Repositório público, integrantes identificados, README inicial, estrutura e commit de desenvolvimento |
| Entrega definitiva | **02/12/2026, até 23h59** | Código, documentação e tag `entrega-2026-12-02` |
| Apresentação | **07/12/2026** | Demonstração, explicação técnica e arguição individual |

**Link do repositório:** https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04

**Commit da entrega (hash):** `fb76df58e1fb7d8f8dc5a68b39ff977e2e662c33`

**Tag da entrega:** [entrega-2026-12-02](https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04/tree/entrega-2026-12-02)

## 2. Objetivo

Desenvolver uma aplicação Java para cadastrar clientes e veículos, registrar locações e devoluções, consultar informações e calcular valores conforme regras específicas para carros e motocicletas. O sistema deve demonstrar classes, encapsulamento, herança, abstração, polimorfismo, interfaces e tratamento de exceções.

## 3. Equipe, responsabilidades e contribuições

| Integrante | GitHub | Responsabilidades planejadas | Entregas efetivamente realizadas | Evidências (commits/PRs) |
|---|---|---|---|---|
| Nícolas Edward Alves de Almeida | @nicolasedward-a11y | Cadastro, validação e consulta de veículos, incluindo controle de disponibilidade — RF01/RF03. | Cadastro, busca e listagem de veículos integrados ao SistemaLocacao. | [PR #6](https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04/pull/6) · [PR #13](https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04/pull/13) |
| Ana Karla de Lemos Silva | @karlalemos03 | Cadastro e identificação de clientes, com validação de identificadores e CPF duplicados — RF02. | Cadastro, busca e listagem de clientes integrados ao SistemaLocacao, com validação de CPF e prevenção de duplicidade. | [PR #4](https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04/pull/4) · [PR #14](https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04/pull/14) |
| Alexssandro Ferreira Bispo | @Alexssandro683 | Registro de locações, seleção de clientes e veículos, validação dos dias contratados e atualização da disponibilidade — RF04. | Modelo Locacao e registro de locações integrados ao sistema, com validações de cliente, veículo disponível e dias contratados. | [PR #5](https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04/pull/5) · [PR #12](https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04/pull/12) |
| Andrisson Heitor Sousa de Melo | @Andrisson14 | Implementação das regras de cálculo para carros e motocicletas, utilizando interface, sobrescrita e polimorfismo — RF05. | Interface de cálculo, regras de cálculo dos veículos e persistência JDBC para clientes, veículos e locações; acesso ao banco integrado ao sistema. | [PR #1](https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04/pull/1) · [PR #7](https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04/pull/7) · [PRs #8–#11](https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04/pulls?q=is%3Apr+is%3Amerged+author%3AAndrisson14) |
| Jair Vinicios da Silva Calado | @jaircalado | Devolução de veículos, encerramento de locações ativas e consulta dos registros de locação — RF06/RF07. | Devoluções, consultas e menu integrados à aplicação. | [PR #15](https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04/pull/15) |

> **Responsabilidades compartilhadas:** todos os integrantes participarão das validações, tratamento de exceções, testes, documentação e integração do sistema. Cada responsável deverá implementar e verificar as regras de negócio relacionadas ao seu módulo.

### 3.1 Registro de decisões e redistribuição de tarefas

| Data | Decisão ou redistribuição | Responsáveis | Evidência |
|---|---|---|---|
| 23/11/2026 |  Definimos uma nova estrutura para o projeto, organizando as entidades e operações no pacote model e estabelecendo o SistemaLocacao como classe compartilhada. | @Alexssandro683 e @Andrisson14 | [Commit](https://github.com/Alexssandro683/programacao-ii-locadora-grupo-04/commit/a4e4bbadc77cbfad46588956996ea9d9156c9adb) |

## 4. Funcionalidades obrigatórias

Atualizar o status somente após implementar e verificar cada requisito.

- [ x ] **RF01** — Cadastro de carros e motocicletas sem placa duplicada.
- [ x ] **RF02** — Cadastro de clientes com identificador único e CPF sem duplicidade.
- [ x ] **RF03** — Listagem e consulta de veículos por placa e disponibilidade.
- [ x ] **RF04** — Registro de locação com cliente, veículo disponível e dias válidos.
- [ x ] **RF05** — Cálculo polimórfico: carro (diária × dias + R$ 40,00); motocicleta (diária × dias, com 10% de desconto a partir de sete dias).
- [ x ] **RF06** — Devolução e liberação do veículo.
- [ x ] **RF07** — Consulta de locações com valor e situação.

### 4.1 Conceitos de POO a demonstrar

- [ x ] Classes, objetos, métodos e construtores.
- [ x ] Encapsulamento, validação de estado e uso pertinente de `this`.
- [ x ] Herança entre tipos de veículos.
- [ x ] Classe abstrata e método abstrato.
- [ x ] Sobrescrita e polimorfismo em operação efetiva.
- [ x ] Interface Java declarada com `interface` e implementada com `implements`.
- [ x ] Tratamento de exceções com `try`, `catch`, `throw` e exceção personalizada.

## 5. Funcionalidades bônus 

- [ x ] **Banco de dados (+0,5)**: integração funcional com banco relacional, armazenamento e recuperação dos registros, persistência entre execuções e instruções de configuração.
- [ ] **Interface gráfica (+0,5)**: telas funcionais integradas a cadastro, consulta, locação e devolução.

**Observação:** a interface Java exigida no código é diferente da interface gráfica bônus. Os bônus são independentes e a nota total é limitada a 10,0.

## 6. Tecnologias e organização

| Item | Escolha do grupo |
|---|---|
| Versão do JDK | Azul Zulu JDK 25 LTS |
| IDE | IntelliJ |
| Organização de pacotes | `locadora`: entidades, regras de negócio, exceção personalizada e acesso ao banco; `interfaceusuario`: inicialização e interação com o usuário pelo console. |
| Biblioteca ou gerenciador de dependências | Maven e driver JDBC do PostgreSQL  |
| Banco de dados | PostgreSQL hospedado no Supabase, acessado por JDBC |
| Interface gráfica (incerteza) | Não prevista inicialmente. Interação por menu no console. |

Estrutura:

```text
.
src/
└── main/
    └── java/
        ├── application/
        │   ├── Main.java
        │   └── Menu.java
        └── model/
            ├── Cliente.java
            ├── ClienteBanco.java
            ├── Locacao.java
            ├── LocacaoBanco.java
            ├── SistemaLocacao.java
            ├── Veiculo.java
            └── ...
```

## 7. Como compilar e executar

**Pré-requisitos:** 
- JDK 25
-  IntelliJ IDEA com suporte ao Maven
-  Acesso a um banco PostgreSQL local ou no Supabase
-   Internet no primeiro carregamento, para baixar as dependências do Maven.

**Passo 1:** Abrir o projeto
1. Baixe e extraia o repositório ou faça o clone.
2. No IntelliJ IDEA, abra a pasta que contém o arquivo `pom.xml`.
3. Configure o JDK 25 e aguarde o Maven carregar as dependências.
O IntelliJ pode usar o Maven integrado. Para executar comandos `mvn` no terminal, é necessário ter o Maven instalado.

**Passo 2:** Configurar o banco
1. Em um banco de teste, execute o script `database/estrutura.sql`.
2. Copie `config.properties.example` para `config.properties`, mantendo ambos na raiz do projeto.
3. Preencha `config.properties` com os dados de conexão:
   - db.url=jdbc:postgresql://SEU_HOST:5432/postgres?sslmode=require
   - db.user=SEU_USUARIO
   - db.password=SUA_SENHA_DO_BANCO
   
**Passo 3:** Executar
1 - No IntelliJ IDEA, abra src/main/java/application/Main.java e execute o método main.
2 - Clique no ícone ▶ ao lado do método main e escolha **Run 'Main.main()'**.
3 - Use o menu exibido no console para escolher uma operação e informar os dados solicitados.


## 8. Casos de teste e limitações

Os cenários e resultados estão em [`docs/CASOS_DE_TESTE.md`](docs/CASOS_DE_TESTE.md).  
**Limitações conhecidas:** [descrever ou indicar “nenhuma identificada após os testes realizados”].

## 9. Histórico de colaboração

Padrão obrigatório sugerido para as mensagens: **Conventional Commits**, detalhado em [`CONTRIBUTING.md`](CONTRIBUTING.md).

```text
feat(veiculos): implementa cadastro com validacao de placa
fix(locacao): impede locacao de veiculo indisponivel
docs(readme): registra responsabilidades e instrucoes de execucao
refactor(calculo): separa regras de carros e motos
test(locacao): adiciona verificacao de dias invalidos
```

## 10. Versão final da avaliação

Ao concluir o trabalho, criar a tag sobre o commit da versão avaliada:

```bash
git tag entrega-2026-12-02
git push origin entrega-2026-12-02
git rev-parse HEAD
```

Registrar no início deste README o hash produzido pelo último comando. A tag deverá apontar para o código efetivamente entregue até **02/12/2026, 23h59**.

---

**Referências de convenções:** [Conventional Commits 1.0.0](https://www.conventionalcommits.org/pt-br/v1.0.0/) · [Documentação do GitHub](https://docs.github.com/)
