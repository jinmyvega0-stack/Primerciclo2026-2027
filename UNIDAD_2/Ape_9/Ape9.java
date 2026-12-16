import java.util.Scanner;

public class Ape9 {

    // Funcion para calcular el modulo
    public static double calcularMODULO(double a, double b) {
        double modulo;
        modulo = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
        return modulo;
    }

    // Funcion para calcular el rumbo
    public static String calcularRUMBO(double a, double b) {
        String rumbo = "";
        double angulo;

        if (b == 0) {
            if (a > 0) {
                rumbo = "Este (90 grados)";
            } else {
                if (a < 0) {
                    rumbo = "Oeste (270 grados)";
                } else {
                    rumbo = "Origen (0)";
                }
            }
        } else {
            if (a == 0) {
                if (b > 0) {
                    rumbo = "Norte (0 grados)";
                } else {
                    rumbo = "Sur (180 grados)";
                }
            } else {
                angulo = Math.atan(Math.abs(a) / Math.abs(b)) * (180 / Math.PI);
                if (a > 0 && b > 0) {
                    rumbo = "N " + angulo + " E";
                } else {
                    if (a < 0 && b > 0) {
                        rumbo = "N " + angulo + " O";
                    } else {
                        if (a < 0 && b < 0) {
                            rumbo = "S " + angulo + " O";
                        } else {
                            if (a > 0 && b < 0) {
                                rumbo = "S " + angulo + " E";
                            }
                        }
                    }
                }
            }
        }
        return rumbo;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definir variables
        String antes, despues, frase, aux, letra, rumbo;
        String[] desglose = new String[100];
        double x, z, modulo;
        int pos, size, i;

        System.out.println("Objetivo: Transformar coordenadas rectangulares (x, y) a geograficas.");

        // Repetir - Hasta Que
        do {
            aux = "";
            pos = 0;

            // Leer las coordenadas
            System.out.println("Ingrese las coordenadas (x, y) o salir: ");
            frase = sc.nextLine();

            if (!frase.toLowerCase().equals("salir")) {
                // Paso para que la frase quede limpia de espacios y parentesis
                for (i = 1; i <= frase.length(); i++) {
                    letra = frase.substring(i - 1, i);
                    if (!letra.equals(" ") && !letra.equals("(") && !letra.equals(")")) {
                        aux = aux + letra;
                    }
                }

                // Cuantos caracteres tiene
                size = aux.length();

                // Desglose
                System.out.println("El desglose es");
                for (i = 1; i <= aux.length(); i++) {
                    desglose[i - 1] = aux.substring(i - 1, i);
                    if (i < aux.length()) {
                        System.out.print(desglose[i - 1] + ",");
                    } else {
                        System.out.println(desglose[i - 1]);
                    }
                    // Ver en donde esta la coma
                    if (aux.substring(i - 1, i).equals(",")) {
                        pos = i;
                    }
                }

                // Separa lo que esta antes y despues de la coma (fuera del for)
                antes = aux.substring(0, pos - 1);
                despues = aux.substring(pos, aux.length());

                x = Double.parseDouble(antes);
                z = Double.parseDouble(despues);

                // Calculo con las funciones
                modulo = calcularMODULO(x, z);
                rumbo = calcularRUMBO(x, z);

                System.out.println("La cantidad de caracteres que hay es de " + size);
                System.out.println("La posicion de la coma es " + pos);
                System.out.println("La posicion x es " + x);
                System.out.println("La posicion y es " + z);
                System.out.println("Coordenada Geografica: (" + modulo + " , " + rumbo + ")");
            }

        } while (!frase.toLowerCase().equals("salir"));

        sc.close();
    }
}