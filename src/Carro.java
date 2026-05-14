
public class Carro extends Vehiculo {

    private static final double VALOR_BASE = 10_000.0;
    private static final double DESCUENTO_ELECTRICO = 0.20;
    private static final double RECARGO_SERVICIO_PUBLICO = 0.15;

    private boolean esElectrico;
    private boolean esServicioPublico;

    public Carro(String placa, boolean esElectrico, boolean esServicioPublico) {
        super(placa, TipoVehiculo.CARRO);
        this.esElectrico = esElectrico;
        this.esServicioPublico = esServicioPublico;
    }

    @Override
    public double calcularValorPeaje() {
        double valor = VALOR_BASE;

        if (esElectrico) {
            valor -= valor * DESCUENTO_ELECTRICO;
        }

        if (esServicioPublico) {
            valor += valor * RECARGO_SERVICIO_PUBLICO;
        }

        return valor;
    }

    public boolean isEsElectrico() { return esElectrico; }
    public boolean isEsServicioPublico() { return esServicioPublico; }

    @Override
    public String toString() {
        return String.format("Carro[placa=%s, electrico=%b, servPublico=%b]",
                placa, esElectrico, esServicioPublico);
    }
}