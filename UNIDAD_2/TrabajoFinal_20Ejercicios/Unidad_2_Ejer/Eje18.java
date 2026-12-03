import java.util.Scanner;

public class Eje18 {
    public static void main(String[] args) {
        // Definir variables
        int facturas , i ,  j , selec_importe,total_procesado,  validos, rechazados, importe,suma_importe,  s_general_importe;
        int op ,  mayor_factura  , menor_factura,importes_altos ,  ya_ingreso;
        float promedio,prom_factura ,  mayor_valor, menor_valor,  mayor_grupo,menor_grupo,  porc_validos, porc_rechazados, impuesto, suma_impuesto, s_general_impuesto;
        String clasificacion = "",  situacion = "",clasificacion_final = "",  estado_grupo = "";
        
        Scanner sc = new Scanner(System.in);
        
        // Inicializo todo en 0 para que no me de error si entran directo a la opcion 2
        ya_ingreso=0;
        s_general_importe = 0;
        s_general_impuesto =  0.0f;
        total_procesado =  0;
        validos = 0;
        rechazados= 0;
        importes_altos = 0;
        mayor_valor = 0.0f;
        menor_valor =  0.0f;
        mayor_grupo= 0.0f;
        menor_grupo = 0.0f;
        mayor_factura = 0;
        menor_factura =  0;
        promedio = 0.0f;
        porc_validos = 0.0f;
        porc_rechazados= 0.0f;
        clasificacion_final = "";
        
        
        // Bucle para el menu principal
        do {
            System.out.println("==========================================");
            System.out.println("      MENU DE CONTROL DE FACTURAS");
            System.out.println("==========================================");
            System.out.println("1. Ingresar datos de las facturas");
            System.out.println("2. Ver los ultimos resultados");
            System.out.println("3. Salir");
            System.out.println("Elija una opcion:");
            op = sc.nextInt();
            
            switch (op) {
                case 1:
                    // Reinicio variables cada vez que se ingresan datos nuevos
                    s_general_importe = 0;
                    s_general_impuesto=0.0f;
                    total_procesado=0;
                    validos =  0;
                    rechazados = 0;
                    importes_altos =  0;
                    mayor_valor = 0.0f;
                    menor_valor= 0.0f;
                    mayor_grupo = 0.0f;
                    menor_grupo =  0.0f;
                    mayor_factura = 0;
                    menor_factura=0;
                    
                    // Pedir cuantas facturas son
                    System.out.println("¿Cuantas facturas va a ingresar?");
                    facturas = sc.nextInt();
                    
                    // Validar que sea minimo 1
                    while (facturas < 1) {
                        System.out.println("ERROR: -- por lo menos ingrese una factura");
                        facturas = sc.nextInt();
                    }
                    
                    // Ciclo Para para cada factura
                    for (i = 1;  i <= facturas; i++) {
                        suma_importe =   0;
                        suma_impuesto = 0.0f;
                        System.out.println("==== DATOS DE LA FACTURA " + i +  " =====");
                        
                        // Ciclo Para de los 5 registros
                        for (j = 1; j <= 5;  j++) {
                            System.out.println("Del 1 al 10000, ¿cual fue el importe en el registro " +  j + "?");
                            importe = sc.nextInt();
                            total_procesado = total_procesado + 1;
                            
                            // Validar que este entre 1 y 10000
                            while (importe < 1  ||  importe > 10000) {
                                rechazados = rechazados + 1;
                                System.out.println("ERROR: ingrese la cantidad en el rango solicitado (1 al 10000)");
                                importe = sc.nextInt();
                                total_procesado = total_procesado + 1;
                            }
                            
                            // Calcular impuesto del 15% y sumar validos
                            impuesto = importe * 0.15f;
                            validos =  validos + 1;
                            suma_importe = suma_importe + importe;
                            suma_impuesto =  suma_impuesto + impuesto;
                            s_general_importe= s_general_importe + importe;
                            s_general_impuesto = s_general_impuesto + impuesto;
                            
                            // Condicion simple para los importes especiales
                            if (importe >= 8000) {
                                importes_altos = importes_altos + 1;
                                System.out.println("ALERTA -- Importe elevado registrado");
                            }
                            
                            // Condicion doble para sacar el mayor y menor importe
                            if (validos == 1) {
                                mayor_valor = importe;
                                menor_valor= importe;
                            } else {
                                if (importe > mayor_valor) {
                                    mayor_valor =  importe;
                                }
                                if (importe < menor_valor) {
                                    menor_valor = importe;
                                }
                            }
                            
                            // Division entera entre 2500 para el Segun
                            selec_importe = (int) (importe / 2500);
                            
                            switch (selec_importe) {
                                case 0:
                                    clasificacion = "Bajo";
                                    break;
                                case 1:
                                case 2:
                                    clasificacion =  "Medio";
                                    break;
                                case 3:
                                case 4:
                                    clasificacion = "Alto";
                                    break;
                            }
                            
                            // Condiciones anidadas
                            if (clasificacion.equals("Bajo")) {
                                if (i <= 2) {
                                    situacion = "consumo menor";
                                } else {
                                    situacion =  "importe bajo";
                                }
                            } else {
                                if (importe >= 7500) {
                                    situacion = "monto elevado de la factura";
                                } else {
                                    situacion = "importe normal";
                                }
                            }
                            
                            System.out.println("== Importe: " + clasificacion +  " (IVA: $" + impuesto + ") por lo tanto " + situacion + " ==");
                        }
                        
                        
                        // Sacar promedio de esta factura
                        prom_factura =  (float) suma_importe / 5;
                        
                        if (prom_factura >= 6000) {
                            estado_grupo = "Alto";
                        } else {
                            if (prom_factura >= 3000) {
                                estado_grupo =  "Normal";
                            } else {
                                estado_grupo = "Bajo";
                            }
                        }
                        
                        // Comparar grupos para ver cual tuvo mas y menos importe
                        if (i == 1) {
                            mayor_grupo = suma_importe;
                            menor_grupo= suma_importe;
                            mayor_factura = i;
                            menor_factura =  i;
                        } else {
                            if (suma_importe > mayor_grupo) {
                                mayor_grupo = suma_importe;
                                mayor_factura = i;
                            }
                            if (suma_importe < menor_grupo) {
                                menor_grupo =  suma_importe;
                                menor_factura = i;
                            }
                        }
                        
                        // Informe al terminar el grupo
                        System.out.println("==========================================");
                        System.out.println("RESUMEN DE LA FACTURA " +  i);
                        System.out.println("Total importe: $" + suma_importe);
                        System.out.println("Total impuestos: $" +  suma_impuesto);
                        System.out.println("Promedio de la factura: $" +  prom_factura);
                        System.out.println("Nivel del grupo: " + estado_grupo);
                        System.out.println("==========================================");
                    }
                    
                    // Evitar division para cero antes de sacar promedios y porcentajes
                    if (validos > 0) {
                        promedio = (float) s_general_importe / validos;
                    } else {
                        promedio=0.0f;
                    }
                    
                    if (total_procesado > 0) {
                        porc_validos =  (float) (validos * 100) / total_procesado;
                        porc_rechazados = (float) (rechazados * 100) / total_procesado;
                    } else {
                        porc_validos = 0.0f;
                        porc_rechazados= 0.0f;
                    }
                    
                    // Clasificacion final
                    if (promedio >= 6000) {
                        clasificacion_final = "Facturacion alta";
                    } else {
                        if (promedio >= 3000) {
                            clasificacion_final =  "Facturacion normal";
                        } else {
                            clasificacion_final = "Facturacion baja";
                        }
                    }
                    
                    // Cambiar la bandera a 1 porque ya hay datos guardados
                    ya_ingreso = 1;
                    System.out.println("Datos procesados correctamente. Seleccione la opcion 2 para ver el informe general.");
                    break;
                    
                case 2:
                    // Revisar la bandera antes de mostrar
                    if (ya_ingreso == 1) {
                        System.out.println("--------------------------------------------------");
                        System.out.println("INFORME GENERAL");
                        System.out.println("--------------------------------------------------");
                        System.out.println("Total procesado: " + total_procesado);
                        System.out.println("Validos: " +  validos + " con un porcentaje de (" +  porc_validos + "%)");
                        System.out.println("Rechazados: " + rechazados +  " con un porcentaje de (" + porc_rechazados +  "%)");
                        System.out.println("Importes elevados: " + importes_altos);
                        System.out.println("Total importes: $" +  s_general_importe);
                        System.out.println("Total impuestos: $" + s_general_impuesto);
                        System.out.println("Promedio general: $" + promedio);
                        System.out.println("Mayor importe: $" + mayor_valor);
                        System.out.println("Menor importe: $" +  menor_valor);
                        System.out.println("Factura con mayor monto: " + mayor_factura +  " con $" + mayor_grupo);
                        System.out.println("Factura con menor monto: " +  menor_factura + " con $" +  menor_grupo);
                        System.out.println("Clasificacion final: " + clasificacion_final);
                        System.out.println("--------------------------------------------------");
                    } else {
                        System.out.println("ERROR: Todavia no hay datos ingresados");
                    }
                    break;
                    
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                    
                default:
                    System.out.println("ERROR: Opcion incorrecta");
                    break;
            }
            
        } while (op != 3);
        
        sc.close();
    }
}