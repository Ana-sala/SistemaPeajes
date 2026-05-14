import java.time.LocalDate;

public abstract class Persona {

    protected String nombre;
    protected String apellidos;
    protected String numeroDocumento;
    protected LocalDate fechaNacimiento;

    public Persona(String nombre, String apellidos,
                   String numeroDocumento, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.numeroDocumento = numeroDocumento;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getNombreCompleto() { return nombre + " " + apellidos; }
    public String getNumeroDocumento() { return numeroDocumento; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }

    @Override
    public String toString() {
        return String.format("Persona[nombre=%s %s, doc=%s]",
                nombre, apellidos, numeroDocumento);
    }
}