import java.util.Scanner;
public class Eje2{
    public static void main (String[]args){
        //Definir variables
       int  lectores, i ,j , selec_libros , total_procesado , validos , rechazados , libros , suma_libros , s_general_libros;
       float promedio , mayor_valor , menor_valor ;
       String clasificacion = "" , situacion = "" , clasificacion_final = "" , repetir_operacion = "";
       Scanner sc = new Scanner(System.in);
       //Bucle para repetir la operacion
       do {
        s_general_libros = 0;
        total_procesado = 0;
        validos = 0;
        rechazados = 0;
        mayor_valor = 0.0f;
        menor_valor = 0.0f;
        //Leer lectores
        System.out.println("¿Cuantos lectores desea ingresar?");
        lectores = sc.nextInt();
        //Bucle para que lectores este dentro del rango
        while (lectores < 1){
            System.out.println("ERROR-- Minimo 1 Lector");
            lectores = sc.nextInt();
        }
        //Bucle depende de los lectores
        for (i = 1 ; i <= lectores ; i++){
            suma_libros = 0;
            System.out.println("Datos del lector " + i);
            for (j = 1 ; j <= 5 ; j++){
                System.out.println("Libros prestados en la semana-- " + j + " --entre 0 al 30");
                libros = sc.nextInt();
                total_procesado = total_procesado + 1 ;
                //Bucle para que este dentro del rango
                while (libros < 0 || libros > 30) {
                    rechazados = rechazados + 1 ;
                    System.out.println("ERROR--- rango no valido ingrese del 0 al 30");
                    libros = sc.nextInt();
                    total_procesado = total_procesado + 1 ;
                }
                //Guardado de valores
                validos = validos + 1 ;
                suma_libros = suma_libros + libros ;
                s_general_libros = s_general_libros + libros;
                //Condicion simple--Para saber si ha prestado muchos libros
                if (libros >= 25) System.out.println("Cuidado el cliente ha pedido muchos libros");
                // condicion doble--Para saber cual fue el prestamo mas grande y mas pequeño en las 5 semanas
                if (validos == 1){
                    mayor_valor = libros;
                    menor_valor = libros;
                }else{
                    if(libros > mayor_valor){
                        mayor_valor = libros;
                    }
                    if (libros < menor_valor){
                        menor_valor = libros;
                    }
                }
                //Convertimos la division en un entero ya que un numero dividido entre 10 puede dar decimales
                selec_libros = (int) libros / 10;
                //Utilizamos un Switch
                switch (selec_libros) {
                    case 0:
                        clasificacion = "Normal";
                        break;
                    case 1:
                        clasificacion = "Apasionado";
                        break;
                    case 2 ,3 :
                        clasificacion = "Compulsiva";
                        break;

                    default:
                        clasificacion = "Valor no encontrado";
                        break;
                }
              //Condiciones anidadas---Para clasificar la situacion de los prestamos
               if ( clasificacion.equals("Normal")){
                    if (libros < 5){
                        situacion = "No fue frecuente";
                    }else{
                        situacion = "Fue una semana normal";
                    }
                }else{
                    if (libros > 20){
                        situacion = "Se necesita tener cuidado con el cliente";
                    }else{
                        situacion = "Cliente razonable";
                    }
               } 
               //Presentar clasificacion
               System.out.println("En esta semana el cliente ha pedido de manera: " + clasificacion + " por lo tanto " + situacion);
               System.out.println("_______________________________________________________________________________________________");
            }
          System.out.println("======================================================================================================="); 
          System.out.println("El lector numero-- " + i + " --ha hecho un prestamo de-- " + suma_libros + " Libros ");
          System.out.println("======================================================================================================="); 
        }
        //promedio dividido para los registros validos
		promedio = s_general_libros / validos;
        //Clasificacion final
       if (promedio >= 20){
            clasificacion_final = "La tienda ha hecho muchos prestamos";
       }else{
            if (promedio >= 10) {
                clasificacion_final = "La tienda ha tenido un  mes normal ";
            }else{
                clasificacion_final = "La tienda ha tenido un mes malo";
            }
       }
       //Presentar por pantalla
       System.out.println("El total de procesos es de: "+ total_procesado);
       System.out.println("Datos ingresados validos fueron: "+ validos);
       System.out.println("Datos ingresados rechazados fueron: "+ rechazados);
       System.out.println("El promedio entre los lectores es de: "+ promedio);
       System.out.println("El prestamo mas grande es de: " + mayor_valor + " Libros");
       System.out.println("El prestamo mas pequeño es de: "+ menor_valor+ " Libros");
       System.out.println("Con los resultados obtenidos se evaluo que: "+ clasificacion_final);
       //Repetir la operacion
       System.out.println("¿Quiere repetir la operacion? (S = Si / N = Salir):");
       repetir_operacion = sc.next();
       } while (repetir_operacion.equalsIgnoreCase("s"));
       sc.close();

    }
}