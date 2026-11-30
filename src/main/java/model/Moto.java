package model;

public class Moto extends Veiculo {

    public Moto(String placa, String modelo, double valorDiaria) {
        super(placa, modelo, valorDiaria);
    }

    @Override
    public String getTipo() {
        return "MOTO";
    }

    @Override
    public double calcularValorLocacao(int dias) {
        if (dias <= 0) {
            throw new RegraNegocioException(
                    "A quantidade de dias deve ser maior que zero."
            );
        }

        double total = getValorDiaria() * dias;

        if (dias >= 7) {
            total = total * 0.90;
        }

        return total;
    }
}