import java.util.Scanner;
public class Eje7{
    public static void main(String[]args){
       // Definir variables
        int trabajadores, i, j, selec_horas, total_procesado, validos, rechazados, horas, suma_horas, s_general_horas;
        float promedio, mayor_valor, menor_valor;
        String clasificacion = "", situacion = "", clasificacion_final = "", repetir_operacion = "";
        Scanner sc = new Scanner(System.in);
        // Bucle para repetir la operación
        do {
            s_general_horas = 0;
            total_procesado = 0;
            validos = 0;
            rechazados = 0;
            mayor_valor = 0.0f;
            menor_valor = 0.0f;
            // Leer trabajadores
            System.out.println("¿Cuántos trabajadores va a ingresar?");
            trabajadores = sc.nextInt();
            // Comprobar que por lo menos haya un trabajador
            while (trabajadores < 1) {
                System.out.println("ERROR: -- Por lo menos ingrese un trabajador");
                trabajadores = sc.nextInt();
            }
            // Bucle depende de los trabajadores
            for (i = 1; i <= trabajadores; i++) {
                suma_horas = 0;
                System.out.println("--- INGRESE LOS DATOS DEL TRABAJADOR ---: " + i);
                // Bucle por horas trabajadas en 5 registros
                for (j = 1; j <= 5; j++) {
                    System.out.println("Del 0 al 240, ¿cuántas horas trabajó en el registro " + j + "?");
                    horas = sc.nextInt();
                    total_procesado++;
                    // Bucle para que esté dentro del rango indicado (0 al 240)
                    while (horas < 0 || horas > 240) {
                        rechazados++;
                        System.out.println("ERROR: -- Ingrese la cantidad en el rango solicitado (0 al 240)");
                        horas = sc.nextInt();
                        total_procesado++;
                    }
                    // Guardado de valores
                    validos++;
                    suma_horas += horas;
                    s_general_horas += horas;
                    // Condición simple para saber si hay exceso de horas
                    if (horas >= 210) {
                        System.out.println("ALERTA -- El trabajador tiene sobrecarga laboral, en este registro ha hecho demasiadas horas");
                    }
                    // Condición doble para saber cuál fue la jornada más grande y más pequeña
                    if (validos == 1) {
                        mayor_valor = horas;
                        menor_valor = horas;
                    } else {
                        if (horas > mayor_valor) mayor_valor = horas;
                        if (horas < menor_valor) menor_valor = horas;
                    }
                    // Convertimos a entero una división entre las horas dividido para 60
                    selec_horas = (int) horas / 60;
                    // Utilizamos un switch para hacer una clasificación
                    switch (selec_horas) {
                        case 0:
                            clasificacion = "Baja";
                            break;
                        case 1:
                        case 2:
                            clasificacion = "Normal";
                            break;
                        case 3:
                        case 4:
                            clasificacion = "Alta";
                            break;
                        default:
                            clasificacion = "Dato no encontrado";
                            break;
                    }
                    // Condiciones anidadas para realizar una situación
                    if (clasificacion.equals("Baja")) {
                        if (horas <= 20) {
                            situacion = "el trabajador tuvo muchas faltas o permisos";
                        } else {
                            situacion = "el trabajador cubrió apenas medio tiempo";
                        }
                    } else {
                        if (horas >= 180) {
                            situacion = "ALERTA == el trabajador aplica para pago de horas extras";
                        } else {
                            situacion = "el trabajador cumplió con su jornada habitual";
                        }
                    }
                    // Presentar clasificación del registro
                    System.out.println("====El trabajador ha tenido una asistencia: " + clasificacion + " - Por lo tanto " + situacion +" ====" );
                }
                // Presentar las horas acumuladas del trabajador en los 5 registros
                System.out.println("===============================================================================");
                System.out.println("EL TRABAJADOR " + i + " HA ACUMULADO UN TOTAL DE " + suma_horas + " horas");
                System.out.println("===============================================================================");
            }
            // Promedio dividido para los registros válidos 
            promedio = (float) s_general_horas / validos;
            // Clasificación final
            if (promedio >= 150) {
                clasificacion_final = "La empresa ha tenido un alto ritmo de producción y horas extras";
            } else {
                if (promedio >= 80) {
                    clasificacion_final = "La empresa ha tenido una asistencia normal de sus trabajadores";
                } else {
                    clasificacion_final = "La empresa ha tenido bajo rendimiento y muchas faltas";
                }
            }
            // Presentar por pantalla
            System.out.println("El total de procesos es: " + total_procesado);
            System.out.println("Datos ingresados válidos: " + validos);
            System.out.println("Datos ingresados rechazados: " + rechazados);
            System.out.println("El promedio entre los trabajadores es: " + promedio);
            System.out.println("La jornada más grande es de: " + mayor_valor + " horas");
            System.out.println("La jornada más pequeña es de: " + menor_valor + " horas");
            System.out.println("Con los resultados obtenidos se evaluó que: " + clasificacion_final);
            // Comprobar si se quiere repetir la operación
            System.out.println("¿Quiere repetir la operación? (S = Sí / N = Salir):");
            repetir_operacion = sc.next();
        } while (repetir_operacion.equalsIgnoreCase("s"));
        sc.close();
    }
}