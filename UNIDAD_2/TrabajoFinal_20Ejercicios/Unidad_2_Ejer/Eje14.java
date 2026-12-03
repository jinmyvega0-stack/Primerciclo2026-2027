import java.util.Scanner;

public class Eje14 {
    public static void main(String[] args) {
        // Definir variables
        int pacientes,  i, j,  selec_prioridad, total_procesado,  validos, rechazados, prioridad,  suma_prioridad, s_general_prioridad;
        int op,  mayor_paciente, menor_paciente,  casos_criticos, ya_ingreso;
        float promedio, prom_paciente,  mayor_valor, menor_valor,  mayor_grupo, menor_grupo, porc_validos,  porc_rechazados;
        String clasificacion = "",  situacion = "", clasificacion_final = "",  estado_grupo = "";
        
        Scanner sc = new Scanner(System.in);
        
        // Inicializo todo en 0 para que no me de error si entran directo a la opcion 2
        ya_ingreso=0 ;
        s_general_prioridad = 0 ;
        total_procesado =  0 ;
        validos = 0;
        rechazados= 0;
        casos_criticos = 0 ;
        mayor_valor = 0.0f ;
        menor_valor =  0.0f ;
        mayor_grupo=0.0f;
        menor_grupo = 0.0f;
        mayor_paciente = 0;
        menor_paciente =  0;
        promedio = 0.0f;
        porc_validos = 0.0f;
        porc_rechazados= 0.0f;
        clasificacion_final = "";
        
        
        // Bucle para el menu principal
        do {
            System.out.println("==========================================");
            System.out.println("      MENU DE CONTROL DE PACIENTES");
            System.out.println("==========================================");
            System.out.println("1. Ingresar datos de los pacientes");
            System.out.println("2. Ver los ultimos resultados");
            System.out.println("3. Salir");
            System.out.println("Elija una opcion:");
            op = sc.nextInt();
            
            switch (op) {
                case 1:
                    // Reinicio variables cada vez que se ingresan datos nuevos
                    s_general_prioridad = 0;
                    total_procesado=0 ;
                    validos =  0 ;
                    rechazados = 0 ;
                    casos_criticos =  0 ;
                    mayor_valor = 0.0f;
                    menor_valor= 0.0f;
                    mayor_grupo = 0.0f;
                    menor_grupo =  0.0f ;
                    mayor_paciente = 0;
                    menor_paciente=0;
                    
                    // Pedir cuantos pacientes son
                    System.out.println("¿Cuantos pacientes va a ingresar?");
                    pacientes = sc.nextInt();
                    
                    // Validar que sea minimo 1
                    while (pacientes < 1) {
                        System.out.println("ERROR: -- por lo menos ingrese un paciente");
                        pacientes = sc.nextInt();
                    }
                    
                    // Ciclo Para para cada paciente
                    for (i = 1;  i <= pacientes; i++) {
                        suma_prioridad =  0;
                        System.out.println("==== DATOS DEL PACIENTE " +  i + " =====");
                        
                        // Ciclo Para de los 5 registros
                        for (j = 1 ; j <= 5 ;  j++) {
                            System.out.println("Del 1 al 100, ¿que nivel de prioridad tuvo en el registro " +  j +  "?");
                            prioridad = sc.nextInt();
                            total_procesado = total_procesado + 1;
                            
                            // Validar que este entre 1 y 100
                            while (prioridad < 1  ||  prioridad > 100) {
                                rechazados = rechazados + 1;
                                System.out.println("ERROR: ingrese la cantidad en el rango solicitado (1 al 100)");
                                prioridad = sc.nextInt();
                                total_procesado = total_procesado + 1;
                            }
                            
                            // Sumar y contar los validos
                            validos =  validos + 1;
                            suma_prioridad = suma_prioridad + prioridad;
                            s_general_prioridad= s_general_prioridad + prioridad;
                            
                            // Condicion simple para los casos especiales
                            if (prioridad >= 85) {
                                casos_criticos = casos_criticos + 1;
                                System.out.println("ALERTA -- Caso critico registrado");
                            }
                            
                            // Condicion doble para sacar la mayor y menor prioridad
                            if (validos == 1) {
                                mayor_valor = prioridad;
                                menor_valor=  prioridad;
                            } else {
                                if (prioridad > mayor_valor) {
                                    mayor_valor =  prioridad;
                                }
                                if (prioridad < menor_valor) {
                                    menor_valor = prioridad;
                                }
                            }
                            
                            // Division entera entre 25 para el Segun
                            selec_prioridad = (int) (prioridad / 25);
                            
                            switch (selec_prioridad) {
                                case 0:
                                    clasificacion =  "Baja";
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
                                    situacion = "consulta general";
                                } else {
                                    situacion =  "atencion leve";
                                }
                            } else {
                                if (prioridad >= 75) {
                                    situacion = "atencion urgente del paciente";
                                } else {
                                    situacion = "atencion normal";
                                }
                            }
                            
                            System.out.println("== Prioridad: " +  clasificacion + " por lo tanto " +  situacion + " ==");
                        }
                        
                        
                        // Sacar promedio de este paciente
                        prom_paciente =  (float) suma_prioridad / 5;
                        
                        if (prom_paciente >= 70) {
                            estado_grupo = "Alto";
                        } else {
                            if (prom_paciente >= 40) {
                                estado_grupo =  "Normal";
                            } else {
                                estado_grupo = "Bajo";
                            }
                        }
                        
                        // Comparar grupos para ver quien tuvo mas y menos puntos
                        if (i == 1) {
                            mayor_grupo = suma_prioridad;
                            menor_grupo= suma_prioridad;
                            mayor_paciente = i;
                            menor_paciente =  i;
                        } else {
                            if (suma_prioridad > mayor_grupo) {
                                mayor_grupo = suma_prioridad;
                                mayor_paciente = i;
                            }
                            if (suma_prioridad < menor_grupo) {
                                menor_grupo =  suma_prioridad;
                                menor_paciente = i;
                            }
                        }
                        
                        // Informe al terminar el grupo
                        System.out.println("==========================================");
                        System.out.println("RESUMEN DEL PACIENTE " +  i);
                        System.out.println("Total puntos: " + suma_prioridad +  " pts");
                        System.out.println("Promedio del paciente: " +  prom_paciente + " pts");
                        System.out.println("Nivel del grupo: " + estado_grupo);
                        System.out.println("==========================================");
                    }
                    
                    // Evitar division para cero antes de sacar promedios y porcentajes
                    if (validos > 0) {
                        promedio = (float) s_general_prioridad / validos;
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
                    if (promedio >= 70) {
                        clasificacion_final = "Demanda medica alta";
                    } else {
                        if (promedio >= 40) {
                            clasificacion_final =  "Demanda medica normal";
                        } else {
                            clasificacion_final = "Demanda medica baja";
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
                        System.out.println("Casos criticos: " + casos_criticos);
                        System.out.println("Total puntos: " +  s_general_prioridad + " pts");
                        System.out.println("Promedio general: " + promedio +  " pts");
                        System.out.println("Mayor prioridad: " +  mayor_valor + " pts");
                        System.out.println("Menor prioridad: " + menor_valor +  " pts");
                        System.out.println("Paciente con mayor puntaje: " +  mayor_paciente + " con " +  mayor_grupo + " pts");
                        System.out.println("Paciente con menor puntaje: " + menor_paciente +  " con " + menor_grupo +  " pts");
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