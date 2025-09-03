import clases.Algoritmos;

public class Aplicacion {
    public static void main(String[] args) {
        int num1, num2, num3, num4, num5;

        // Utilizacion esPar
        num1 = 7;
        num2 = -2;
        System.out.println(Algoritmos.esPar(num1));
        System.out.println(Algoritmos.esPar(num2));

        // Utilizacion de esPrimo
        num3 = 57;
        num4 = 47;
        System.out.println(Algoritmos.esPrimo(num3));
        System.out.println(Algoritmos.esPrimo(num4));

        // Utilizacion StringEnReversa
        String palabra1 = "Hola";
        String palabra2 = "mundo";
        System.out.println(Algoritmos.stringEnReversa(palabra1));
        System.out.println(Algoritmos.stringEnReversa(palabra2));

        // Utilizacion esPalindromo
        String palabra3 = "Palindromo";
        String palabra4 = "Alomomola";
        System.out.println(Algoritmos.esPalindromo(palabra3));
        System.out.println(Algoritmos.esPalindromo(palabra4));

        // Utilizacion secuenciaFizzBuzz
        num5 = 15;
        Algoritmos.secuenciaFizzBuzz(num5);
    }
}
