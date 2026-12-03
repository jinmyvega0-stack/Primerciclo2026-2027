import java.util.Scanner;

public class Eje16 {
    public static void main(String[] args) {
        // Definir variables
        int huespedes , i, j , selec_noches , total_procesado,  validos, rechazados, noches, suma_noches, s_general_noches;
        int op , mayor_huesped, menor_huesped, estadias_largas, ya_ingreso;
        float promedio, prom_huesped, mayor_valor , menor_valor , mayor_grupo, menor_grupo, porc_validos, porc_rechazados;
        String clasificacion = "", situacion = "", clasificacion_final = "", estado_grupo = "";
        
        Scanner sc = new Scanner(System.in);
        
        // Inicializo todo en 0 para que no me de error si entran directo a la opcion 2
        ya_ingreso=0;
        s_general_noches = 0;
        total_procesado =  0;
        validos = 0;
        rechazados= 0;
        estadias_largas = 0;
        mayor_valor = 0.0f;
        menor_valor =  0.0f;
        mayor_grupo=  0.0f;
        menor_grupo = 0.0f;
        mayor_huesped =  0;
        menor_huesped =  0;
        promedio = 0.0f;
        porc_validos = 0.0f;
        porc_rechazados= 0.0f;
        clasificacion_final = "";
        
        
        // Bucle para el menu principal
        do {
            System.out.println("==========================================");
            System.out.println("      MENU DE CONTROL DE RESERVACIONES");
            System.out.println("==========================================");
            System.out.println("1. Ingresar datos de los huespedes");
            System.out.println("2. Ver los ultimos resultados");
            System.out.println("3. Salir");
            System.out.println("Elija una opcion:");
            op = sc.nextInt();
            
            switch (op) {
                case 1:
                    // Reinicio variables cada vez que se ingresan datos nuevos
                    s_general_noches = 0;
                    total_procesado=0;
                    validos =   0;
                    rechazados = 0;
                    estadias_largas =  0;
                    mayor_valor = 0.0f;
                    menor_valor= 0.0f;
                    mayor_grupo = 0.0f;
                    menor_grupo =  0.0f;
                    mayor_huesped = 0;
                    menor_huesped=0;
                    
                    // Pedir cuantos huespedes son
                    System.out.println("¿Cuantos huespedes va a ingresar?");
                    huespedes =  sc.nextInt();
                    
                    // Validar que sea minimo 1
                    while (huespedes < 1) {
                        System.out.println("ERROR: -- por lo menos ingrese un huesped");
                        huespedes =  sc.nextInt();
                    }
                    
                    // Ciclo Para para cada huesped
                    for (i = 1;  i <= huespedes; i++) {
                        suma_noches =  0;
                        System.out.println("==== DATOS DEL HUESPED " +  i + " =====");
                        
                        // Ciclo Para de los 5 registros
                        for (j = 1; j <= 5;  j++) {
                            System.out.println("Del 1 al 30, ¿cuantas noches reservo en el registro " +  j +  "?");
                            noches = sc.nextInt();
                            total_procesado = total_procesado + 1;
                            
                            // Validar que este entre 1 y 30
                            while (noches < 1  ||  noches > 30) {
                                rechazados = rechazados + 1;
                                System.out.println("ERROR: ingrese la cantidad en el rango solicitado (1 al 30)");
                                noches = sc.nextInt();
                                total_procesado = total_procesado + 1;
                            }
                            
                            // Sumar y contar los validos
                            validos =   validos + 1;
                            suma_noches = suma_noches + noches;
                            s_general_noches= s_general_noches + noches;
                            
                            // Condicion simple para las estadias especiales
                            if (noches >= 25) {
                                estadias_largas = estadias_largas + 1;
                                System.out.println(" ALERTA -- Estadia larga registrada");
                            }
                            
                            // Condicion doble para sacar la mayor y menor reserva
                            if (validos == 1) {
                                mayor_valor = noches;
                                menor_valor= noches;
                            } else {
                                if (noches > mayor_valor) {
                                    mayor_valor =  noches;
                                }
                                if (noches < menor_valor) {
                                    menor_valor = noches;
                                }
                            }
                            
                            // Division entera entre 10 para el Segun
                            selec_noches = (int) (noches / 10);
                            
                            switch (selec_noches) {
                                case 0:
                                    clasificacion = "Corta";
                                    break;
                                case 1:
                                    clasificacion =  "Media";
                                    break;
                                case 2:
                                case 3:
                                    clasificacion = "Larga";
                                    break;
                            }
                            
                            // Condiciones anidadas
                            if (clasificacion.equals("Corta")) {
                                if (i <= 2) {
                                    situacion = "estadia de paso";
                                } else {
                                    situacion =  "reserva corta";
                                }
                            } else {
                                if (noches >= 20) {
                                    situacion = "estadia prolongada del huesped";
                                } else {
                                    situacion = "reserva normal";
                                }
                            }
                            
                            System.out.println("== Reserva: " +  clasificacion + " por lo tanto " +  situacion + " ==");
                        }
                        
                        
                        // Sacar promedio de este huesped
                        prom_huesped =  (float) suma_noches / 5;
                        
                        if (prom_huesped >= 20) {
                            estado_grupo = "Alto";
                        } else {
                            if (prom_huesped >= 10) {
                                estado_grupo =  "Normal";
                            } else {
                                estado_grupo = "Bajo";
                            }
                        }
                        
                        // Comparar grupos para ver quien reservo mas y menos
                        if (i == 1) {
                            mayor_grupo = suma_noches;
                            menor_grupo= suma_noches;
                            mayor_huesped = i ;
                            menor_huesped =  i ;
                        } else {
                            if (suma_noches > mayor_grupo) {
                                mayor_grupo = suma_noches;
                                mayor_huesped = i ;
                            }
                            if (suma_noches < menor_grupo) {
                                menor_grupo =  suma_noches;
                                menor_huesped =  i ;
                            }
                        }
                        
                        // Informe al terminar el grupo
                        System.out.println("==========================================");
                        System.out.println("RESUMEN DEL HUESPED " +  i);
                        System.out.println("Total noches: " + suma_noches +  " noches");
                        System.out.println("Promedio del huesped: " +  prom_huesped + " noches");
                        System.out.println("Nivel del grupo: " + estado_grupo);
                        System.out.println("==========================================");
                    }
                    
                    // Evitar division para cero antes de sacar promedios y porcentajes
                    if (validos > 0) {
                        promedio = (float) s_general_noches / validos;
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
                    if (promedio >= 20) {
                        clasificacion_final = "Ocupacion alta";
                    } else {
                        if (promedio >= 10) {
                            clasificacion_final =  "Ocupacion normal";
                        } else {
                            clasificacion_final = "Ocupacion baja";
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
                        System.out.println("Total procesado: " +  total_procesado);
                        System.out.println("Validos: " + validos +  " con un porcentaje de (" + porc_validos + "%)");
                        System.out.println("Rechazados: " +  rechazados + " con un porcentaje de (" +  porc_rechazados + "%)");
                        System.out.println("Estadias largas: " + estadias_largas);
                        System.out.println("Total noches: " +  s_general_noches + " noches");
                        System.out.println("Promedio general: " + promedio +  " noches");
                        System.out.println("Mayor reserva: " +  mayor_valor + " noches");
                        System.out.println("Menor reserva: " + menor_valor +  " noches");
                        System.out.println("Huesped con mas noches: " +  mayor_huesped + " con " +  mayor_grupo + " noches");
                        System.out.println("Huesped con menos noches: " + menor_huesped +  " con " + menor_grupo +  " noches");
                        System.out.println("Clasificacion final: " + clasificacion_final);
                        System.out.println("--------------------------------------------------");
                    } else {
                        System.out.println("ERROR: Todavia no hay datos ingresados");
                    }
                    break;
                    
                case 3:
                    System.out.println("Saliendo del programa...") ;
                    break;
                    
                default:
                    System.out.println("ERROR: Opcion incorrecta") ;
                    break;
            }
            
        } while (op != 3);
        
        sc.close();
    }
}