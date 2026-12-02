# Casos de verificação funcional

Os cenários abaixo foram executados manualmente com dados fictícios. Os resultados observados foram registrados pela equipe.

| ID | Cenário | Resultado esperado | Resultado observado | Situação |
|---|---|---|---|---|
| CT01 | Cadastrar veículo com placa inédita | Cadastro aceito | Veículo cadastrado com sucesso. | Passou |
| CT02 | Cadastrar dois veículos com mesma placa | Segunda tentativa recusada | O sistema recusou o segundo cadastro com a mesma placa. | Passou |
| CT03 | Locar carro por 2 dias com diária de R$ 100 | Total de R$ 240 | Locação registrada com o total esperado de R$ 240. | Passou |
| CT04 | Locar motocicleta por 7 dias com diária de R$ 100 | Total de R$ 630 | Locação registrada com o total esperado de R$ 630. | Passou |
| CT05 | Locar veículo já indisponível | Operação recusada e estado preservado | O sistema recusou a locação e preservou a indisponibilidade do veículo. | Passou |
| CT06 | Informar 0 dias para locação | Operação recusada com mensagem clara | O sistema recusou a locação com quantidade inválida de dias. | Passou |
| CT07 | Devolver veículo de locação ativa | Locação encerrada e veículo disponível | Após a devolução, a locação apareceu como “Encerrada” e o veículo ficou disponível. | Passou |
| CT08 | Devolver veículo sem locação ativa | Operação recusada | O sistema informou: “Este veículo não possui uma locação ativa.” | Passou |
| CT09 | Reiniciar aplicativo após cadastrar dados (somente bônus JDBC) | Dados persistidos recuperados | Os dados cadastrados continuaram disponíveis após reiniciar o aplicativo. | Passou |
| CT10 | Cadastrar veículo com placa que não possui 7 caracteres | Cadastro recusado com mensagem indicando o padrão de 7 caracteres | O cadastro foi recusado, mas não houve mensagem clara informando que a placa deve ter 7 caracteres. | Passou parcialmente; melhoria identificada |

**Observação:** CT10 registra uma melhoria identificada pela equipe.
