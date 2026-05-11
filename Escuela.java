
import java.util.Scanner;

public class Escuela {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
      for(int i = 1; i <= 3;   i++){
        System.out.println("---registro del estudiante #"+ i + "   ");

        System.out.println("ingrese el nombre del estudiante");
        String nombre = sc.nextLine();
        System.out.println("ingrese la nota del estudiante");
        int nota1 = sc.nextInt();
        sc.nextLine();
        System.out.println("ingrese edad del estudiante");
        int edad = sc.nextInt();
        sc.nextLine();
         String MayoroMenor;
         while (true) { 
             
         
        if(edad>18){
            MayoroMenor = "es mayor de edad";
        }else{
            MayoroMenor = "es menor de edad";
        }
         
        if(nota1>90){
            System.out.println("exelente");
        }else if (nota1>70){
            System.out.println("aprobo");
        }else if(nota1<60){
            System.out.println("reprobado");
        }
        System.out.println("\n---resumen----");
        System.out.println("la nota es " + nota1);
          System.out.println("nombre del estudiante " + nombre);
          System.out.println("edad"+ edad +  MayoroMenor);
          System.out.println("----\n");
        

        break;
        
    }
    
}  sc.close();
}
}