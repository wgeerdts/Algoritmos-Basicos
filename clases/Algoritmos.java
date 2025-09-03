package clases;

public class Algoritmos {
    public static boolean esPar(int numero) {
        boolean esPar = false;
        if (numero % 2 == 0) {
            esPar = true;
        }
        return esPar;
    }

    public static boolean esPrimo(int numero) {
        boolean esPrimo = true;
        if (numero <= 1) {
            esPrimo = false;
        }
        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                esPrimo = false;
            }
        }
        return esPrimo;
    }

    public static String stringEnReversa(String palabra) {
        String palabraAlReves = new String();
        for (int j = palabra.length() - 1; j >= 0; j--) {
            palabraAlReves += palabra.charAt(j);
        }
        return palabraAlReves;
    }

    public static boolean esPalindromo(String palabra) {
        palabra = palabra.toLowerCase();
        String palabraAlReves = new String();
        for (int k = palabra.length() - 1; k >= 0; k--) {
            palabraAlReves += palabra.charAt(k);
        }
        return palabra.equals(palabraAlReves);
    }

    public static void secuenciaFizzBuzz(int numero) {
        for (int l = 1; l <= numero; l++) {
            if (l % 3 == 0 && l % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (l % 3 == 0) {
                System.out.println("Fizz");
            } else if (l % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(l);
            }
        }
    }
}