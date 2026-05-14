import java.util.List;

public class PruebasPeajes {

    private static int totalPruebas = 0;
    private static int pruebasPasadas = 0;
    private static int pruebasFallidas = 0;

    public static void main(String[] args) {
        System.out.println("=== PRUEBAS SISTEMA DE PEAJES ===\n");

        ejecutarPrueba1_CalculoPeaje();
        ejecutarPrueba2_CamionesAltaCarga();

        System.out.printf("%nRESUMEN: %d/%d pruebas pasadas | %d fallidas%n",
                pruebasPasadas, totalPruebas, pruebasFallidas);
    }

    // ── PRUEBA 1 ──────────────────────────────────────────────

    private static void ejecutarPrueba1_CalculoPeaje() {
        System.out.println("── Prueba 1: Cálculo de peaje ──\n");

        // 1.1 Carro estándar
        Carro c1 = new Carro("ABC001", false, false);
        assertEquals("1.1 Carro estándar", 10_000.0, c1.calcularValorPeaje());

        // 1.2 Carro eléctrico → 10000 - 20% = 8000
        Carro c2 = new Carro("ABC002", true, false);
        assertEquals("1.2 Carro eléctrico", 8_000.0, c2.calcularValorPeaje());

        // 1.3 Carro eléctrico + público → 8000 + 15% = 9200
        Carro c3 = new Carro("ABC003", true, true);
        assertEquals("1.3 Carro eléctrico + público", 9_200.0, c3.calcularValorPeaje());

        // 1.4 Carro no eléctrico + público → 10000 + 15% = 11500
        Carro c4 = new Carro("ABC004", false, true);
        assertEquals("1.4 Carro público", 11_500.0, c4.calcularValorPeaje());

        // 1.5 Moto 150cc → sin recargo = 5000
        Moto m1 = new Moto("MOT001", 150);
        assertEquals("1.5 Moto 150cc", 5_000.0, m1.calcularValorPeaje());

        // 1.6 Moto 250cc → 5000 + 2000 = 7000
        Moto m2 = new Moto("MOT002", 250);
        assertEquals("1.6 Moto 250cc", 7_000.0, m2.calcularValorPeaje());

        // 1.7 Camión 3 ejes, 8t → 7000*3 = 21000
        Camion ca1 = new Camion("CAM001", 3, 8.0);
        assertEquals("1.7 Camión 3 ejes 8t", 21_000.0, ca1.calcularValorPeaje());

        // 1.8 Camión 4 ejes, 15t → 7000*4 + 10% = 30800
        Camion ca2 = new Camion("CAM002", 4, 15.0);
        assertEquals("1.8 Camión 4 ejes 15t", 30_800.0, ca2.calcularValorPeaje());
    }

    // ── PRUEBA 2 ──────────────────────────────────────────────

    private static void ejecutarPrueba2_CamionesAltaCarga() {
        System.out.println("\n── Prueba 2: Camiones alta carga ──\n");

        EmpresaPeajes empresa = new EmpresaPeajes("Peajes del Quindío");
        EstacionPeaje estacion = new EstacionPeaje("La Paila", "Valle del Cauca");
        empresa.agregarEstacion(estacion);

        // 2.1 Camión 15t, 8 peajes → DEBE aparecer
        Camion c1 = new Camion("C1", 3, 15.0);
        simularPagos(c1, estacion, 8);
        empresa.registrarVehiculo(c1);

        // 2.2 Camión 12t, 6 peajes → DEBE aparecer
        Camion c2 = new Camion("C2", 2, 12.0);
        simularPagos(c2, estacion, 6);
        empresa.registrarVehiculo(c2);

        // 2.3 Camión 8t, 10 peajes → NO debe aparecer
        Camion c3 = new Camion("C3", 2, 8.0);
        simularPagos(c3, estacion, 10);
        empresa.registrarVehiculo(c3);

        // 2.4 Camión 15t, 3 peajes → NO debe aparecer
        Camion c4 = new Camion("C4", 3, 15.0);
        simularPagos(c4, estacion, 3);
        empresa.registrarVehiculo(c4);

        // 2.5 Carro → NO debe aparecer
        Carro carro = new Carro("CAR1", false, false);
        simularPagosCarro(carro, estacion, 7);
        empresa.registrarVehiculo(carro);

        List<Camion> resultado = empresa.obtenerCamionesAltaCargaMuchosViajes();

        assertTrue("2.1 Camión 15t/8p aparece",
                resultado.stream().anyMatch(c -> c.getPlaca().equals("C1")));

        assertTrue("2.2 Camión 12t/6p aparece",
                resultado.stream().anyMatch(c -> c.getPlaca().equals("C2")));

        assertFalse("2.3 Camión 8t/10p NO aparece",
                resultado.stream().anyMatch(c -> c.getPlaca().equals("C3")));

        assertFalse("2.4 Camión 15t/3p NO aparece",
                resultado.stream().anyMatch(c -> c.getPlaca().equals("C4")));

        assertFalse("2.5 Carro NO aparece",
                resultado.stream().anyMatch(c -> c.getPlaca().equals("CAR1")));

        assertEquals("2.6 Lista tiene 2 elementos", 2, resultado.size());

        System.out.println("\nCamiones encontrados:");
        resultado.forEach(c -> System.out.printf("  → %s (carga=%.0ft, peajes=%d)%n",
                c.getPlaca(), c.getCapacidadCargaToneladas(), c.getNumeroPeajesPagados()));
    }

    // ── Helpers ───────────────────────────────────────────────

    private static void simularPagos(Camion c, EstacionPeaje e, int cantidad) {
        for (int i = 0; i < cantidad; i++) e.cobrar(c);
    }

    private static void simularPagosCarro(Carro c, EstacionPeaje e, int cantidad) {
        for (int i = 0; i < cantidad; i++) e.cobrar(c);
    }

    // ── Aserciones ────────────────────────────────────────────

    private static void assertEquals(String desc, double esperado, double actual) {
        totalPruebas++;
        if (Math.abs(esperado - actual) < 0.001) {
            pruebasPasadas++;
            System.out.printf("  ✔ [PASÓ]  %s → $%.0f%n", desc, actual);
        } else {
            pruebasFallidas++;
            System.out.printf("  ✘ [FALLÓ] %s → Esperado: $%.0f | Obtenido: $%.0f%n",
                    desc, esperado, actual);
        }
    }

    private static void assertEquals(String desc, int esperado, int actual) {
        totalPruebas++;
        if (esperado == actual) {
            pruebasPasadas++;
            System.out.printf("  ✔ [PASÓ]  %s → %d%n", desc, actual);
        } else {
            pruebasFallidas++;
            System.out.printf("  ✘ [FALLÓ] %s → Esperado: %d | Obtenido: %d%n",
                    desc, esperado, actual);
        }
    }

    private static void assertTrue(String desc, boolean condicion) {
        totalPruebas++;
        if (condicion) {
            pruebasPasadas++;
            System.out.printf("  ✔ [PASÓ]  %s%n", desc);
        } else {
            pruebasFallidas++;
            System.out.printf("  ✘ [FALLÓ] %s (esperaba true)%n", desc);
        }
    }

    private static void assertFalse(String desc, boolean condicion) {
        totalPruebas++;
        if (!condicion) {
            pruebasPasadas++;
            System.out.printf("  ✔ [PASÓ]  %s%n", desc);
        } else {
            pruebasFallidas++;
            System.out.printf("  ✘ [FALLÓ] %s (esperaba false)%n", desc);
        }
    }
}