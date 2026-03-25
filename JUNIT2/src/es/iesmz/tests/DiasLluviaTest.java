package es.iesmz.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import Clases.*;

public class DiasLluviaTest {

    private DiasLluvia registro;

    @BeforeEach
    void setUp() {
        registro = new DiasLluvia();
    }

    // 1. TEST QUE COMPRUEBA QUE FUNCIONA BIEN (Caso de éxito 1)
    @Test
    void testFuncionamientoCorrectoGeneral() {
        // Registramos días y comprobamos el conteo y consulta
        registro.registroDia(10, 1, true); // Enero (Trimestre 1)
        registro.registroDia(15, 1, true);
        Assertions.assertEquals(2, registro.contarDiasLluvia(), "Debería haber 2 días de lluvia registrados");
        Assertions.assertEquals(10, registro.primerDiaLluvia(), "El primer día de lluvia del año debería ser el 10");
        Assertions.assertEquals(true, registro.consultaDia(10, 1), "El día 10/01 debería marcar lluvia");
    }

    // 2. TEST QUE COMPRUEBA QUE FUNCIONA BIEN (Caso de éxito 2 - Trimestres)
    @Test
    void testTrimestreYOrden() {
        registro.registroDia(1, 1, false); // T1: 0 lluvias
        registro.registroDia(1, 5, true);  // T2: 1 lluvia
        registro.registroDia(2, 5, true);  // T2: 2 lluvias (Ganador)
        registro.registroDia(1, 8, true);  // T3: 1 lluvia

        Assertions.assertEquals(2, registro.trimestreLLuvioso(), "El trimestre más lluvioso debería ser el 2");

        Assertions.assertNotEquals(1, registro.trimestreLLuvioso());
    }

    @Test
    void testComportamientoIncorrecto() {
        // Caso A: Fecha inexistente (31 de febrero)
        boolean resultadoInvalido = registro.registroDia(31, 2, true);
        assertEquals(false, resultadoInvalido, "El registro debería fallar para una fecha inexistente");

        // Caso B: Consulta de día no registrado
        Assertions.assertEquals(false, registro.consultaDia(20, 12), "Debería devolver false si el día no existe en la lista");

        // Caso C: Constructor de Clases.Dia con datos erróneos
        Dia diaManual = new Dia(LocalDate.of(2026, 1, 1), true);
        // assertNotEquals: Comprobar que el día del año no es uno aleatorio
        Assertions.assertNotEquals(50, diaManual.getDayOfYear(), "El día 1 de enero no puede ser el día 50 del año");
    }
}
