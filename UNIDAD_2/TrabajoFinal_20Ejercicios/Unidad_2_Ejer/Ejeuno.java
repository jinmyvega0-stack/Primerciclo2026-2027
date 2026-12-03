import java.util.Scanner;
public class Ejeuno {
    public static void main (String[]args){
    //definir variables
    int conductores , i , j , tramo_km , total_procesado, validos , rechazados;
    float kilometros, suma_kilometros , s_general_kilometros , promedio , mayor_valor , menor_valor ;
    String clasificacion = "" , situacion = "", clasificacion_final = "" , repetir_operacion= "" ;
    Scanner sc = new Scanner(System.in);
    //Bucle para repetir la operacion
    do {
        //Asignar un espacio de memoria a estas variables
        s_general_kilometros = 0.0f ; 
        total_procesado = 0;
        validos = 0;
        rechazados = 0 ;
        mayor_valor = 0.0f;
        menor_valor = 0.0f;
        //Leer conductores
        System.out.println("¿Cuantos conductores va ingresar? ");
        conductores = sc.nextInt();
        //Sea por lomenos un conductor
        while (conductores < 1){
            System.out.println("ERROR---: Minimo un conductor");
            conductores = sc.nextInt();
        }
        //Bucle depende de los conductores
        for (i = 1 ; i <= conductores ; i++){
            suma_kilometros = 0.0f;
            System.out.println("Registre los valores del conductor = " + i);
            //Bucle para cada conductor ingresado
            for(j = 1 ; j <=5 ; j++ ){
                System.out.println("Ingrese los kilometros recorridos en el viaje-- " + j + " --Minimo 1 Km--Mximo 500 Km");
                kilometros = sc.nextFloat();
                total_procesado = total_procesado + 1;
                //Bucle para que este dentro del rango
                while(kilometros < 1 || kilometros > 500){
                    rechazados = rechazados + 1;
                    System.out.println("--ERROR--: ingrese la cantidad en el rango valido entre el 1--500");
                    kilometros = sc.nextFloat();
                    total_procesado = total_procesado + 1;
                }
                //Guardar valores
                validos = validos + 1;
                suma_kilometros = suma_kilometros + kilometros;
                s_general_kilometros = s_general_kilometros + kilometros;
                //Condicion simple = para saber si a hecho un recorrido largo
                if(kilometros >= 450){
                    System.out.println("--A realizado un recorrido largo--");
                }
                //Condicion doble: Para sabeer cual fue el mayor valor y el menor valor
                if (validos == 1){
                    mayor_valor = kilometros;
                    menor_valor = kilometros;
                }else{
                    if (kilometros > mayor_valor){
                        mayor_valor = kilometros;
                    }
                    if(kilometros < menor_valor){
                        menor_valor = kilometros;
                    }
                }
                //Convertir en entero kilometros dividido para 100 para asignar en tramo_km
                tramo_km = (int)kilometros / 100;
                //Se utiliza un switch para calsificar segun un tramo de 100 km
                switch (tramo_km) {
                    case 0:
                    clasificacion = "Corto";
                    break;
                    case 1 , 2:
                    clasificacion = "Medio";
                    break;
                    case 3 ,4 :
                    clasificacion = "Largo";
                    break;
                    case 5 :
                    clasificacion = "Maximo";
                    break;
                    default:
                        System.out.println("Opcion no valida");
                        break;
                }
                //Condiccion anidadas ---- clasificacion del viaje
                if (clasificacion.equals("Corto")){
                    if (kilometros < 50){
                        situacion = " Viaje minimo ";
                    }else{
                        situacion = " Viaje normal ";
                    }
                }else{
                    if (kilometros > 400){
                        situacion = " Requiere revision " ;
                    }else{
                        situacion = " Operacion normal ";
                    }
                }
                System.out.println("Su recorrido a sido: " + clasificacion + " - por lo tanto - " + situacion);
                System.out.println("**************************************************************************");

            }  
            System.out.println("=======================================================================");
            System.out.println("El conductor-- " + i + "--ha recorrido-- " + suma_kilometros + " km ");
            System.out.println("=======================================================================");
        }
        //Promedio sacada con las opciones validas
        promedio = s_general_kilometros / validos;
        //Clasificacion final
        if (promedio >= 350){
            clasificacion_final = "Alto desempeño";
        }else{
            if(promedio >= 200){
                clasificacion_final = "Desempeño regular ";
            }else{
                clasificacion_final = "Bajo desempeño";
            }
        }
        //Presentar por pantalla
        System.out.println("El total de datos procesados es: " + total_procesado);
        System.out.println("El total de datos ingresados que fueron validos son: " + validos);
        System.out.println("El total de datos ingresados que fueron rechazados son: " + rechazados);
        System.out.println("El promedio entre los conductores es: " + promedio);
        System.out.println("El recorrido mas largo es de: "  + mayor_valor + " Km");
        System.out.println("El recorrido mas corto es de:" + menor_valor + " km");
        System.out.println("El desempeño entre los conductores fue: " + clasificacion_final);
        //Repetir la operacion
        System.out.println("¿Quiere repetir la operacion? (S = si / N = salir)");
        repetir_operacion = sc.next();
        
    } while (repetir_operacion.equalsIgnoreCase("s"));    
     sc.close();
    }
}