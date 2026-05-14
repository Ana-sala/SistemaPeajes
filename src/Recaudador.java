import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Recaudador extends Persona implements Cobrable {

    private double sueldoMensual;
    private List<RegistroPeaje> registrosRealizados;

    public Recaudador(String nombre, String apellidos, String numeroDocumento,
                      LocalDate fechaNacimiento, double sueldoMensual) {
        super(nombre, apellidos, numeroDocumento, fechaNacimiento);
        this.sueldoMensual = sueldoMensual;
        this.registrosRealizados = new ArrayList<>();
    }

    @Override
    public double calcularPeaje(Vehiculo vehiculo) {
        return vehiculo.calcularValorPeaje();
    }

    @Override
    public RegistroPeaje cobrar(Vehiculo vehiculo) {
        double valor = calcularPeaje(vehiculo);
        RegistroPeaje registro = new RegistroPeaje(
                vehiculo,
                getNombreCompleto(),
                valor,
                LocalDateTime.now()
        );
        vehiculo.registrarPago();
        registrosRealizados.add(registro);
        return registro;
    }

    @Override
    public String getNombre() { return getNombreCompleto(); }

    public double getSueldoMensual() { return sueldoMensual; }
    public List<RegistroPeaje> getRegistrosRealizados() { return registrosRealizados; }

    @Override
    public String toString() {
        return String.format("Recaudador[nombre=%s %s, doc=%s, sueldo=$%.0f]",
                nombre, apellidos, numeroDocumento, sueldoMensual);
    }
}