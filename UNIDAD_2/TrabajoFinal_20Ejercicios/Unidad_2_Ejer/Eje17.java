import java.util.Scanner;

public class Eje17 {
    public static void main(String[] args) {
        // Definir variables
        int trabajadores , i ,  j , selec_horas,total_procesado,  validos, rechazados, horas,suma_horas,  s_general_horas;
        int op ,  mayor_trabajador , menor_trabajador,horas_extra,  ya_ingreso;
        float promedio ,prom_trabajador,  mayor_valor, menor_valor,  mayor_grupo ,menor_grupo ,  porc_validos, porc_rechazados;
        String clasificacion = "",  situacion = "",clasificacion_final = "",  estado_grupo = "";
        
        Scanner sc = new Scanner(System.in);
        
        // Inicializo todo en 0 para que no me de error si entran directo a la opcion 2
        ya_ingreso=0;
        s_general_horas = 0;
        total_procesado =  0;
        validos =0;
        rechazados= 0;
        horas_extra = 0;
        mayor_valor = 0.0f;
        menor_valor =  0.0f;
        mayor_grupo=  0.0f;
        menor_grupo = 0.0f;
        mayor_trabajador = 0;
        menor_trabajador =  0;
        promedio = 0.0f;
        porc_validos = 0.0f;
        porc_rechazados= 0.0f;
        clasificacion_final = "";
        
        
        // Bucle para el menu principal
        do {
            System.out.println("==========================================");
            System.out.println("      MENU DE CONTROL DE ASISTENCIA");
            System.out.println("==========================================");
            System.out.println("1. Ingresar datos de los trabajadores");
            System.out.println("2. Ver los ultimos resultados");
            System.out.println("3. Salir");
            System.out.println("Elija una opcion:");
            op = sc.nextInt();
            
            switch (op) {
                case 1:
                    // Reinicio variables cada vez que se ingresan datos nuevos
                    s_general_horas = 0;
                    total_procesado=0;
                    validos =  0;
                    rechazados = 0;
                    horas_extra =  0;
                    mayor_valor = 0.0f;
                    menor_valor= 0.0f;
                    mayor_grupo = 0.0f;
                    menor_grupo =  0.0f;
                    mayor_trabajador = 0;
                    menor_trabajador=0;
                    
                    // Pedir cuantos trabajadores son
                    System.out.println("¿Cuantos trabajadores va a ingresar?");
                    trabajadores = sc.nextInt();
                    
                    // Validar que sea minimo 1
                    while (trabajadores < 1) {
                        System.out.println("ERROR: -- por lo menos ingrese un trabajador");
                        trabajadores = sc.nextInt();
                    }
                    
                    // Ciclo Para para cada trabajador
                    for (i = 1;  i <= trabajadores; i++) {
                        suma_horas =  0;
                        System.out.println("==== DATOS DEL TRABAJADOR " + i +  " =====");
                        
                        // Ciclo Para de los 5 registros
                        for (j = 1; j <= 5;  j++) {
                            System.out.println("Del 0 al 240, ¿cuantas horas trabajo en el registro " +  j + "?");
                            horas = sc.nextInt();
                            total_procesado = total_procesado + 1;
                            
                            // Validar que este entre 0 y 240
                            while (horas < 0  ||  horas > 240) {
                                rechazados = rechazados + 1;
                                System.out.println("ERROR: ingrese la cantidad en el rango solicitado (0 al 240)");
                                horas = sc.nextInt();
                                total_procesado = total_procesado + 1;
                            }
                            
                            // Sumar y contar los validos
                            validos =  validos + 1;
                            suma_horas = suma_horas + horas;
                            s_general_horas= s_general_horas + horas;
                            
                            // Condicion simple para las horas especiales
                            if (horas >= 200) {
                                horas_extra = horas_extra + 1;
                                System.out.println("ALERTA -- Jornada extendida registrada");
                            }
                            
                            // Condicion doble para sacar la mayor y menor cantidad de horas
                            if (validos == 1) {
                                mayor_valor = horas;
                                menor_valor= horas;
                            } else {
                                if (horas > mayor_valor) {
                                    mayor_valor =  horas;
                                }
                                if (horas < menor_valor) {
                                    menor_valor = horas;
                                }
                            }
                            
                            // Division entera entre 60 para el Segun
                            selec_horas = (int) (horas / 60);
                            
                            switch (selec_horas) {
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
                                    situacion = "turno parcial";
                                } else {
                                    situacion =  "asistencia minima";
                                }
                            } else {
                                if (horas >= 180) {
                                    situacion = "sobretiempo del trabajador";
                                } else {
                                    situacion = "jornada normal";
                                }
                            }
                            
                            System.out.println("== Asistencia: " + clasificacion +  " por lo tanto " + situacion + " ==");
                        }
                        
                        
                        // Sacar promedio de este trabajador
                        prom_trabajador =  (float) suma_horas / 5;
                        
                        if (prom_trabajador >= 160) {
                            estado_grupo = "Alto";
                        } else {
                            if (prom_trabajador >= 80) {
                                estado_grupo =  "Normal";
                            } else {
                                estado_grupo = "Bajo";
                            }
                        }
                        
                        // Comparar grupos para ver quien trabajo mas y menos
                        if (i == 1) {
                            mayor_grupo = suma_horas;
                            menor_grupo= suma_horas;
                            mayor_trabajador = i;
                            menor_trabajador =  i;
                        } else {
                            if (suma_horas > mayor_grupo) {
                                mayor_grupo = suma_horas;
                                mayor_trabajador = i;
                            }
                            if (suma_horas < menor_grupo) {
                                menor_grupo =  suma_horas;
                                menor_trabajador = i;
                            }
                        }
                        
                        // Informe al terminar el grupo
                        System.out.println("==========================================");
                        System.out.println("RESUMEN DEL TRABAJADOR " +  i);
                        System.out.println("Total horas: " + suma_horas +  " hrs");
                        System.out.println("Promedio del trabajador: " +  prom_trabajador + " hrs");
                        System.out.println("Nivel del grupo: " + estado_grupo);
                        System.out.println("==========================================");
                    }
                    
                    // Evitar division para cero antes de sacar promedios y porcentajes
                    if (validos > 0) {
                        promedio = (float) s_general_horas / validos;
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
                    if (promedio >= 160) {
                        clasificacion_final = "Cumplimiento laboral alto";
                    } else {
                        if (promedio >= 80) {
                            clasificacion_final =  "Cumplimiento laboral normal";
                        } else {
                            clasificacion_final = "Cumplimiento laboral bajo";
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
                        System.out.println("Jornadas extendidas: " + horas_extra);
                        System.out.println("Total horas: " +  s_general_horas + " hrs");
                        System.out.println("Promedio general: " + promedio +  " hrs");
                        System.out.println("Mayor asistencia: " + mayor_valor +  " hrs");
                        System.out.println("Menor asistencia: " +  menor_valor + " hrs");
                        System.out.println("Trabajador con mas horas: " + mayor_trabajador +  " con " + mayor_grupo +  " hrs");
                        System.out.println("Trabajador con menos horas: " +  menor_trabajador + " con " +  menor_grupo + " hrs");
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