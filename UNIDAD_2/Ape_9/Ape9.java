import java.util.Scanner;

public class Ape9 {

    // Funcion para calcular el modulo
    public static double calcularMODULO(double a, double b) {
        double modulo = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
        return modulo;
    }

    // Funcion para calcular el rumbo
    public static String calcularRUMBO(double a, double b) {
        String rumbo = "";
        double angulo;

        if (b == 0) {
            if (a > 0) {
                rumbo = "Este (90 grados)";
            } else if (a < 0) {
                rumbo = "Oeste (270 grados)";
            } else {
                rumbo = "Origen (0)";
            }
        } else if (a == 0) {
            if (b > 0) {
                rumbo = "Norte (0 grados)";
            } else {
                rumbo = "Sur (180 grados)";
            }
        } else {
            angulo = Math.toDegrees(Math.atan(Math.abs(a) / Math.abs(b)));

            if (a > 0 && b > 0) {
                rumbo = "N " + angulo + " E";
            } else if (a < 0 && b > 0) {
                rumbo = "N " + angulo + " O";
            } else if (a < 0 && b < 0) {
                rumbo = "S " + angulo + " O";
            } else if (a > 0 && b < 0) {
                rumbo = "S " + angulo + " E";
            }
        }
        return rumbo;
    }

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Definir variables
        String antes, despues, frase, aux, rumbo;
        char letra;
        char[] desglose = new char[100];
        double x, z, modulo;
        int pos, size, op;

        System.out.println("Objetivo: Transformar coordenadas rectangulares (x, y) a geograficas.");

        // Ciclo Repetir - Hasta Que (con op != 3)
        do {
            aux = "";
            pos = 0;

            System.out.println("Ingrese las coordenadas (x, y): ");
            frase = leer.nextLine();

            // Paso para que la frase quede limpia de espacios y parentesis
            for (int i = 0; i < frase.length(); i++) {
                letra = frase.charAt(i);
                if (letra != ' ' && letra != '(' && letra != ')') {
                    aux = aux + letra;
                }
            }

            // Cuantos caracteres tiene
            size = aux.length();

            // Desglose y busqueda de la coma
            System.out.println("El desglose es:");
            for (int i = 0; i < size; i++) {
                desglose[i] = aux.charAt(i);
                if (i < size - 1) {
                    System.out.print(desglose[i] + ",");
                } else {
                    System.out.println(desglose[i]);
                }

                if (aux.charAt(i) == ',') {
                    pos = i;
                }
            }

            // Separa lo que esta antes y despues de la coma
            antes = aux.substring(0, pos);
            despues = aux.substring(pos + 1, size);

            // Convertir a numero decimal (double)
            x = Double.parseDouble(antes);
            z = Double.parseDouble(despues);

            // Calculo con las funciones
            modulo = calcularMODULO(x, z);
            rumbo = calcularRUMBO(x, z);

            System.out.println("La cantidad de caracteres que hay es de: " + size);
            System.out.println("La posicion de la coma es: " + (pos + 1));
            System.out.println("La posicion x es: " + x);
            System.out.println("La posicion y es: " + z);
            System.out.println("Coordenada Geografica: (" + modulo + " , " + rumbo + ")");

            // Control de salida con op
            System.out.println("Ingrese 3 para continuar o cualquier otro numero para salir: ");
            op = leer.nextInt();
            leer.nextLine(); // Limpia el enter para la siguiente vuelta

        } while (op == 3);
        leer.close();
    }
}