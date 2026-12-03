import java.util.Scanner;

public class Eje15{
    public static void main(String[] args) {
        // Definir variables
        int participantes ,  i , j ,  selec_puntos, total_procesado,  validos , rechazados , puntos,  suma_puntos , s_general_puntos;
        int op,  mejor_participante, peor_participante ,  puntajes_altos, ya_ingreso;
        float promedio, prom_participante ,  mayor_valor , menor_valor,  mayor_grupo, menor_grupo, porc_validos ,  porc_rechazados;
        String clasificacion = "",  situacion = "", clasificacion_final = "",  estado_grupo = "";
        
        Scanner sc = new Scanner(System.in);
        
        // Inicializo todo en 0 para que no me de error si entran directo a la opcion 2
        ya_ingreso=0;
        s_general_puntos = 0;
        total_procesado =  0 ;
        validos = 0;
        rechazados= 0 ;
        puntajes_altos = 0;
        mayor_valor = 0.0f ;
        menor_valor =  0.0f;
        mayor_grupo=0.0f;
        menor_grupo = 0.0f;
        mejor_participante = 0;
        peor_participante =  0 ;
        promedio = 0.0f ;
        porc_validos = 0.0f;
        porc_rechazados= 0.0f;
        clasificacion_final = "" ;
        
        
        // Bucle para el menu principal
        do {
            System.out.println("==========================================");
            System.out.println("      MENU DE CONTROL DE PARTICIPANTES");
            System.out.println("==========================================");
            System.out.println("1. Ingresar datos de los participantes");
            System.out.println("2. Ver los ultimos resultados");
            System.out.println("3. Salir");
            System.out.println("Elija una opcion:");
            op = sc.nextInt();
            
            switch (op) {
                case 1:
                    // Reinicio variables cada vez que se ingresan datos nuevos
                    s_general_puntos = 0;
                    total_procesado=0;
                    validos =  0;
                    rechazados = 0;
                    puntajes_altos =  0;
                    mayor_valor = 0.0f;
                    menor_valor= 0.0f;
                    mayor_grupo = 0.0f;
                    menor_grupo =  0.0f;
                    mejor_participante = 0;
                    peor_participante=0;
                    
                    // Pedir cuantos participantes son
                    System.out.println("¿Cuantos participantes va a ingresar?");
                    participantes = sc.nextInt();
                    
                    // Validar que sea minimo 1
                    while (participantes < 1) {
                        System.out.println("ERROR: -- por lo menos ingrese un participante");
                        participantes = sc.nextInt();
                    }
                    
                    // Ciclo Para para cada participante
                    for (i = 1;  i <= participantes; i++) {
                        suma_puntos =  0;
                        System.out.println("==== DATOS DEL PARTICIPANTE " +  i + " =====");
                        
                        // Ciclo Para de los 5 registros
                        for (j = 1; j <= 5;  j++) {
                            System.out.println("Del 0 al 500, ¿que puntuacion obtuvo en el registro " +  j +  "?");
                            puntos = sc.nextInt();
                            total_procesado = total_procesado + 1;
                            
                            // Validar que este entre 0 y 500
                            while (puntos < 0  ||  puntos > 500) {
                                rechazados = rechazados + 1;
                                System.out.println("ERROR: ingrese la cantidad en el rango solicitado (0 al 500)");
                                puntos = sc.nextInt();
                                total_procesado = total_procesado + 1;
                            }
                            
                            // Sumar y contar los validos
                            validos =  validos + 1;
                            suma_puntos = suma_puntos + puntos;
                            s_general_puntos= s_general_puntos + puntos;
                            
                            // Condicion simple para los puntajes especiales
                            if (puntos >= 420) {
                                puntajes_altos = puntajes_altos + 1;
                                System.out.println("ALERTA -- Puntaje destacado registrado");
                            }
                            
                            // Condicion doble para sacar el mayor y menor puntaje
                            if (validos == 1) {
                                mayor_valor = puntos;
                                menor_valor= puntos;
                            } else {
                                if (puntos > mayor_valor) {
                                    mayor_valor =  puntos;
                                }
                                if (puntos < menor_valor) {
                                    menor_valor = puntos;
                                }
                            }
                            
                            // Division entera entre 125 para el Segun
                            selec_puntos = (int) (puntos / 125);
                            
                            switch (selec_puntos) {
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
                                    situacion = "prueba inicial";
                                } else {
                                    situacion =  "rendimiento bajo";
                                }
                            } else {
                                if (puntos >= 380) {
                                    situacion = "marca destacada del participante";
                                } else {
                                    situacion = "rendimiento normal";
                                }
                            }
                            
                            System.out.println("==  Puntuacion: " +  clasificacion + " por lo tanto " +  situacion + " ==");
                        }
                        
                        
                        // Sacar promedio de este participante
                        prom_participante =  (float) suma_puntos / 5;
                        
                        if (prom_participante >= 350) {
                            estado_grupo = "Alto";
                        } else {
                            if (prom_participante >= 180) {
                                estado_grupo =  "Normal";
                            } else {
                                estado_grupo = "Bajo";
                            }
                        }
                        
                        // Comparar grupos para ver quien obtuvo mas y menos puntos
                        if (i == 1) {
                            mayor_grupo = suma_puntos;
                            menor_grupo= suma_puntos;
                            mejor_participante = i;
                            peor_participante =  i;
                        } else {
                            if (suma_puntos > mayor_grupo) {
                                mayor_grupo = suma_puntos;
                                mejor_participante = i;
                            }
                            if (suma_puntos < menor_grupo) {
                                menor_grupo =  suma_puntos;
                                peor_participante = i;
                            }
                        }
                        
                        // Informe al  terminar el grupo
                        System.out.println(" ==========================================");
                        System.out.println("RESUMEN DEL PARTICIPANTE " +  i);
                        System.out.println("Total puntos: " + suma_puntos +  " pts");
                        System.out.println("Promedio del participante: " +  prom_participante + " pts");
                        System.out.println("Nivel del grupo: " + estado_grupo);
                        System.out.println(" ==========================================");
                    }
                    
                    // Evitar division para cero antes de sacar promedios y porcentajes
                    if (validos > 0) {
                        promedio =  (float) s_general_puntos / validos;
                    } else {
                        promedio=0.0f;
                    }
                    
                    if (total_procesado > 0) {
                        porc_validos =  (float) (validos * 100) / total_procesado;
                        porc_rechazados = (float) (rechazados * 100) / total_procesado;
                    } else {
                        porc_validos = 0.0f ;
                        porc_rechazados= 0.0f ;
                    }
                    
                    // Clasificacion final
                    if (promedio >= 350) {
                        clasificacion_final = "Desempeno deportivo alto";
                    } else {
                        if (promedio >= 180) {
                            clasificacion_final =  "Desempeno deportivo normal";
                        } else {
                            clasificacion_final = "Desempeno deportivo bajo";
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
                        System.out.println("Puntajes destacados: " + puntajes_altos);
                        System.out.println("Total puntos: " +  s_general_puntos + " pts");
                        System.out.println("Promedio general: " + promedio +  " pts");
                        System.out.println("Mayor puntuacion: " +  mayor_valor + " pts");
                        System.out.println("Menor puntuacion: " + menor_valor +  " pts");
                        System.out.println("Participante con mayor puntaje: " +  mejor_participante + " con " +  mayor_grupo + " pts");
                        System.out.println("Participante con menor puntaje: " + peor_participante +  " con " + menor_grupo +  " pts");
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