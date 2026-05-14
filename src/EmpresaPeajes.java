import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EmpresaPeajes {

    private String nombreEmpresa;
    private List<EstacionPeaje> estaciones;
    private List<Recaudador> recaudadores;
    private List<Vehiculo> vehiculosRegistrados;
    private List<Conductor> conductores;

    public EmpresaPeajes(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
        this.estaciones = new ArrayList<>();
        this.recaudadores = new ArrayList<>();
        this.vehiculosRegistrados = new ArrayList<>();
        this.conductores = new ArrayList<>();
    }

    public void agregarEstacion(EstacionPeaje estacion) {
        estaciones.add(estacion);
    }

    public void agregarRecaudador(Recaudador recaudador) {
        recaudadores.add(recaudador);
    }

    public void registrarVehiculo(Vehiculo vehiculo) {
        vehiculosRegistrados.add(vehiculo);
    }

    public void registrarConductor(Conductor conductor) {
        conductores.add(conductor);
    }

    public List<Camion> obtenerCamionesAltaCargaMuchosViajes() {
        return vehiculosRegistrados.stream()
                .filter(v -> v.getTipoVehiculo() == TipoVehiculo.CAMION)
                .map(v -> (Camion) v)
                .filter(c -> c.getCapacidadCargaToneladas() > 10.0)
                .filter(c -> c.getNumeroPeajesPagados() > 5)
                .collect(Collectors.toList());
    }

    public double getTotalRecaudadoGeneral() {
        return estaciones.stream()
                .mapToDouble(EstacionPeaje::getTotalRecaudado)
                .sum();
    }

    public String getNombreEmpresa() { return nombreEmpresa; }
    public List<EstacionPeaje> getEstaciones() { return estaciones; }
    public List<Recaudador> getRecaudadores() { return recaudadores; }
    public List<Vehiculo> getVehiculosRegistrados() { return vehiculosRegistrados; }
    public List<Conductor> getConductores() { return conductores; }

    @Override
    public String toString() {
        return String.format("EmpresaPeajes[nombre=%s, estaciones=%d, vehiculos=%d]",
                nombreEmpresa, estaciones.size(), vehiculosRegistrados.size());
    }
}