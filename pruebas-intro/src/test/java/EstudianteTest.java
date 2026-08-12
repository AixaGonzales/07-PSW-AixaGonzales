import com.aixagonzales.testing.Estudiante;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EstudianteTest {

    private Estudiante estudiante;

    @BeforeEach
    void setUp() {
        estudiante = new Estudiante();
    }

    // ==========================================
    // 1. Pruebas para calcularPromedio()
    // ==========================================

    @Test
    @DisplayName("Caso 1: Promedio de 15, 14 y 16 debe ser 15")
    void probarCalcularPromedioCaso1() {
        double resultado = estudiante.calcularPromedio(15, 14, 16);
        assertEquals(15.0, resultado, 0.001);
    }

    @Test
    @DisplayName("Caso 2: Promedio de 10, 12 y 14 debe ser 12")
    void probarCalcularPromedioCaso2() {
        double resultado = estudiante.calcularPromedio(10, 12, 14);
        assertEquals(12.0, resultado, 0.001);
    }

    @Test
    @DisplayName("Caso 3: Promedio de 20, 18 y 16 debe ser 18")
    void probarCalcularPromedioCaso3() {
        double resultado = estudiante.calcularPromedio(20, 18, 16);
        assertEquals(18.0, resultado, 0.001);
    }

    // ==========================================
    // 2. Pruebas para estaAprobado()
    // ==========================================

    @Test
    @DisplayName("Caso 4: Promedio de 15 debe estar Aprobado (true)")
    void probarEstaAprobadoCaso4() {
        boolean resultado = estudiante.estaAprobado(15);
        assertTrue(resultado);
    }

    @Test
    @DisplayName("Caso 5: Promedio de 13 (Límite) debe estar Aprobado (true)")
    void probarEstaAprobadoCaso5Limite() {
        boolean resultado = estudiante.estaAprobado(13);
        assertTrue(resultado);
    }

    @Test
    @DisplayName("Caso 6: Promedio de 12 debe estar Desaprobado (false)")
    void probarEstaAprobadoCaso6() {
        boolean resultado = estudiante.estaAprobado(12);
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Caso 7: Promedio de 05 debe estar Desaprobado (false)")
    void probarEstaAprobadoCaso7() {
        boolean resultado = estudiante.estaAprobado(5);
        assertFalse(resultado);
    }

    // ==========================================
    // RETO: CREAR UN OCTAVO CASO DE PRUEBA Y JUSTIFICARLO
    // ==========================================

    @Test
    @DisplayName("Caso 8 (RETO): Promedio de 12.99 (Valor Frontera Inferior) debe estar Desaprobado (false)")
    void probarEstaAprobadoCaso8RetoFronteraDecimal() {
        // JUSTIFICACIÓN:
        // Este 8.º caso de prueba evalúa el valor límite inferior decimal (12.99).
        // Garantiza que el sistema no apruebe erróneamente por truncamiento o redondeo imprevisto
        // y que cumpla la regla de negocio estricta de requerir una nota >= 13.0 para aprobar.
        boolean resultado = estudiante.estaAprobado(12.99);
        assertFalse(resultado);
    }
}
