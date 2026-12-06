import java.util.Scanner;

public class Ape10{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        //Definir constantes 
        final float CAFE=1.50f, SANDWICH = 2.50f , JUGO_NATURAL = 2.00f;
        //Variables 
        int op = 0;
        
        do {
            //Clientes a ingresar 
            System.out.println("==CUANTOS CLIENTES VA ATENDER==");
            int clientes = sc.nextInt();
            int suma = 0;
            int cantidad = 0;
            float producto = 0.0f;
            float dia = 0.0f;
        
            //Bucle para cada cliente
            for (int i = 1 ; i <= clientes; i++){
                System.out.println("Datos del cliente " + i);
                //Nombre del cliente 
                sc.nextLine(); //Limpieza de buffer
                System.out.println("Ingrese el nombre del cliente");
                String nombre = sc.nextLine();

                //Productos disponibles 
                System.out.println("Que producto necesita");
                System.out.println("Cafe a 1.50 $ -- Codigo 1");
                System.out.println("Sandwich a 2.50 $ -- Codigo 2");
                System.out.println("Jugo natural a 2.00 $ -- Codigo 3");
                int seleccion = sc.nextInt();
                while (seleccion < 1 || seleccion > 3){
                    System.out.println("Ingrese bien su seleccion del 1 al 3");
                    seleccion = sc.nextInt();
                }
                //Utilizamos un switch para solo escojer lo que quiere el cliente
                switch (seleccion) {
                    case 1:
                        producto = CAFE;
                        break;
                    case 2:
                        producto = SANDWICH;
                        break;
                    case 3:
                        producto = JUGO_NATURAL;
                        break;
                }
                //Cuantos productos se va comprar
                System.out.println("Cuantos productos desea comprar");
                cantidad = sc.nextInt();
                
                //Suma de productos adquiridos
                suma = suma + cantidad;

                //Calculo para ver cuanto debe de pagar
                float pagar = cantidad * producto ;

                //Suamdor para la cantidad total del dia
                dia = dia + pagar;
                
                //Cuanto debe de pagar el cliente 
                System.out.println("El cliente " + nombre + " tiene que pagar un total de: " + pagar + " $");
            }
            System.out.println("----------------------------------------------------------------------------------");
            System.out.println("La cantidad de productos que se han vendido en el dia son: " + suma + " productos");
            System.out.println("El total de caja en el dia a sido de: " + dia + " $");
            System.out.println("----------------------------------------------------------------------------------");
            //Quiere repetir la oracion 
            System.out.println("Quiere repetir la operacion");
            System.out.println("Si = 0");
            System.out.println("No = ingrese un numero entre el 1 y 9");
            op = sc.nextInt();
        } while (op == 0);
        sc.close();
    }
}