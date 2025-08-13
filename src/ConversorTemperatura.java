import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {

        /** Se crea un objeto Scanner para solicitar datos*/
        Scanner objetoScanner = new Scanner(System.in);

        /**
         * Se da la bienvenida al programa para convertir la temperaturas de Celsius a Fahrenheit. */
        System.out.printf("Bienvenido al programa de conversión de temperaturas de Celsius a Fahrenheit.\n");

        /** Se solicita un número entero que será usado como la temperatura en Celcius. */
        System.out.print("Ingrese la temperatura en Celsius: ");

        /** Se almacena el número ingresado en una variable llamada "número" gracias al objeto Scanner. */
        int numero = objetoScanner.nextInt();

        /** Se imprime el número ingresado. */
        System.out.println("Temperatura ingresada: " + numero + " °C");

        /** Empieza a trabajar el programa para convertir el número ingresado como Celcius a Fahrenheit.
         *  Se usa la siguiente formula (numero * 9/5) + 32. */

        numero = (numero * 9/5) +32; /** Punto donde empieza la depuración. */

        /** Se imprime el resultado final que es la temperautra en Fahrenheit. */
        System.out.println("Temperatura en Fahrenheit: " + numero + " °F");

        /** Se cierra el objeto Scanner. */
        objetoScanner.close();
    }
}