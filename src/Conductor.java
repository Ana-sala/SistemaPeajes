import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public record Conductor(
        String nombre,
        String apellidos,
        String numeroDocumento,
        LocalDate fechaNacimiento,
        List<Vehiculo> vehiculosAsignados
) {
    public Conductor {
        vehiculosAsignados = Collections.unmodifiableList(vehiculosAsignados);
    }

    public Conductor agregarVehiculo(Vehiculo nuevoVehiculo) {
        List<Vehiculo> nuevaLista = new java.util.ArrayList<>(vehiculosAsignados);
        nuevaLista.add(nuevoVehiculo);
        return new Conductor(nombre, apellidos, numeroDocumento,
                fechaNacimiento, nuevaLista);
    }

    @Override
    public String toString() {
        return String.format("Conductor[nombre=%s %s, doc=%s, vehiculos=%d]",
                nombre, apellidos, numeroDocumento, vehiculosAsignados.size());
    }
}