import java.util.Scanner;

public class Eje11 {
    public static void main(String[] args) {
        // Definir variables
        int conductores, i, j, selec_distancia, total_procesado, validos, rechazados, distancia, suma_distancia, s_general_distancia;
        int op, mejor_conductor, peor_conductor, viajes_largos, ya_ingreso;
        float promedio, prom_conductor, mayor_valor, menor_valor, mayor_grupo, menor_grupo, porc_validos, porc_rechazados;
        String clasificacion = "", situacion = "", clasificacion_final = "", estado_grupo = "";
        
        Scanner sc = new Scanner(System.in);
        
        // Inicializo todo en 0 para que no me de error si entran directo a la opcion 2
        ya_ingreso = 0;
        s_general_distancia = 0;
        total_procesado = 0;
        validos = 0;
        rechazados = 0;
        viajes_largos = 0;
        mayor_valor = 0.0f;
        menor_valor = 0.0f;
        mayor_grupo = 0.0f;
        menor_grupo = 0.0f;
        mejor_conductor = 0;
        peor_conductor = 0;
        promedio = 0.0f;
        porc_validos = 0.0f;
        porc_rechazados = 0.0f;
        clasificacion_final = "";
        
        // Bucle para el menu principal
        do {
            System.out.println("==========================================");
            System.out.println("      MENU DE CONTROL DE VIAJES");
            System.out.println("==========================================");
            System.out.println("1. Ingresar datos de los conductores");
            System.out.println("2. Ver los ultimos resultados");
            System.out.println("3. Salir");
            System.out.println("Elija una opcion:");
            op = sc.nextInt();
            
            switch (op) {
                case 1:
                    // Reinicio variables cada vez que se ingresan datos nuevos
                    s_general_distancia = 0;
                    total_procesado = 0;
                    validos = 0;
                    rechazados = 0;
                    viajes_largos = 0;
                    mayor_valor = 0.0f;
                    menor_valor = 0.0f;
                    mayor_grupo = 0.0f;
                    menor_grupo = 0.0f;
                    mejor_conductor = 0;
                    peor_conductor = 0;
                    
                    // Pedir cuantos conductores son
                    System.out.println("¿Cuantos conductores va a ingresar?");
                    conductores = sc.nextInt();
                    
                    // Validar que sea minimo 1
                    while (conductores < 1) {
                        System.out.println("ERROR: -- por lo menos ingrese un conductor");
                        conductores = sc.nextInt();
                    }
                    
                    // Ciclo Para para cada conductor
                    for (i = 1; i <= conductores; i++) {
                        suma_distancia = 0;
                        System.out.println("==== DATOS DEL CONDUCTOR " + i + " =====");
                        
                        // Ciclo Para de los 5 viajes
                        for (j = 1; j <= 5; j++) {
                            System.out.println("Del 1 al 500, ¿cuantos kilometros recorrio en el viaje " + j + "?");
                            distancia = sc.nextInt();
                            total_procesado = total_procesado + 1;
                            
                            // Validar que este entre 1 y 500
                            while (distancia < 1 || distancia > 500) {
                                rechazados = rechazados + 1;
                                System.out.println("ERROR: ingrese la cantidad en el rango solicitado (1 al 500)");
                                distancia = sc.nextInt();
                                total_procesado = total_procesado + 1;
                            }
                            
                            // Sumar y contar los validos
                            validos = validos + 1;
                            suma_distancia = suma_distancia + distancia;
                            s_general_distancia = s_general_distancia + distancia;
                            
                            // Condicion simple para los viajes especiales
                            if (distancia >= 400) {
                                viajes_largos = viajes_largos + 1;
                                System.out.println("ALERTA -- Viaje largo registrado");
                            }
                            
                            // Condicion doble para sacar el mayor y menor viaje
                            if (validos == 1) {
                                mayor_valor = distancia;
                                menor_valor = distancia;
                            } else {
                                if (distancia > mayor_valor) {
                                    mayor_valor = distancia;
                                }
                                if (distancia < menor_valor) {
                                    menor_valor = distancia;
                                }
                            }
                            
                            // Division entera entre 125 para el Segun
                            selec_distancia = (int) (distancia / 125);
                            
                            switch (selec_distancia) {
                                case 0:
                                    clasificacion = "Corta";
                                    break;
                                case 1:
                                case 2:
                                    clasificacion = "Media";
                                    break;
                                case 3:
                                case 4:
                                    clasificacion = "Larga";
                                    break;
                            }
                            
                            // Condiciones anidadas
                            if (clasificacion.equals("Corta")) {
                                if (i <= 2) {
                                    situacion = "ruta urbana";
                                } else {
                                    situacion = "viaje corto";
                                }
                            } else {
                                if (distancia >= 350) {
                                    situacion = "viaje largo del conductor";
                                } else {
                                    situacion = "ruta normal";
                                }
                            }
                            
                            System.out.println("== Distancia: " + clasificacion + " por lo tanto " + situacion + " ==");
                        }
                        
                        // Sacar promedio de este conductor
                        prom_conductor = (float) suma_distancia / 5;
                        
                        if (prom_conductor >= 300) {
                            estado_grupo = "Alto";
                        } else {
                            if (prom_conductor >= 150) {
                                estado_grupo = "Normal";
                            } else {
                                estado_grupo = "Bajo";
                            }
                        }
                        
                        // Comparar grupos para ver quien recorrio mas y menos
                        if (i == 1) {
                            mayor_grupo = suma_distancia;
                            menor_grupo = suma_distancia;
                            mejor_conductor = i;
                            peor_conductor = i;
                        } else {
                            if (suma_distancia > mayor_grupo) {
                                mayor_grupo = suma_distancia;
                                mejor_conductor = i;
                            }
                            if (suma_distancia < menor_grupo) {
                                menor_grupo = suma_distancia;
                                peor_conductor = i;
                            }
                        }
                        
                        // Informe al terminar el grupo
                        System.out.println("==========================================");
                        System.out.println("RESUMEN DEL CONDUCTOR " + i);
                        System.out.println("Total recorrido: " + suma_distancia + " km");
                        System.out.println("Promedio del conductor: " + prom_conductor + " km");
                        System.out.println("Nivel del grupo: " + estado_grupo);
                        System.out.println("==========================================");
                    }
                    
                    // Evitar division para cero antes de sacar promedios y porcentajes
                    if (validos > 0) {
                        promedio = (float) s_general_distancia / validos;
                    } else {
                        promedio = 0.0f;
                    }
                    
                    if (total_procesado > 0) {
                        porc_validos = (float) (validos * 100) / total_procesado;
                        porc_rechazados = (float) (rechazados * 100) / total_procesado;
                    } else {
                        porc_validos = 0.0f;
                        porc_rechazados = 0.0f;
                    }
                    
                    // Clasificacion final
                    if (promedio >= 300) {
                        clasificacion_final = "Operacion alta";
                    } else {
                        if (promedio >= 150) {
                            clasificacion_final = "Operacion normal";
                        } else {
                            clasificacion_final = "Operacion baja";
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
                        System.out.println("Validos: " + validos + " con un porcentaje de  (" + porc_validos + "%)");
                        System.out.println("Rechazados: " + rechazados + " con un porcentaje de (" + porc_rechazados + "%)");
                        System.out.println("Viajes largos: " + viajes_largos);
                        System.out.println("Total kilometros: " + s_general_distancia + " km");
                        System.out.println("Promedio general: " + promedio + " km");
                        System.out.println("Mayor distancia: " + mayor_valor + " km");
                        System.out.println("Menor distancia: " + menor_valor + " km");
                        System.out.println("Conductor que mas recorrio: " + mejor_conductor + " con " + mayor_grupo + " km");
                        System.out.println("Conductor que menos recorrio: " + peor_conductor + " con " + menor_grupo + " km");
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