import org.example.Paciente;
import org.example.PacienteBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PacienteBuilderTest {
    @Test
    void deveRetornarExcecaoParaPacienteSemProntuario() {
        try {
            PacienteBuilder pacienteBuilder = new PacienteBuilder();
            Paciente paciente = pacienteBuilder
                    .setNome("Paciente 1")
                    .setCartaoSus("123456789")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Prontuario invalido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaPacienteSemNome() {
        try {
            PacienteBuilder pacienteBuilder = new PacienteBuilder();
            Paciente paciente = pacienteBuilder
                    .setProntuario(1)
                    .setCartaoSus("123456789")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Nome invalido", e.getMessage());
        }
    }

    @Test
    void deveRetornarPacienteValido() {
        PacienteBuilder pacienteBuilder = new PacienteBuilder();
        Paciente paciente = pacienteBuilder
                .setProntuario(1)
                .setNome("Paciente 1")
                .setTipoSanguineo("O+")
                .setAlergias("Dipirona")
                .build();

        assertNotNull(paciente);
        assertEquals("O+", paciente.getTipoSanguineo());
        assertEquals("Dipirona", paciente.getAlergias());
    }
}