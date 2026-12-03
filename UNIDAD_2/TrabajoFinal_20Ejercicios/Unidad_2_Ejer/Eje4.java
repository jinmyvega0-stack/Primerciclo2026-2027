import java.util.Scanner;
public class Eje4{
    public static void main(String[]args){
       // Definir variables
        int pacientes, i, j, selec_prioridad, total_procesado, validos, rechazados, prioridad, suma_prioridad, s_general_prioridad;
        float promedio, mayor_valor, menor_valor;
        String clasificacion = "", situacion = "", clasificacion_final = "", repetir_operacion = "";
        Scanner sc = new Scanner(System.in);
        // Bucle para repetir la operación
        do {
            s_general_prioridad = 0;
            total_procesado = 0;
            validos = 0;
            rechazados = 0;
            mayor_valor = 0.0f;
            menor_valor = 0.0f;
            // Leer pacientes
            System.out.println("¿Cuántos pacientes va a ingresar?");
            pacientes = sc.nextInt();
            // Comprobar que por lo menos haya un paciente
            while (pacientes < 1) {
                System.out.println("ERROR: -- Por lo menos ingrese un paciente");
                pacientes = sc.nextInt();
            }
            // Bucle depende de los pacientes
            for (i = 1; i <= pacientes; i++) {
                suma_prioridad = 0;
                System.out.println("--- INGRESE LOS DATOS DEL PACIENTE ---: " + i);
                // Bucle por prioridad semanal 5 semanas
                for (j = 1; j <= 5; j++) {
                    System.out.println("Del 1 al 100, ¿qué tanta prioridad tuvo el paciente en la semana " + j + "?");
                    prioridad = sc.nextInt();
                    total_procesado++;
                    // Bucle para que esté dentro del rango indicado (1 al 100)
                    while (prioridad < 1 || prioridad > 100) {
                        rechazados++;
                        System.out.println("ERROR: -- Ingrese la cantidad en el rango solicitado (1 al 100)");
                        prioridad = sc.nextInt();
                        total_procesado++;
                    }
                    // Guardado de valores
                    validos++;
                    suma_prioridad += prioridad;
                    s_general_prioridad += prioridad;
                    // Condición simple para saber si se le ha dado mucha prioridad al paciente
                    if (prioridad >= 90) {
                        System.out.println("ALERTA -- El paciente se encuentra grave, en esta semana ha recibido mucha prioridad");
                    }
                    // Condición doble para saber cuál fue la prioridad más grande y más pequeña
                    if (validos == 1) {
                        mayor_valor = prioridad;
                        menor_valor = prioridad;
                    } else {
                        if (prioridad > mayor_valor) mayor_valor = prioridad;
                        if (prioridad < menor_valor) menor_valor = prioridad;
                    }
                    // Convertimos a entero una división entre la prioridad dividido para 25
                    selec_prioridad = (int) prioridad / 25;
                    // Utilizamos un switch para hacer una clasificación
                    switch (selec_prioridad) {
                        case 0:
                            clasificacion = "Minima";
                            break;
                        case 1:
                        case 2:
                            clasificacion = "Normal";
                            break;
                        case 3:
                        case 4:
                            clasificacion = "Alarmante";
                            break;
                        default:
                            clasificacion = "Dato no encontrado";
                            break;
                    }
                    // Condiciones anidadas para realizar una situación
                    if (clasificacion.equals("Minima")) {
                        if (prioridad <= 12) {
                            situacion = "el paciente ha ido a un chequeo de rutina";
                        } else {
                            situacion = "el paciente ha ido por molestias leves";
                        }
                    } else {
                        if (prioridad >= 75) {
                            situacion = "ALERTA == el paciente necesita hacerse chequeos de inmediato";
                        } else {
                            situacion = "el paciente ha tenido una enfermedad cotidiana";
                        }
                    }
                    // Presentar clasificación semanal
                    System.out.println("====El paciente ha tenido una prioridad: " + clasificacion + " - Por lo tanto " + situacion +" ====" );
                }
                // Presentar la prioridad del paciente en las 5 semanas
                System.out.println("===============================================================================");
                System.out.println("EL PACIENTE " + i + " HA RECIBIDO UN NIVEL DE PRIORIDAD DE " + suma_prioridad + " puntos");
                System.out.println("===============================================================================");
            }
            // Promedio dividido para los registros válidos 
            promedio = (float) s_general_prioridad / validos;
            // Clasificación final
            if (promedio >= 50) {
                clasificacion_final = "El hospital ha tenido muchos pacientes enfermos de gravedad";
            } else {
                if (promedio >= 25) {
                    clasificacion_final = "El hospital ha tenido pacientes con enfermedades comunes";
                } else {
                    clasificacion_final = "El hospital ha tenido pacientes con chequeos de rutina";
                }
            }
            // Presentar por pantalla
            System.out.println("El total de procesos es: " + total_procesado);
            System.out.println("Datos ingresados válidos: " + validos);
            System.out.println("Datos ingresados rechazados: " + rechazados);
            System.out.println("El promedio entre los pacientes es: " + promedio);
            System.out.println("La prioridad más grande es de: " + mayor_valor + " puntos");
            System.out.println("La prioridad más pequeña es de: " + menor_valor + " puntos");
            System.out.println("Con los resultados obtenidos se evaluó que: " + clasificacion_final);
            // Comprobar si se quiere repetir la operación
            System.out.println("¿Quiere repetir la operación? (S = Sí / N = Salir):");
            repetir_operacion = sc.next();
        } while (repetir_operacion.equalsIgnoreCase("s"));
        sc.close();
    }
}