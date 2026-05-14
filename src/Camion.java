
public class Camion extends Vehiculo {

    private static final double VALOR_POR_EJE = 7_000.0;
    private static final double RECARGO_ALTA_CARGA = 0.10;
    private static final double LIMITE_TONELADAS = 10.0;

    private int numeroDeEjes;
    private double capacidadCargaToneladas;

    public Camion(String placa, int numeroDeEjes, double capacidadCargaToneladas) {
        super(placa, TipoVehiculo.CAMION);
        this.numeroDeEjes = numeroDeEjes;
        this.capacidadCargaToneladas = capacidadCargaToneladas;
    }

    @Override
    public double calcularValorPeaje() {
        double valor = VALOR_POR_EJE * numeroDeEjes;

        if (capacidadCargaToneladas > LIMITE_TONELADAS) {
            valor += valor * RECARGO_ALTA_CARGA;
        }

        return valor;
    }

    public int getNumeroDeEjes() { return numeroDeEjes; }
    public double getCapacidadCargaToneladas() { return capacidadCargaToneladas; }

    @Override
    public String toString() {
        return String.format("Camion[placa=%s, ejes=%d, carga=%.1ft]",
                placa, numeroDeEjes, capacidadCargaToneladas);
    }
}
