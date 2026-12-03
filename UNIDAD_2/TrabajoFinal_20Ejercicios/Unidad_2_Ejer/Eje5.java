import java.util.Scanner;
public class Eje5{
    public static void main(String[]args){
        //Definir variables
        int participantes, i , j , selec_puntuacion, total_procesado, validos, rechazados , puntuacion , suma_puntuacion , s_general_puntuacion;
        float promedio, mayor_valor, menor_valor ;
        String clasificacion = "", situacion = "", clasificacion_final ="", repetir_operacion ="" ;
        Scanner sc = new Scanner(System.in);
        //Bucle para repetir la operacion
        do {
            s_general_puntuacion = 0;
            total_procesado = 0;
            validos = 0;
            rechazados = 0;
            mayor_valor = 0.0f;
            menor_valor = 0.0f;
            //Leer participantes
            System.out.println("¿Cuantos participantes va a ingresar?");
            participantes = sc.nextInt();
            while(participantes < 1 ){
                System.out.println("ERROR:-- Por lo menos 1 participante");
                participantes = sc.nextInt();
            }
            //Bucle depende de los participantes
            for (i = 1; i <= participantes ; i++){
                suma_puntuacion = 0;
                //Leer la puntuacion por registros
                System.out.println("---INGRESE LOS DATOS DEL PARTICIPANTE---: " + i);
                //Bucle por registro
                for (j = 1 ; j <= 5 ; j++){
                    System.out.println("Puntuacion en el registro numero: " + j + " -entre el 0 al 500");
                    puntuacion = sc.nextInt();
                    total_procesado ++;
                    //Bucle para que esté dentro del rango indicado
                    while (puntuacion < 0 || puntuacion > 500){
                        rechazados ++;
                        System.out.println("ERROR:-- Ingrese los valores en el rango indicado");
                        puntuacion = sc.nextInt();
                        total_procesado ++;
                    }
                    //Guardado de valores
                    validos ++;
                    suma_puntuacion += puntuacion;
                    s_general_puntuacion += puntuacion;
                    //Condición simple para saber si la puntuacion del participante fue sobresaliente
                    if (puntuacion >= 450) System.out.println(" ALERTA-: el participante tuvo un desempeño sobresaliente");
                    //Condición doble para saber cuál fue la puntuacion más grande y más pequeña
                    if (validos == 1){
                        mayor_valor = puntuacion;
                        menor_valor = puntuacion;
                    }else{
                        if(puntuacion > mayor_valor) mayor_valor = puntuacion;
                        if(puntuacion < menor_valor) menor_valor = puntuacion;
                    }
                    //Convertimos a entero una división entre la puntuacion dividido para 125
                    selec_puntuacion = (int) puntuacion / 125;
                    //Utilizamos un switch para hacer una clasificación
                    switch (selec_puntuacion) {
                        case 0:
                            clasificacion = "Minima";
                            break;
                        case 1:
                        case 2:
                            clasificacion = "Normal";
                            break;
                        case 3 , 4:
                            clasificacion = "Sobresaliente";
                            break;
                        default:clasificacion = "Dato no encontrado";
                            break;
                    }
                    //Condiciones anidadas para realizar una situación
                    if(clasificacion.equals("Minima")){
                        if(puntuacion <= 62){
                            situacion = "el participante tuvo un rendimiento muy bajo";
                        }else{
                            situacion = "el participante tuvo un rendimiento basico";
                        }
                    }else{
                        if(puntuacion >= 375){
                            situacion = "ALERTA== el participante esta listo para competir profesionalmente" ;
                        }else{
                            situacion = "el participante mantuvo un desempeño cotidiano";
                        }
                    }
                    System.out.println("==== El participante ha tenido una puntuacion de manera:- " + clasificacion + " - Por lo tanto " + situacion + " ====");
                }
                System.out.println("===============================================================================");
                System.out.println("El participante numero: " + i + " ha obtenido " + suma_puntuacion + " puntos");
                System.out.println("===============================================================================");
            }
            //Promedio dividido para los datos: la suma general de los participantes entre los datos válidos
            promedio = (float) s_general_puntuacion / validos;
            //Clasificación final para saber cuánto obtuvieron los participantes
            if (promedio >= 375){
                clasificacion_final = "La organizacion ha tenido participantes de alto rendimiento";
            }else{
                if(promedio >= 200){
                    clasificacion_final = "La organizacion ha tenido participantes con desempeño comun";
                }else{
                    clasificacion_final = "La organizacion ha tenido participantes con rendimiento basico";
                }
            }
            //Presentar por pantalla
            System.out.println("El total de procesos es: "+ total_procesado);
		    System.out.println("Datos ingresados válidos: "+ validos);
		    System.out.println("Datos ingresados rechazados: "+ rechazados);
		    System.out.println("El promedio entre los participantes es: " + promedio);
		    System.out.println("La puntuacion más grande es de: " + mayor_valor + " puntos");
		    System.out.println("La puntuacion más pequeña es de: " + menor_valor + " puntos");
		    System.out.println("Con los resultados obtenidos se evaluó que: "+ clasificacion_final);
            //Comprobar si se quiere repetir la operación
            System.out.println("¿Quiere repetir la operación? (S = Sí / N = Salir):");
            repetir_operacion = sc.next();
        } while (repetir_operacion.equalsIgnoreCase("s"));
        sc.close();
    }
}