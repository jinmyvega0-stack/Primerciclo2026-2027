import java.util.Scanner;

public class Eje13 {
    public static void main(String[] args) {
        // Definir variables
        int medidores ,  i , j ,  selec_consumo , total_procesado ,  validos , rechazados, consumo,  suma_consumo, s_general_consumo;
        int op ,  mejor_medidor, peor_medidor,  consumos_altos , ya_ingreso;
        float promedio , prom_medidor ,  mayor_valor , menor_valor ,  mayor_grupo, menor_grupo , porc_validos ,  porc_rechazados;
        String clasificacion = "",  situacion = "", clasificacion_final = "",  estado_grupo = "";
        
        Scanner sc = new Scanner(System.in);
        
        // Inicializo todo en 0 para que no me de error si entran directo a la opcion 2
        ya_ingreso=0;
        s_general_consumo = 0;
        total_procesado =  0;
        validos = 0;
        rechazados= 0;
        consumos_altos = 0;
        mayor_valor = 0.0f;
        menor_valor =  0.0f;
        mayor_grupo=0.0f;
        menor_grupo = 0.0f;
        mejor_medidor = 0;
        peor_medidor =  0;
        promedio =  0.0f;
        porc_validos = 0.0f;
        porc_rechazados= 0.0f;
        clasificacion_final = "";
        
        
        // Bucle para el menu principal
        do {
            System.out.println("==========================================");
            System.out.println("      MENU DE CONTROL DE CONSUMO");
            System.out.println("==========================================");
            System.out.println("1. Ingresar datos de los medidores");
            System.out.println("2. Ver los ultimos resultados");
            System.out.println("3. Salir");
            System.out.println("Elija una opcion:");
            op = sc.nextInt();
            
            switch (op) {
                case 1:
                    // Reinicio variables cada vez que se ingresan datos nuevos
                    s_general_consumo = 0;
                    total_procesado=0;
                    validos =  0;
                    rechazados =  0;
                    consumos_altos =  0;
                    mayor_valor  = 0.0f;
                    menor_valor= 0.0f;
                    mayor_grupo = 0.0f;
                    menor_grupo =  0.0f;
                    mejor_medidor = 0;
                    peor_medidor=0;
                    
                    // Pedir cuantos medidores son
                    System.out.println("¿Cuantos medidores va a ingresar?");
                    medidores = sc.nextInt();
                    
                    // Validar que sea minimo 1
                    while (medidores < 1) {
                        System.out.println("ERROR: -- por lo menos ingrese un medidor");
                        medidores = sc.nextInt();
                    }
                    
                    // Ciclo Para para cada medidor
                    for (i = 1;  i <= medidores; i++) {
                        suma_consumo =  0;
                        System.out.println("==== DATOS DEL MEDIDOR " +  i + " =====");
                        
                        // Ciclo Para de los 5 registros
                        for (j = 1; j <= 5;  j++) {
                            System.out.println("Del 1 al 1000, ¿cuantos kilovatios hora consumio en el registro " +  j +  "?");
                            consumo = sc.nextInt();
                            total_procesado = total_procesado + 1;
                            
                            // Validar  que este entre 1 y 1000
                            while (consumo < 1  ||  consumo > 1000) {
                                rechazados = rechazados + 1;
                                System.out.println("ERROR: ingrese la cantidad en el rango solicitado (1 al 1000)");
                                consumo = sc.nextInt();
                                total_procesado = total_procesado + 1;
                            }
                            
                            // Sumar y contar los validos
                            validos =  validos + 1;
                            suma_consumo = suma_consumo + consumo;
                            s_general_consumo= s_general_consumo + consumo;
                            
                            // Condicion simple para los consumos especiales
                            if (consumo >= 800) {
                                consumos_altos = consumos_altos + 1;
                                System.out.println("ALERTA -- Consumo alto registrado");
                            }
                            
                            // Condicion doble para sacar el mayor y menor consumo
                            if (validos == 1) {
                                mayor_valor = consumo;
                                menor_valor= consumo;
                            } else {
                                if (consumo > mayor_valor) {
                                    mayor_valor =  consumo;
                                }
                                if (consumo < menor_valor) {
                                    menor_valor = consumo;
                                }
                            }
                            
                            // Division entera entre 250 para el Segun
                            selec_consumo = (int) (consumo / 250);
                            
                            switch (selec_consumo) {
                                case 0:
                                    clasificacion = "Bajo";
                                    break;
                                case 1:
                                case 2:
                                    clasificacion =  "Medio";
                                    break;
                                case 3:
                                case 4:
                                    clasificacion = " Alto";
                                    break;
                            }
                            
                            // Condiciones anidadas
                            if (clasificacion.equals("Bajo")) {
                                if (i <= 2) {
                                    situacion = "consumo residencial";
                                } else {
                                    situacion =  "consumo minimo";
                                }
                            } else {
                                if (consumo >= 750) {
                                    situacion = "consumo elevado del medidor";
                                } else {
                                    situacion = "consumo normal";
                                }
                            }
                            
                            System.out.println("== Consumo: " +  clasificacion + " por lo tanto " +  situacion + " ==");
                        }
                        
                        
                        // Sacar promedio de este medidor
                        prom_medidor =   (float) suma_consumo / 5;
                        
                        if (prom_medidor >= 600) {
                            estado_grupo = "Alto";
                        } else {
                            if (prom_medidor >= 300) {
                                estado_grupo =  "Normal";
                            } else {
                                estado_grupo = "Bajo";
                            }
                        }
                        
                        // Comparar grupos para ver quien consumio mas y menos
                        if (i == 1) {
                            mayor_grupo = suma_consumo;
                            menor_grupo= suma_consumo;
                            mejor_medidor = i;
                            peor_medidor =  i;
                        } else {
                            if (suma_consumo > mayor_grupo) {
                                mayor_grupo = suma_consumo;
                                mejor_medidor = i;
                            }
                            if (suma_consumo < menor_grupo) {
                                menor_grupo =  suma_consumo;
                                peor_medidor = i;
                            }
                        }
                        
                        // Informe al terminar el grupo
                        System.out.println("==========================================");
                        System.out.println("RESUMEN DEL MEDIDOR " +  i);
                        System.out.println("Total consumido: " + suma_consumo +  " kWh");
                        System.out.println("Promedio del medidor: " +  prom_medidor + " kWh");
                        System.out.println("Nivel del grupo: " + estado_grupo);
                        System.out.println("==========================================");
                    }
                    
                    // Evitar division para cero antes de sacar promedios y porcentajes
                    if (validos > 0) {
                        promedio = (float) s_general_consumo / validos;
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
                    if (promedio >= 600) {
                        clasificacion_final = "Demanda energetica alta";
                    } else {
                        if (promedio >= 300) {
                            clasificacion_final =  "Demanda energetica normal";
                        } else {
                            clasificacion_final = "Demanda energetica baja";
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
                        System.out.println("Consumos altos: " + consumos_altos);
                        System.out.println("Total consumo: " +  s_general_consumo + " kWh");
                        System.out.println("Promedio general: " + promedio +  " kWh");
                        System.out.println("Mayor consumo: " +  mayor_valor + " kWh");
                        System.out.println("Menor consumo: " + menor_valor +  " kWh");
                        System.out.println("Medidor que mas consumio: " +  mejor_medidor + " con " +  mayor_grupo + " kWh");
                        System.out.println("Medidor que menos consumio: " + peor_medidor +  " con " + menor_grupo +  " kWh");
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