
public class Moto extends Vehiculo {

    private static final double VALOR_BASE = 5_000.0;
    private static final double RECARGO_ALTO_CILINDRAJE = 2_000.0;
    private static final int LIMITE_CILINDRAJE = 200;

    private int cilindraje;

    public Moto(String placa, int cilindraje) {
        super(placa, TipoVehiculo.MOTO);
        this.cilindraje = cilindraje;
    }

    @Override
    public double calcularValorPeaje() {
        double valor = VALOR_BASE;

        if (cilindraje > LIMITE_CILINDRAJE) {
            valor += RECARGO_ALTO_CILINDRAJE;
        }

        return valor;
    }

    public int getCilindraje() { return cilindraje; }

    @Override
    public String toString() {
        return String.format("Moto[placa=%s, cilindraje=%dcc]",
                placa, cilindraje);
    }
}