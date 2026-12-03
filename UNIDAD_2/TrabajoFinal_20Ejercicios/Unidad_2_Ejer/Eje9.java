import java.util.Scanner;
public class Eje9{
    public static void main(String[]args){
       // Definir variables
        int participantes, i, j, selec_nivel, total_procesado, validos, rechazados, nivel, suma_nivel, s_general_nivel;
        float promedio, mayor_valor, menor_valor;
        String clasificacion = "", situacion = "", clasificacion_final = "", repetir_operacion = "";
        Scanner sc = new Scanner(System.in);
        // Bucle para repetir la operación
        do {
            s_general_nivel = 0;
            total_procesado = 0;
            validos = 0;
            rechazados = 0;
            mayor_valor = 0.0f;
            menor_valor = 0.0f;
            // Leer participantes
            System.out.println("¿Cuántos participantes va a ingresar?");
            participantes = sc.nextInt();
            // Comprobar que por lo menos haya un participante
            while (participantes < 1) {
                System.out.println("ERROR: -- Por lo menos ingrese un participante");
                participantes = sc.nextInt();
            }
            // Bucle depende de los participantes
            for (i = 1; i <= participantes; i++) {
                suma_nivel = 0;
                System.out.println("--- INGRESE LOS DATOS DEL PARTICIPANTE ---: " + i);
                // Bucle por nivel alcanzado en 5 evaluaciones
                for (j = 1; j <= 5; j++) {
                    System.out.println("Del 0 al 100, ¿qué puntaje alcanzó el participante en la evaluación " + j + "?");
                    nivel = sc.nextInt();
                    total_procesado++;
                    // Bucle para que esté dentro del rango indicado (0 al 100)
                    while (nivel < 0 || nivel > 100) {
                        rechazados++;
                        System.out.println("ERROR: -- Ingrese la cantidad en el rango solicitado (0 al 100)");
                        nivel = sc.nextInt();
                        total_procesado++;
                    }
                    // Guardado de valores
                    validos++;
                    suma_nivel += nivel;
                    s_general_nivel += nivel;
                    // Condición simple para saber si obtuvo un puntaje sobresaliente
                    if (nivel >= 95) {
                        System.out.println("ALERTA -- El participante obtuvo un puntaje excelente en esta evaluación");
                    }
                    // Condición doble para saber cuál fue el puntaje más grande y más pequeño
                    if (validos == 1) {
                        mayor_valor = nivel;
                        menor_valor = nivel;
                    } else {
                        if (nivel > mayor_valor) mayor_valor = nivel;
                        if (nivel < menor_valor) menor_valor = nivel;
                    }
                    // Convertimos a entero una división entre el nivel dividido para 25
                    selec_nivel = (int) nivel / 25;
                    // Utilizamos un switch para hacer una clasificación
                    switch (selec_nivel) {
                        case 0:
                            clasificacion = "Bajo";
                            break;
                        case 1:
                        case 2:
                            clasificacion = "Regular";
                            break;
                        case 3:
                        case 4:
                            clasificacion = "Alto";
                            break;
                        default:
                            clasificacion = "Dato no encontrado";
                            break;
                    }
                    // Condiciones anidadas para realizar una situación
                    if (clasificacion.equals("Bajo")) {
                        if (nivel <= 12) {
                            situacion = "el participante necesita refuerzo urgente";
                        } else {
                            situacion = "el participante debe repasar los temas básicos";
                        }
                    } else {
                        if (nivel >= 80) {
                            situacion = "DESTACADO == el participante dominó los temas de la evaluación";
                        } else {
                            situacion = "el participante lleva un progreso aceptable";
                        }
                    }
                    // Presentar clasificación de la evaluación
                    System.out.println("====El participante ha tenido un nivel: " + clasificacion + " - Por lo tanto " + situacion +" ====" );
                }
                // Presentar el puntaje acumulado del participante en las 5 evaluaciones
                System.out.println("===============================================================================");
                System.out.println("EL PARTICIPANTE " + i + " HA ACUMULADO UN TOTAL DE " + suma_nivel + " puntos");
                System.out.println("===============================================================================");
            }
            // Promedio dividido para los registros válidos 
            promedio = (float) s_general_nivel / validos;
            // Clasificación final
            if (promedio >= 75) {
                clasificacion_final = "El grupo ha demostrado un excelente progreso de aprendizaje";
            } else {
                if (promedio >= 50) {
                    clasificacion_final = "El grupo ha tenido un rendimiento académico normal";
                } else {
                    clasificacion_final = "El grupo ha tenido un bajo rendimiento y requiere nivelación";
                }
            }
            // Presentar por pantalla
            System.out.println("El total de procesos es: " + total_procesado);
            System.out.println("Datos ingresados válidos: " + validos);
            System.out.println("Datos ingresados rechazados: " + rechazados);
            System.out.println("El promedio entre los participantes es: " + promedio);
            System.out.println("El puntaje más grande es de: " + mayor_valor + " puntos");
            System.out.println("El puntaje más pequeño es de: " + menor_valor + " puntos");
            System.out.println("Con los resultados obtenidos se evaluó que: " + clasificacion_final);
            // Comprobar si se quiere repetir la operación
            System.out.println("¿Quiere repetir la operación? (S = Sí / N = Salir):");
            repetir_operacion = sc.next();
        } while (repetir_operacion.equalsIgnoreCase("s"));
        sc.close();
    }
}