import java.util.Scanner;

public class Eje12 {
    public static void main(String[] args) {
        // Definir variables
        int lectores,  i, j,  selec_libros, total_procesado,  validos, rechazados, libros,  suma_libros, s_general_libros;
        int op,  mejor_lector, peor_lector,  prestamos_altos, ya_ingreso;
        float promedio, prom_lector,  mayor_valor, menor_valor,  mayor_grupo, menor_grupo, porc_validos,  porc_rechazados;
        String clasificacion = "",  situacion = "", clasificacion_final = "",  estado_grupo = "";
        
        Scanner sc = new Scanner(System.in);
        
        // Inicializo todo en 0 para que no me de error si entran directo a la opcion 2
        ya_ingreso=0;
        s_general_libros = 0;
        total_procesado =  0;
        validos = 0;
        rechazados= 0;
        prestamos_altos = 0;
        mayor_valor = 0.0f;
        menor_valor =  0.0f;
        mayor_grupo=0.0f;
        menor_grupo = 0.0f;
        mejor_lector = 0;
        peor_lector =  0;
        promedio = 0.0f;
        porc_validos = 0.0f;
        porc_rechazados= 0.0f;
        clasificacion_final = "";
        
        
        // Bucle para el menu principal
        do {
            System.out.println("==========================================");
            System.out.println("      MENU DE CONTROL DE PRESTAMOS");
            System.out.println("==========================================");
            System.out.println("1. Ingresar datos de los lectores");
            System.out.println("2. Ver los ultimos resultados");
            System.out.println("3. Salir");
            System.out.println("Elija una opcion:");
            op = sc.nextInt();
            
            switch (op) {
                case 1:
                    // Reinicio variables cada vez que se ingresan datos nuevos
                    s_general_libros = 0;
                    total_procesado=0;
                    validos =  0;
                    rechazados = 0;
                    prestamos_altos =  0;
                    mayor_valor = 0.0f;
                    menor_valor= 0.0f;
                    mayor_grupo = 0.0f;
                    menor_grupo =  0.0f;
                    mejor_lector = 0;
                    peor_lector=0;
                    
                    // Pedir cuantos lectores son
                    System.out.println("¿Cuantos lectores va a ingresar?");
                    lectores = sc.nextInt();
                    
                    // Validar que sea minimo 1
                    while (lectores < 1) {
                        System.out.println("ERROR: -- por lo menos ingrese un lector");
                        lectores = sc.nextInt();
                    }
                    
                    // Ciclo Para para cada lector
                    for (i = 1;  i <= lectores; i++) {
                        suma_libros =  0;
                        System.out.println("==== DATOS DEL LECTOR " +  i + " =====");
                        
                        // Ciclo Para de los 5 registros
                        for (j = 1; j <= 5;  j++) {
                            System.out.println("Del 0 al 30, ¿cuantos libros pidio prestados en el registro " +  j +  "?");
                            libros = sc.nextInt();
                            total_procesado = total_procesado + 1;
                            
                            // Validar que este entre 0 y 30
                            while (libros < 0  ||  libros > 30) {
                                rechazados = rechazados + 1;
                                System.out.println("ERROR: ingrese la cantidad en el rango solicitado (0 al 30)");
                                libros = sc.nextInt();
                                total_procesado = total_procesado + 1;
                            }
                            
                            // Sumar y contar los validos
                            validos =  validos + 1;
                            suma_libros = suma_libros + libros;
                            s_general_libros= s_general_libros + libros;
                            
                            // Condicion simple para los prestamos especiales
                            if (libros >= 25) {
                                prestamos_altos = prestamos_altos + 1;
                                System.out.println("ALERTA -- Prestamo alto registrado");
                            }
                            
                            // Condicion doble para sacar el mayor y menor prestamo
                            if (validos == 1) {
                                mayor_valor = libros;
                                menor_valor= libros;
                            } else {
                                if (libros > mayor_valor) {
                                    mayor_valor =  libros;
                                }
                                if (libros < menor_valor) {
                                    menor_valor = libros;
                                }
                            }
                            
                            // Division entera entre 10 para el Segun
                            selec_libros = (int) libros / 10 ;
                            
                            switch (selec_libros) {
                                case 0:
                                    clasificacion = "Bajo";
                                    break;
                                case 1:
                                    clasificacion =  "Medio";
                                    break;
                                case 2:
                                case 3:
                                    clasificacion = "Alto";
                                    break;
                            }
                            
                            // Condiciones anidadas
                            if (clasificacion.equals("Bajo")) {
                                if (i <= 2) {
                                    situacion = "consulta rapida";
                                } else {
                                    situacion =  "prestamo menor";
                                }
                            } else {
                                if (libros >= 22) {
                                    situacion = "prestamo elevado del lector";
                                } else {
                                    situacion = "prestamo normal";
                                }
                            }
                            
                            System.out.println("== Prestamo: " +  clasificacion + " por lo tanto " +  situacion + " ==");
                        }
                        
                        
                        // Sacar promedio de este lector
                        prom_lector =  (float) suma_libros / 5;
                        
                        if (prom_lector >= 20) {
                            estado_grupo = "Alto";
                        } else {
                            if (prom_lector >= 10) {
                                estado_grupo =  "Normal";
                            } else {
                                estado_grupo = "Bajo";
                            }
                        }
                        
                        // Comparar grupos para ver quien pidio mas y menos
                        if (i == 1) {
                            mayor_grupo = suma_libros;
                            menor_grupo= suma_libros;
                            mejor_lector = i;
                            peor_lector =  i;
                        } else {
                            if (suma_libros > mayor_grupo) {
                                mayor_grupo = suma_libros;
                                mejor_lector = i;
                            }
                            if (suma_libros < menor_grupo) {
                                menor_grupo =  suma_libros;
                                peor_lector = i;
                            }
                        }
                        
                        // Informe al terminar el grupo
                        System.out.println("==========================================");
                        System.out.println("RESUMEN DEL LECTOR " +  i);
                        System.out.println("Total prestado: " + suma_libros +  " libros");
                        System.out.println("Promedio del lector: " +  prom_lector + " libros");
                        System.out.println("Nivel del grupo: " + estado_grupo);
                        System.out.println("==========================================");
                    }
                    
                    // Evitar division para cero antes de sacar promedios y porcentajes
                    if (validos > 0) {
                        promedio = (float) s_general_libros / validos;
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
                        clasificacion_final = "Demanda alta";
                    } else {
                        if (promedio >= 10) {
                            clasificacion_final =  "Demanda normal";
                        } else {
                            clasificacion_final = "Demanda baja";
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
                        System.out.println("Prestamos altos: " + prestamos_altos);
                        System.out.println("Total libros: " +  s_general_libros + " libros");
                        System.out.println("Promedio general: " + promedio +  " libros");
                        System.out.println("Mayor prestamo: " +  mayor_valor + " libros");
                        System.out.println("Menor prestamo: " + menor_valor +  " libros");
                        System.out.println("Lector que mas pidio: " +  mejor_lector + " con " +  mayor_grupo + " libros");
                        System.out.println("Lector que menos pidio: " + peor_lector +  " con " + menor_grupo +  " libros");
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