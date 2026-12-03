import java.util.Scanner;

public class Eje20 {
    public static void main(String[] args) {
        // Definir variables
        int repartidores , i ,  j , selec_paquetes,total_procesado,  validos , rechazados , paquetes,suma_paquetes,  s_general_paquetes;
        int op,  mejor_repartidor , peor_repartidor , entregas_altas,  ya_ingreso;
        float promedio,prom_repartidor ,  mayor_valor, menor_valor,  mayor_grupo,menor_grupo ,  porc_validos, porc_rechazados;
        String clasificacion = "",  situacion = "" , clasificacion_final = "",  estado_grupo = "";
        
        Scanner sc = new Scanner(System.in);
        
        // Inicializo todo en 0 para que no me de error si entran directo a la opcion 2
        ya_ingreso=0;
        s_general_paquetes = 0;
        total_procesado =  0;
        validos = 0;
        rechazados=  0;
        entregas_altas = 0;
        mayor_valor = 0.0f;
        menor_valor =  0.0f;
        mayor_grupo=  0.0f;
        menor_grupo = 0.0f;
        mejor_repartidor = 0;
        peor_repartidor =  0;
        promedio = 0.0f;
        porc_validos = 0.0f;
        porc_rechazados= 0.0f;
        clasificacion_final = "";
        
        
        // Bucle para el menu principal
        do {
            System.out.println("==========================================");
            System.out.println("      MENU DE CONTROL DE ENTREGAS");
            System.out.println("==========================================");
            System.out.println("1. Ingresar datos de los repartidores");
            System.out.println("2. Ver los ultimos resultados");
            System.out.println("3. Salir");
            System.out.println("Elija una opcion:");
            op = sc.nextInt();
            
            switch (op) {
                case 1:
                    // Reinicio variables cada vez que se ingresan datos nuevos
                    s_general_paquetes = 0;
                    total_procesado=0;
                    validos =  0;
                    rechazados = 0;
                    entregas_altas =  0;
                    mayor_valor = 0.0f;
                    menor_valor= 0.0f;
                    mayor_grupo = 0.0f;
                    menor_grupo =  0.0f;
                    mejor_repartidor =  0;
                    peor_repartidor=  0;
                    
                    // Pedir cuantos repartidores son
                    System.out.println("¿Cuantos repartidores va a ingresar?");
                    repartidores = sc.nextInt();
                    
                    // Validar que sea minimo 1
                    while (repartidores < 1) {
                         System.out.println("ERROR: -- por lo menos ingrese un repartidor");
                        repartidores = sc.nextInt();
                    }
                    
                    // Ciclo Para para cada repartidor
                    for (i = 1;  i <= repartidores; i++) {
                        suma_paquetes =  0;
                        System.out.println("==== DATOS DEL REPARTIDOR " + i +  " =====");
                        
                        // Ciclo Para de los 5 registros
                        for (j = 1; j <= 5;  j++) {
                            System.out.println("Del 0 al 500, ¿cuantos paquetes entrego en el registro " +  j + "?");
                            paquetes = sc.nextInt();
                            total_procesado = total_procesado + 1;
                            
                            // Validar que este entre 0 y 500
                            while (paquetes < 0  ||  paquetes > 500) {
                                rechazados = rechazados + 1;
                                System.out.println("ERROR: ingrese la cantidad en el rango solicitado (0 al 500)");
                                paquetes = sc.nextInt();
                                total_procesado = total_procesado + 1;
                            }
                            
                            // Sumar y contar los validos
                            validos =  validos + 1;
                            suma_paquetes = suma_paquetes + paquetes;
                            s_general_paquetes= s_general_paquetes + paquetes;
                            
                            // Condicion simple para las entregas especiales
                            if (paquetes >= 420) {
                                entregas_altas = entregas_altas + 1;
                                System.out.println("ALERTA -- Entrega masiva registrada");
                            }
                            
                            // Condicion doble para sacar la mayor y menor entrega
                            if (validos == 1) {
                                mayor_valor = paquetes;
                                menor_valor= paquetes;
                            } else {
                                if (paquetes > mayor_valor) {
                                    mayor_valor =  paquetes;
                                }
                                if (paquetes < menor_valor) {
                                    menor_valor = paquetes;
                                }
                            }
                            
                            // Division entera entre 125 para el Segun
                            selec_paquetes = (int) (paquetes / 125);
                            
                            switch (selec_paquetes) {
                                case 0:
                                    clasificacion = "Baja";
                                    break;
                                case 1:
                                case 2:
                                    clasificacion =  "Media";
                                    break;
                                case 3:
                                case 4:
                                    clasificacion = "Alta";
                                    break;
                            }
                            
                            // Condiciones anidadas
                            if (clasificacion.equals("Baja")) {
                                if (i <= 2) {
                                    situacion = "ruta local";
                                } else {
                                    situacion =  "entrega minima";
                                }
                            } else {
                                if (paquetes >= 380) {
                                    situacion = "carga destacada del repartidor";
                                } else {
                                    situacion = "entrega normal";
                                }
                            }
                            
                            System.out.println("== Entrega: " + clasificacion +  " por lo tanto " + situacion + " ==");
                        }
                        
                        
                        // Sacar promedio de este repartidor
                        prom_repartidor =  (float) suma_paquetes / 5;
                        
                        if (prom_repartidor >= 350) {
                            estado_grupo = "Alto";
                        } else {
                            if (prom_repartidor >= 180) {
                                estado_grupo =  "Normal";
                            } else {
                                estado_grupo = "Bajo";
                            }
                        }
                        
                        // Comparar grupos para ver quien entrego mas y menos paquetes
                        if (i == 1) {
                            mayor_grupo = suma_paquetes;
                            menor_grupo= suma_paquetes;
                            mejor_repartidor = i;
                            peor_repartidor =  i;
                        } else {
                            if (suma_paquetes > mayor_grupo) {
                                mayor_grupo = suma_paquetes;
                                mejor_repartidor = i;
                            }
                            if (suma_paquetes < menor_grupo) {
                                menor_grupo =  suma_paquetes;
                                peor_repartidor = i;
                            }
                        }
                        
                        // Informe al terminar el grupo
                        System.out.println("==========================================");
                        System.out.println("RESUMEN DEL REPARTIDOR " +  i);
                        System.out.println("Total paquetes: " + suma_paquetes +  " paq");
                        System.out.println("Promedio del repartidor: " +  prom_repartidor + " paq");
                        System.out.println("Nivel del grupo: " + estado_grupo);
                        System.out.println("==========================================");
                    }
                    
                    // Evitar division para cero antes de sacar promedios y porcentajes
                    if (validos > 0) {
                        promedio = (float) s_general_paquetes / validos;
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
                    if (promedio >= 350) {
                        clasificacion_final = "Cumplimiento de entregas alto";
                    } else {
                        if (promedio >= 180) {
                            clasificacion_final =  "Cumplimiento de entregas normal";
                        } else {
                            clasificacion_final = "Cumplimiento de entregas bajo";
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
                        System.out.println("Entregas masivas: " + entregas_altas);
                        System.out.println("Total paquetes: " +  s_general_paquetes + " paq");
                        System.out.println("Promedio general: " + promedio +  " paq");
                        System.out.println("Mayor entrega: " + mayor_valor +  " paq");
                        System.out.println("Menor entrega: " +  menor_valor + " paq");
                        System.out.println("Repartidor con mas entregas: " + mejor_repartidor +  " con " + mayor_grupo +  " paq");
                        System.out.println("Repartidor con menos entregas: " +  peor_repartidor + " con " +  menor_grupo + " paq");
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