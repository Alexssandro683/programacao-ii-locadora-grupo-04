package model;

public class Van extends Veiculo {

    public Van(String placa, String modelo, double valorDiaria) {
        super(placa, modelo, valorDiaria);
    }

    @Override
    public String getTipo() {
        return "VAN";
    }

    @Override
    public double calcularValorLocacao(int dias) {
        if (dias <= 0) {
            throw new RegraNegocioException(
                    "A quantidade de dias deve ser maior que zero."
            );
        }

        return getValorDiaria() * dias + 60;
    }
}