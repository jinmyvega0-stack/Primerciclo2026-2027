import java.util.Scanner;

public class Eje19 {
    public static void main(String[] args) {
        // Definir variables
        int participantes, i ,  j, selec_nivel,total_procesado,  validos, rechazados, nivel ,suma_nivel ,  s_general_nivel;
        int op ,  mejor_participante , peor_participante,niveles_destacados,  ya_ingreso;
        float promedio,prom_participante,  mayor_valor, menor_valor ,  mayor_grupo , menor_grupo ,  porc_validos, porc_rechazados;
        String clasificacion = "",  situacion = "",clasificacion_final = "",  estado_grupo = "";
        
        Scanner sc = new Scanner(System.in);
        
        // Inicializo todo en 0 para que no me de error si entran directo a la opcion 2
        ya_ingreso=0;
        s_general_nivel = 0;
        total_procesado =  0;
        validos = 0;
        rechazados= 0;
        niveles_destacados = 0;
        mayor_valor = 0.0f;
        menor_valor =  0.0f;
        mayor_grupo=0.0f;
        menor_grupo = 0.0f;
        mejor_participante = 0;
        peor_participante =  0;
        promedio = 0.0f;
        porc_validos =  0.0f;
        porc_rechazados= 0.0f;
        clasificacion_final = "";
        
        
        // Bucle para el menu principal
        do {
            System.out.println("==========================================");
            System.out.println("      MENU DE CONTROL DE EVALUACIONES");
            System.out.println("==========================================");
            System.out.println("1. Ingresar datos de los participantes");
            System.out.println("2. Ver los ultimos resultados");
            System.out.println("3. Salir");
            System.out.println("Elija una opcion:");
            op = sc.nextInt();
            
            switch (op) {
                case 1:
                    // Reinicio variables cada vez que se ingresan datos nuevos
                    s_general_nivel = 0;
                    total_procesado=0;
                    validos =  0;
                    rechazados = 0;
                    niveles_destacados =  0;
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
                        participantes =  sc.nextInt();
                    }
                    
                    // Ciclo Para para cada participante
                    for (i = 1;  i <= participantes; i++) {
                        suma_nivel =  0;
                        System.out.println("==== DATOS DEL PARTICIPANTE " + i +  " =====");
                        
                        // Ciclo Para de los 5 registros
                        for (j = 1; j <= 5;  j++) {
                            System.out.println("Del 0 al 100, ¿que nivel alcanzo en la evaluacion " +  j + "?");
                            nivel = sc.nextInt();
                            total_procesado =  total_procesado + 1;
                            
                            // Validar que este entre 0 y 100
                            while (nivel < 0  ||  nivel > 100) {
                                rechazados = rechazados + 1;
                                System.out.println("ERROR: ingrese la cantidad en el rango solicitado (0 al 100)");
                                nivel = sc.nextInt();
                                total_procesado = total_procesado + 1;
                            }
                            
                            // Sumar y contar los validos
                            validos =  validos + 1;
                            suma_nivel = suma_nivel + nivel;
                            s_general_nivel = s_general_nivel + nivel;
                            
                            // Condicion simple para los niveles especiales
                            if (nivel >= 90) {
                                niveles_destacados = niveles_destacados + 1;
                                System.out.println("ALERTA -- Nivel destacado registrado");
                            }
                            
                            // Condicion doble para sacar el mayor y menor nivel
                            if (validos == 1) {
                                mayor_valor = nivel;
                                menor_valor= nivel;
                            } else {
                                if (nivel > mayor_valor) {
                                    mayor_valor =  nivel;
                                }
                                if (nivel < menor_valor) {
                                    menor_valor = nivel;
                                }
                            }
                            
                            // Division entera entre 25 para el Segun
                            selec_nivel = (int) (nivel / 25);
                            
                            switch (selec_nivel) {
                                case 0:
                                    clasificacion = "Inicial";
                                    break;
                                case 1:
                                case 2:
                                    clasificacion =  "Intermedio";
                                    break;
                                case 3:
                                case 4:
                                    clasificacion = "Avanzado";
                                    break;
                            }
                            
                            // Condiciones anidadas
                            if (clasificacion.equals("Inicial")) {
                                if (i <= 2) {
                                    situacion = "etapa de nivelacion";
                                } else {
                                    situacion =  "progreso bajo";
                                }
                            } else {
                                if (nivel >= 85) {
                                    situacion = "dominio sobresaliente del participante";
                                } else {
                                    situacion = "progreso normal";
                                }
                            }
                            
                            System.out.println("== Nivel: " + clasificacion +  " por lo tanto " + situacion + " ==");
                        }
                        
                        
                        // Sacar promedio de este participante
                        prom_participante =  (float) suma_nivel / 5;
                        
                        if (prom_participante >= 80) {
                            estado_grupo = "Alto";
                        } else {
                            if (prom_participante >= 50) {
                                estado_grupo =  "Normal";
                            } else {
                                estado_grupo = "Bajo";
                            }
                        }
                        
                        // Comparar grupos para ver quien obtuvo mas y menos puntos
                        if (i == 1) {
                            mayor_grupo = suma_nivel;
                            menor_grupo= suma_nivel;
                            mejor_participante = i;
                            peor_participante  =  i;
                        } else {
                            if (suma_nivel > mayor_grupo) {
                                mayor_grupo = suma_nivel;
                                mejor_participante = i;
                            }
                            if (suma_nivel < menor_grupo) {
                                menor_grupo =  suma_nivel;
                                peor_participante = i;
                            }
                        }
                        
                        // Informe al terminar el grupo
                        System.out.println("==========================================");
                        System.out.println("RESUMEN DEL PARTICIPANTE " +  i);
                        System.out.println("Total puntos: " + suma_nivel +  " pts");
                        System.out.println("Promedio del participante: " +  prom_participante + " pts");
                        System.out.println("Nivel del grupo: " + estado_grupo);
                        System.out.println("==========================================");
                    }
                    
                    // Evitar division para cero antes de  sacar promedios y porcentajes
                    if (validos > 0) {
                        promedio = (float) s_general_nivel / validos;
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
                    if (promedio >= 80) {
                        clasificacion_final = "Progreso de aprendizaje alto";
                    } else {
                        if (promedio >= 50) {
                            clasificacion_final =  "Progreso de aprendizaje normal";
                        } else {
                            clasificacion_final = "Progreso de aprendizaje bajo";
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
                        System.out.println("Niveles destacados: " + niveles_destacados);
                        System.out.println("Total puntos: " +  s_general_nivel + " pts");
                        System.out.println("Promedio general: " + promedio +  " pts");
                        System.out.println("Mayor nivel alcanzado: " + mayor_valor +  " pts");
                        System.out.println("Menor nivel alcanzado: " +  menor_valor + " pts");
                        System.out.println("Participante con mayor progreso: " + mejor_participante +  " con " + mayor_grupo +  " pts");
                        System.out.println("Participante con menor progreso: " +  peor_participante + " con " +  menor_grupo + " pts");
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