import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EstacionPeaje implements Cobrable {

    private String nombre;
    private String departamento;
    private double totalRecaudado;
    private List<RegistroPeaje> registrosDePeaje;

    public EstacionPeaje(String nombre, String departamento) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.totalRecaudado = 0.0;
        this.registrosDePeaje = new ArrayList<>();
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
                this.nombre,
                valor,
                LocalDateTime.now()
        );
        vehiculo.registrarPago();
        totalRecaudado += valor;
        registrosDePeaje.add(registro);
        return registro;
    }

    @Override
    public String getNombre() { return nombre; }

    public String getDepartamento() { return departamento; }
    public double getTotalRecaudado() { return totalRecaudado; }
    public List<RegistroPeaje> getRegistrosDePeaje() { return registrosDePeaje; }

    @Override
    public String toString() {
        return String.format("EstacionPeaje[nombre=%s, depto=%s, recaudado=$%.0f]",
                nombre, departamento, totalRecaudado);
    }
}