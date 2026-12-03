import java.util.Scanner;
public class Eje10{
    public static void main(String[]args){
       // Definir variables
        int repartidores ,  i , j , selec_entregas , total_procesado , validos , rechazados , entregas , suma_entregas, s_general_entregas;
        float promedio, mayor_valor, menor_valor;
        String clasificacion  = "", situacion =  "", clasificacion_final = "", repetir_operacion = "";
        Scanner sc = new Scanner(System.in);
        // Bucle para repetir la operación
        do {
            s_general_entregas = 0;
            total_procesado = 0;
            validos = 0;
            rechazados = 0;
            mayor_valor = 0.0f;
            menor_valor = 0.0f;
            // Leer repartidores
            System.out.println("¿Cuántos repartidores va a  ingresar?");
            repartidores = sc.nextInt();
            // Comprobar que por lo menos haya un repartidor
            while (repartidores < 1) {
                System.out.println("ERROR: -- Por lo menos ingrese un repartidor");
                repartidores = sc.nextInt();
            }
            // Bucle depende de los repartidores
            for (i = 1; i <= repartidores; i++) {
                suma_entregas = 0;
                System.out.println("--- INGRESE LOS DATOS DEL REPARTIDOR ---: " + i);
                // Bucle por entregas realizadas en 5 registros
                for (j = 1; j <= 5; j++) {
                    System.out.println("Del 0 al 500, ¿cuántos paquetes entregó el repartidor en el registro " + j + "?");
                    entregas = sc.nextInt();
                    total_procesado++;
                    // Bucle para que esté dentro del rango indicado (0 al 500)
                    while (entregas < 0 || entregas > 500) {
                        rechazados++;
                        System.out.println("ERROR: -- Ingrese la cantidad en el rango solicitado (0 al 500)");
                        entregas = sc.nextInt();
                        total_procesado++;
                    }
                    // Guardado de valores
                    validos++;
                    suma_entregas += entregas;
                    s_general_entregas += entregas;
                    // Condición simple para saber si hubo alta productividad
                    if (entregas >= 450) {
                        System.out.println("ALERTA -- El repartidor tuvo una jornada excelente, ha entregado muchos paquetes");
                    }
                    // Condición doble para saber cuál fue la entrega más grande y más pequeña
                    if (validos == 1) {
                        mayor_valor = entregas;
                        menor_valor = entregas;
                    } else {
                        if (entregas > mayor_valor) mayor_valor = entregas;
                        if (entregas < menor_valor) menor_valor = entregas;
                    }
                    // Convertimos a entero una división entre las entregas dividido para 125
                    selec_entregas = (int) entregas / 125;
                    // Utilizamos un switch para hacer una clasificación
                    switch (selec_entregas) {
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
                        if (entregas <= 60) {
                            situacion = "el repartidor tuvo retrasos o inconvenientes en la ruta";
                        } else {
                            situacion = "el repartidor cubrió una ruta corta de reparto";
                        }
                    } else {
                        if (entregas >= 375) {
                            situacion = "DESTACADO == el repartidor aplica para bono por cumplimiento de metas";
                        } else {
                            situacion = "el repartidor cumplió con su reparto habitual";
                        }
                    }
                    // Presentar clasificación del registro
                    System.out.println("====El repartidor ha tenido una entrega: " + clasificacion + " - Por lo tanto " + situacion +" ====" );
                }
                // Presentar los paquetes acumulados del repartidor en los 5 registros
                System.out.println("===============================================================================");
                System.out.println("EL REPARTIDOR " + i + " HA ACUMULADO UN TOTAL DE " + suma_entregas + " paquetes");
                System.out.println("===============================================================================");
            }
            // Promedio dividido para los registros válidos 
            promedio = (float) s_general_entregas / validos;
            // Clasificación final
            if (promedio >= 300) {
                clasificacion_final = "La empresa ha tenido un excelente cumplimiento en las entregas";
            } else {
                if (promedio >= 150) {
                    clasificacion_final = "La empresa ha tenido un ritmo normal de reparto";
                } else {
                    clasificacion_final = "La empresa ha tenido bajo cumplimiento y retrasos en los envíos";
                }
            }
            // Presentar por pantalla
            System.out.println("El total de procesos es: " + total_procesado);
            System.out.println("Datos ingresados válidos: " + validos);
            System.out.println("Datos ingresados rechazados: " + rechazados);
            System.out.println("El promedio entre los repartidores es: " + promedio);
            System.out.println("La entrega más grande es de: " + mayor_valor + " paquetes");
            System.out.println("La entrega más pequeña es de: " + menor_valor + " paquetes");
            System.out.println("Con los resultados obtenidos se evaluó que: " + clasificacion_final);
            // Comprobar si se quiere repetir la operación
            System.out.println("¿Quiere repetir la operación? (S = Sí / N = Salir):");
            repetir_operacion = sc.next();
        } while (repetir_operacion.equalsIgnoreCase("s"));
        sc.close();
    }
}