import java.util.Scanner;
public class Eje8{
    public static void main(String[]args){
       // Definir variables
        int facturas, i, j, selec_importe, total_procesado, validos, rechazados;
        float importe, suma_importe, s_general_importe, promedio, mayor_valor, menor_valor;
        String clasificacion = "", situacion = "", clasificacion_final = "", repetir_operacion = "";
        Scanner sc = new Scanner(System.in);
        // Bucle para repetir la operación
        do {
            s_general_importe = 0.0f;
            total_procesado = 0;
            validos = 0;
            rechazados = 0;
            mayor_valor = 0.0f;
            menor_valor = 0.0f;
            // Leer facturas
            System.out.println("¿Cuántas facturas va a ingresar?");
            facturas = sc.nextInt();
            // Comprobar que por lo menos haya una factura
            while (facturas < 1) {
                System.out.println("ERROR: -- Por lo menos ingrese una factura");
                facturas = sc.nextInt();
            }
            // Bucle depende de las facturas
            for (i = 1; i <= facturas; i++) {
                suma_importe = 0.0f;
                System.out.println("--- INGRESE LOS DATOS DE LA FACTURA ---: " + i);
                // Bucle por importe en 5 registros
                for (j = 1; j <= 5; j++) {
                    System.out.println("Del 1 al 10000, ¿cuál fue el importe en dólares en el registro " + j + "?");
                    importe = sc.nextFloat();
                    total_procesado++;
                    // Bucle para que esté dentro del rango indicado (1 al 10000)
                    while (importe < 1 || importe > 10000) {
                        rechazados++;
                        System.out.println("ERROR: -- Ingrese la cantidad en el rango solicitado (1 al 10000)");
                        importe = sc.nextFloat();
                        total_procesado++;
                    }
                    // Guardado de valores
                    validos++;
                    suma_importe += importe;
                    s_general_importe += importe;
                    // Condición simple para saber si hay un monto muy alto
                    if (importe >= 8500) {
                        System.out.println("ALERTA -- La factura tiene un importe muy alto, en este registro supera el límite normal");
                    }
                    // Condición doble para saber cuál fue el importe más grande y más pequeño
                    if (validos == 1) {
                        mayor_valor = importe;
                        menor_valor = importe;
                    } else {
                        if (importe > mayor_valor) mayor_valor = importe;
                        if (importe < menor_valor) menor_valor = importe;
                    }
                    // Convertimos a entero una división entre el importe dividido para 2500
                    selec_importe = (int) importe / 2500;
                    // Utilizamos un switch para hacer una clasificación
                    switch (selec_importe) {
                        case 0:
                            clasificacion = "Bajo";
                            break;
                        case 1:
                        case 2:
                            clasificacion = "Normal";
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
                        if (importe <= 1000) {
                            situacion = "la operación corresponde a un gasto menor";
                        } else {
                            situacion = "la operación corresponde a una compra básica";
                        }
                    } else {
                        if (importe >= 7500) {
                            situacion = "ALERTA == la factura requiere retención de impuestos";
                        } else {
                            situacion = "la operación tiene un movimiento comercial regular";
                        }
                    }
                    // Presentar clasificación del registro
                    System.out.println("====La factura ha tenido un importe: " + clasificacion + " - Por lo tanto " + situacion +" ====" );
                }
                // Presentar el importe acumulado de la factura en los 5 registros
                System.out.println("===============================================================================");
                System.out.println("LA FACTURA " + i + " HA ACUMULADO UN TOTAL DE " + suma_importe + " dólares");
                System.out.println("===============================================================================");
            }
            // Promedio dividido para los registros válidos 
            promedio = s_general_importe / validos;
            // Clasificación final
            if (promedio >= 5000) {
                clasificacion_final = "La empresa ha manejado operaciones de alto valor";
            } else {
                if (promedio >= 2500) {
                    clasificacion_final = "La empresa ha tenido un flujo de facturación normal";
                } else {
                    clasificacion_final = "La empresa ha registrado mayormente operaciones de bajo monto";
                }
            }
            // Presentar por pantalla
            System.out.println("El total de procesos es: " + total_procesado);
            System.out.println("Datos ingresados válidos: " + validos);
            System.out.println("Datos ingresados rechazados: " + rechazados);
            System.out.println("El promedio entre las facturas es: " + promedio);
            System.out.println("El importe más grande es de: " + mayor_valor + " dólares");
            System.out.println("El importe más pequeño es de: " + menor_valor + " dólares");
            System.out.println("Con los resultados obtenidos se evaluó que: " + clasificacion_final);
            // Comprobar si se quiere repetir la operación
            System.out.println("¿Quiere repetir la operación? (S = Sí / N = Salir):");
            repetir_operacion = sc.next();
        } while (repetir_operacion.equalsIgnoreCase("s"));
        sc.close();
    }
}