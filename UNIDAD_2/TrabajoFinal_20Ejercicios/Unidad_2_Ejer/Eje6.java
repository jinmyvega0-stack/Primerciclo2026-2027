import java.util.Scanner;
public class Eje6{
    public static void main(String[]args){
       // Definir variables
        int huespedes, i, j, selec_noches, total_procesado, validos, rechazados, noches, suma_noches, s_general_noches;
        float promedio, mayor_valor, menor_valor;
        String clasificacion = "", situacion = "", clasificacion_final = "", repetir_operacion = "";
        Scanner sc = new Scanner(System.in);
        // Bucle para repetir la operación
        do {
            s_general_noches = 0;
            total_procesado = 0;
            validos = 0;
            rechazados = 0;
            mayor_valor = 0.0f;
            menor_valor = 0.0f;
            // Leer huéspedes
            System.out.println("¿Cuántos huéspedes va a ingresar?");
            huespedes = sc.nextInt();
            // Comprobar que por lo menos haya un huésped
            while (huespedes < 1) {
                System.out.println("ERROR: -- Por lo menos ingrese un huésped");
                huespedes = sc.nextInt();
            }
            // Bucle depende de los huéspedes
            for (i = 1; i <= huespedes; i++) {
                suma_noches = 0;
                System.out.println("--- INGRESE LOS DATOS DEL HUÉSPED ---: " + i);
                // Bucle por noches reservadas en 5 registros
                for (j = 1; j <= 5; j++) {
                    System.out.println("Del 1 al 30, ¿cuántas noches reservó el huésped en la semana " + j + "?");
                    noches = sc.nextInt();
                    total_procesado++;
                    // Bucle para que esté dentro del rango indicado (1 al 30)
                    while (noches < 1 || noches > 30) {
                        rechazados++;
                        System.out.println("ERROR: -- Ingrese la cantidad en el rango solicitado (1 al 30)");
                        noches = sc.nextInt();
                        total_procesado++;
                    }
                    // Guardado de valores
                    validos++;
                    suma_noches += noches;
                    s_general_noches += noches;
                    // Condición simple para saber si el huésped tiene una reserva muy larga
                    if (noches >= 25) {
                        System.out.println("ALERTA -- El huésped tiene una reserva muy larga, en este registro ha ocupado muchas noches");
                    }
                    // Condición doble para saber cuál fue la reserva más grande y más pequeña
                    if (validos == 1) {
                        mayor_valor = noches;
                        menor_valor = noches;
                    } else {
                        if (noches > mayor_valor) mayor_valor = noches;
                        if (noches < menor_valor) menor_valor = noches;
                    }
                    // Convertimos a entero una división entre las noches dividido para 10
                    selec_noches = (int) noches / 10;
                    // Utilizamos un switch para hacer una clasificación
                    switch (selec_noches) {
                        case 0:
                            clasificacion = "Corta";
                            break;
                        case 1:
                        case 2:
                            clasificacion = "Normal";
                            break;
                        case 3:
                            clasificacion = "Larga";
                            break;
                        default:
                            clasificacion = "Dato no encontrado";
                            break;
                    }
                    // Condiciones anidadas para realizar una situación
                    if (clasificacion.equals("Corta")) {
                        if (noches <= 4) {
                            situacion = "el huésped ha venido solo de pasada";
                        } else {
                            situacion = "el huésped se ha quedado por descanso";
                        }
                    } else {
                        if (noches >= 20) {
                            situacion = "ALERTA == el huésped aplica para descuentos en próximas reservas";
                        } else {
                            situacion = "el huésped ha tenido una reserva común";
                        }
                    }
                    // Presentar clasificación del registro
                    System.out.println("====El huésped ha tenido una estadía: " + clasificacion + " - Por lo tanto " + situacion +" ====" );
                }
                // Presentar las noches acumuladas del huésped en los 5 registros
                System.out.println("===============================================================================");
                System.out.println("EL HUÉSPED " + i + " HA ACUMULADO UN TOTAL DE " + suma_noches + " noches");
                System.out.println("===============================================================================");
            }
            // Promedio dividido para los registros válidos 
            promedio = (float) s_general_noches / validos;
            // Clasificación final
            if (promedio >= 18) {
                clasificacion_final = "El hotel ha tenido muchos huéspedes con estadías largas";
            } else {
                if (promedio >= 9) {
                    clasificacion_final = "El hotel ha tenido huéspedes con estadías normales";
                } else {
                    clasificacion_final = "El hotel ha tenido huéspedes solo de paso";
                }
            }
            // Presentar por pantalla
            System.out.println("El total de procesos es: " + total_procesado);
            System.out.println("Datos ingresados válidos: " + validos);
            System.out.println("Datos ingresados rechazados: " + rechazados);
            System.out.println("El promedio entre los huéspedes es: " + promedio);
            System.out.println("La reserva más grande es de: " + mayor_valor + " noches");
            System.out.println("La reserva más pequeña es de: " + menor_valor + " noches");
            System.out.println("Con los resultados obtenidos se evaluó que: " + clasificacion_final);
            // Comprobar si se quiere repetir la operación
            System.out.println("¿Quiere repetir la operación? (S = Sí / N = Salir):");
            repetir_operacion = sc.next();
        } while (repetir_operacion.equalsIgnoreCase("s"));
        sc.close();
    }
}