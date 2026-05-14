
public abstract class Vehiculo {

    protected String placa;
    protected int numeroPeajesPagados;
    protected TipoVehiculo tipoVehiculo;

    public Vehiculo(String placa, TipoVehiculo tipoVehiculo) {
        this.placa = placa;
        this.numeroPeajesPagados = 0;
        this.tipoVehiculo = tipoVehiculo;
    }

    public abstract double calcularValorPeaje();

    public void registrarPago() {
        this.numeroPeajesPagados++;
    }

    public String getPlaca() { return placa; }
    public int getNumeroPeajesPagados() { return numeroPeajesPagados; }
    public TipoVehiculo getTipoVehiculo() { return tipoVehiculo; }

    @Override
    public String toString() {
        return String.format("Vehiculo[placa=%s, tipo=%s, peajesPagados=%d]",
                placa, tipoVehiculo, numeroPeajesPagados);
    }
}