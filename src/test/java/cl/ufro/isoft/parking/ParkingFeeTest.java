package cl.ufro.isoft.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class ParkingFeeTest {
    private final ParkingFeeCalculator calculator = new ParkingFeeCalculator();

    // Duración entre 0 y 1440 minutos
    @Test
    void duracionMinutos() {
        assertEquals(0, calculator.calculate(0, "CAR", false));
    }
    @Test
    void duracionMinutosNegativos() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(-1, "CAR", false));
    }

    @Test
    void duracionMinutosMayorA1440() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(1441, "CAR", false));
    }

    @Test
        void duracionMinutosMenorA15() {
            assertEquals(0, calculator.calculate(14, "CAR", false));
    }

    // Estadías hasta 15 minutos no generan cobro
    @Test
    void estadiaSobre15MinutosSiGeneraCobro() {
        assertEquals(1200, calculator.calculate(16, "CAR", false));
    }

    @Test
    void estadiaDe15MinutosSiGeneraCobro() {
        assertEquals(1200, calculator.calculate(15, "CAR", false));
    }

    @Test
    void estadiaHasta15MinutosNoGeneraCobro() {
        assertEquals(0, calculator.calculate(14, "CAR", false));
    }

    // Cobro por hora completa
    @Test
    void cobroPorHoraCompleta() {
        assertEquals(1200, calculator.calculate(20, "CAR", false));
        assertEquals(2400, calculator.calculate(120, "CAR", false));
        assertEquals(3600, calculator.calculate(130, "CAR", false));
    }

    // Tope diario de 8 horas
    @Test
    void topeDiario() {
        assertEquals(9600, calculator.calculate(600, "CAR", false));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(1500, "CAR", false));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(5440, "MOTORCYCLE", false));
    }

    // Fin de semana
    @Test
    void finDeSemana() {
        assertEquals(1440, calculator.calculate(60, "CAR", true));
        assertEquals(2880, calculator.calculate(120, "CAR", true));
        assertEquals(4320, calculator.calculate(180, "CAR", true));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(1500, "CAR", true));
    }
}