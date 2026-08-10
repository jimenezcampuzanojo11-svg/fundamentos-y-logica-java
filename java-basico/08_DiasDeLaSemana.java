//8 programa 

package diasdelasemana;
import java.util.Scanner;

public class DiasDeLaSemana{
  public static void main (String args []){
  
    Scanner Dia = new Scanner(System.in);
    int numero = 0;
      
    System.out.println("¿Que dia de la semana deseas selecciona?");
    numero = Dia.nextInt();
      
    switch(numero){
          
     case 1: System.out.println("Lunes");
             break;
               
     case 2: System.out.println("Martes");
             break;
             
     case 3: System.out.println("Miercoles");
             break;
             
     case 4: System.out.println("Jueves");
             break;
             
     case 5: System.out.println("Viernes");
             break;
             
     case 6: System.out.println("Sabado");
             break;
             
     case 7: System.out.println("Domingo");
             break;
     
     default: System.out.println("Ese dia no existe :(");
              break;
    }
  }
}