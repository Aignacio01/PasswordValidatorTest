package org.example;
import org.example.PasswordValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PasswordValidatorTest {

    @Test
    void longuitudDeNumero(){
        PasswordValidator numero = new PasswordValidator();
        boolean n = numero.tieneLongitudMinima("001010101");
        assertTrue(n);
    }

    @Test
    void contieneNumero() {
        PasswordValidator copia = new PasswordValidator();
        boolean resultado = copia.contieneNumero("ABC213");
        assertEquals(true, resultado);
//        assertTrue(resultado);
    }

    @Test
    void estoTieneMayus() {
        PasswordValidator contenedor = new PasswordValidator();
        boolean vari = contenedor.contieneMayuscula("asdaASD12");
        assertTrue(vari);
    }

    @Test
    void passwordValida(){
        PasswordValidator val = new PasswordValidator();
        boolean v = val.esPasswordValida("Agujero8");
        assertTrue(v);
    }

    @Test
    void passwordNull() {
        PasswordValidator esnull = new PasswordValidator();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> esnull.contieneMayuscula(null));
        assertEquals("La contraseña no puede ser null", exception.getMessage() );
    }
}

