package org.example;

public class PasswordValidator {

    String password = "ACBD1234ab";

    //Métodos

    public boolean tieneLongitudMinima(String password) {
        if (password == null) {
            throw new IllegalArgumentException("La contraseña no puede ser null");
        }
        if (password.length() >= 8) {
            return true;
        } else {
            return false;
        }
    }

    public boolean contieneNumero(String password) {
        if (password == null) {
            throw new IllegalArgumentException("La contraseña no puede ser null");
        }
        // la variable i comenzara desde 0; mientras que i sea menor a la longitud de la contrasena; aumenta i en 1 por cada ciclo.
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            // revisar que el caracter sea un digito
            // si el caracter es un digito
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }

    public boolean contieneMayuscula(String password) {
        if (password == null) {
            throw new IllegalArgumentException("La contraseña no puede ser null");
        }
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            // revisar que el caracter este en mayuscula.
            if (Character.isUpperCase(c)) {
                return true;
            }
        }
        return false;
    }

    public boolean esPasswordValida(String password) {
        if (password == null) {
            throw new IllegalArgumentException("La contraseña no puede ser null");
        }
        if (tieneLongitudMinima(password)
                && contieneNumero(password)
                && contieneMayuscula(password)) {
            return true;
        }else {
            return false;
        }
    }
}
