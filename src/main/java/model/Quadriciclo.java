package model;

public class Quadriciclo extends Veiculo {

    public Quadriciclo(String placa, String modelo, double valorDiaria) {
        super(placa, modelo, valorDiaria);
    }

    @Override
    public String getTipo() {
        return "QUADRICICLO";
    }

    @Override
    public double calcularValorLocacao(int dias) {
        if (dias <= 0) {
            throw new RegraNegocioException(
                    "A quantidade de dias deve ser maior que zero."
            );
        }

        double total = getValorDiaria() * dias;

        if (dias >= 3) {
            total = total * 0.95;
        }

        return total;
    }
}