import java.time.LocalDateTime;

public record RegistroPeaje(
        Vehiculo vehiculo,
        String nombreEntidadCobradora,
        double valorCobrado,
        LocalDateTime fechaHoraCobro
) {
    @Override
    public String toString() {
        return String.format(
                "RegistroPeaje[vehiculo=%s, cobrador=%s, valor=$%.0f, fecha=%s]",
                vehiculo.getPlaca(),
                nombreEntidadCobradora,
                valorCobrado,
                fechaHoraCobro
        );
    }
}