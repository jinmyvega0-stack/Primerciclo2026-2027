import java.util.Scanner;
public class Eje3{
    public static void main(String[]args){
        //Definir variables
        int medidores, i , j , selec_consumo, total_procesado, validos, rechazados ;
        float consumo , suma_consumo , s_general_consumo ,promedio, mayor_valor, menor_valor ;
        String clasificacion = "", situacion = "", clasificacion_final ="", repetir_operacion ="" ;
        Scanner sc = new Scanner(System.in);
        //Bucle para repetir la operacion
        do {
            s_general_consumo = 0.0f;
            total_procesado = 0;
            validos = 0;
            rechazados = 0;
            mayor_valor = 0.0f;
            menor_valor = 0.0f;
            //Leer medidores
            System.out.println("¿Cuantos medidores va a ingresar?");
            medidores = sc.nextInt();
            while(medidores < 1 ){
                System.out.println("ERROR:-- Por lo menos 1 medidor");
                medidores = sc.nextInt();
            }
            //Bucle depende de los medidores
            for (i = 1; i <= medidores ; i++){
                suma_consumo = 0.0f;
                //Leer el consumo por semanas
                System.out.println("---INGRESE LOS DATOS DEL MEDIDOR---: " + i);
                //Bucle por consumo semanal
                for (j = 1 ; j <= 5 ; j++){
                    System.out.println("Consumo de luz en la semana numero: " + j + " -entre el 1 al 1000");
                    consumo = sc.nextFloat();
                    total_procesado ++;
                    //Bucle para que esté dentro del rango indicado
                    while (consumo < 1 || consumo > 1000){
                        rechazados ++;
                        System.out.println("ERROR:-- Ingrese los valores en el rango indicado");
                        consumo = sc.nextFloat();
                        total_procesado ++;
                    }
                    //Guardado de valores
                    validos ++;
                    suma_consumo += consumo;
                    s_general_consumo += consumo;
                    //Condición simple para saber si el consumo del medidor fue alarmante
                    if (consumo >= 750) System.out.println(" ALERTA-: el medidor está consumiendo demasiada luz");
                    //Condición doble para saber cuál fue el gasto más grande y más pequeño
                    if (validos == 1){
                        mayor_valor = consumo;
                        menor_valor = consumo;
                    }else{
                        if(consumo > mayor_valor) mayor_valor = consumo;
                        if(consumo < menor_valor) menor_valor = consumo;
                    }
                    //Convertimos a entero una división entre el consumo dividido para 250
                    selec_consumo = (int) consumo / 250;
                    //Utilizamos un switch para hacer una clasificación
                    switch (selec_consumo) {
                        case 0:
                            clasificacion = "Minima";
                            break;
                        case 1:
                            clasificacion = "Moderada";
                            break;
                        case 2:
                            clasificacion = "Normal";
                            break;
                        case 3 , 4:
                            clasificacion = "Exagerada";
                            break;
                        default:clasificacion = "Dato no encontrado";
                            break;
                    }
                    //Condiciones anidadas para realizar una situación
                    if(clasificacion.equals("Minima")){
                        if(consumo < 100){
                            situacion = "se consumió muy poco";
                        }else{
                            situacion = "se consumió de manera racional";
                        }
                    }else{
                        if(consumo >= 750){
                            situacion = "se debe alertar al consumidor que se está excediendo" ;
                        }else{
                            situacion = "se consumió de manera normal";
                        }
                    }
                    System.out.println("El medidor ha tenido un consumo de manera:- " + clasificacion + " - Por lo tanto " + situacion);
                    System.out.println("----------------------------------------------------------------------------------------------------");
                }
                System.out.println("===============================================================================");
                System.out.println("El medidor numero: " + i + " ha consumido " + suma_consumo + " KWH");
                System.out.println("===============================================================================");
            }
            //Promedio dividido para los datos: la suma general de los medidores entre los datos válidos
            promedio = s_general_consumo / validos;
            //Clasificación final para saber cuánto consumieron los medidores
            if (promedio >= 750){
                clasificacion_final = "En el mes hubo un consumo exagerado";
            }else{
                if(promedio >= 400){
                    clasificacion_final = "En el mes hubo un consumo normal";
                }else{
                    clasificacion_final = "En el mes casi no se consumió nada";
                }
            }
            //Presentar por pantalla
            System.out.println("El total de procesos es: "+ total_procesado);
		    System.out.println("Datos ingresados válidos: "+ validos);
		    System.out.println("Datos ingresados rechazados: "+ rechazados);
		    System.out.println("El promedio entre los medidores es: " + promedio);
		    System.out.println("El consumo más grande es de: " + mayor_valor);
		    System.out.println("El consumo más pequeño es de: " + menor_valor);
		    System.out.println("Con los resultados obtenidos se evaluó que: "+ clasificacion_final);
            //Comprobar si se quiere repetir la operación
            System.out.println("¿Quiere repetir la operación? (S = Sí / N = Salir):");
            repetir_operacion = sc.next();
        } while (repetir_operacion.equalsIgnoreCase("s"));
        sc.close();
    }
}