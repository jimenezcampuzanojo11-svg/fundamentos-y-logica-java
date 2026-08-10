// 7 programa 

package sistemacontrolvacacional;
import java.util.Scanner;

public class SistemaControlVacacional{
  public static void main(String args[]){
  
      Scanner nombre = new Scanner (System.in);
      Scanner clave = new Scanner (System.in); 
      Scanner antiguedad = new Scanner (System.in);
      
      String nom = "";
      int cla = 0;
      int ant = 0;
      
      System.out.println("Bienvenido al sistema vacacional de Coca-Cola Company");
      System.out.println("                                                     ");
      
      System.out.println("¿Cual es el nombre del trabajador?");
      nom = nombre.nextLine();
      
      System.out.println("¿Cuantos años de servicio tiene el trabajor?");
      ant = antiguedad.nextInt();
      
      System.out.println("¿Cual es la clave de su departamento?");
      cla = clave.nextInt();
  
      if (cla == 1){
          
          if(ant == 1){
            System.out.println(nom+", tiene derecho a 6 dias.");
            
          } else if (ant >= 2 && ant <= 6){
            System.out.println(nom+", tiene derecho a 14 dias.");
            
          } else if (ant >= 7){
            System.out.println(nom+", tiene derecho a 20 dias.");
            
          } else{
            System.out.println(nom+", aun no tiene derecho a vacaciones.");
          }
          
      } else if (cla == 2) {
          
          if(ant == 1){
            System.out.println(nom+", tiene derecho a 7 dias.");
            
          } else if(ant >=2 && ant <=6){
            System.out.println(nom+", tiene derecho a 15 dias.");
            
          } else if (ant >= 7){
            System.out.println(nom+", tiene derecho a 22 dias.");
            
          } else{
            System.out.println(nom+", aun no tiene derecho a vacaciones.");
          }
      
      } else if (cla == 3){
          
          if(ant == 1){
            System.out.println(nom+", tiene derecho a 10 dias.");
            
          } else if(ant >=2 && ant <=6){
            System.out.println(nom+", tiene derecho a 20 dias.");
            
          } else if (ant >= 7){
            System.out.println(nom+", tiene derecho a 30 dias.");
            
          } else{
            System.out.println(nom+", aun no tiene derecho a vacaciones.");
          }
      
      } else {
        System.out.println("Error, la clave del departamento no existe.");
      }
  }
}