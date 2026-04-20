import java.util.Scanner;
public class Main{
   public static void main (String [] args){
    Scanner entrada = new Scanner(System.in);

    int num1;
    int num2;
    int opcion;
   
    
    do {
    

    System.out.println("Que deseas hacer?");
    System.out.println("1 ----- Sumar");
    System.out.println("2 ----- Restar");
    System.out.println("3 ----- Multiplicar");
    System.out.println("4 ----- Dividir");
    System.out.println("5 ----- Salir");
    opcion=entrada.nextInt();

        if(opcion == 5){
            break;
        }

        System.out.println("ingresa tu primer numero");
        num1=entrada.nextInt();
        System.out.println("ingresa tu segundo numero");
        num2=entrada.nextInt();  
      

   switch(opcion){
    

    case 1:
        System.out.println("El resultado de la suma es " + (num1+num2));
        break;

    case 2:
        System.out.println("El resultado de la resta es " + (num1-num2));
        break;

    case 3:
        System.out.println("El resultado de la multiplicacion es " + (num1*num2));        
        break;

    case 4:        if (num2==0){
            System.out.println("No se puede dividir entre 0");     
            break; 
        }else{
            System.out.println("El resultado de la division es " + ((double)num1/num2));
            break;
            

    }

    default:
        System.out.println("Opcion no valida");
   }

   
  }while (opcion != 5);
   entrada.close();

 }
}