//15 programa

package calculadoraswitch;
import java.util.Scanner;

public class CalculadoraSwitch{
  public static void main(String args[]){
  
    Scanner Input = new Scanner (System.in);
    String Nombre = "";
    double a = 0, b = 0;
    double Suma = 0, Resta = 0, Multiplicacion = 0, Division = 0;
    double Raiz1 = 0, Raiz2 = 0, Potencia = 0;
    int x = 0;
    
    System.out.println("Tu nombre?");
    Nombre = Input.nextLine();
    
    System.out.println("Cuanto vale a?");
    a = Input.nextDouble();
    
    System.out.println("Cuanto vale b?");
    b = Input.nextDouble();
    
    System.out.println("Presiona un numero para elegir una de las 6 opciones");
    x = Input.nextInt();
    
    switch(x){
        
     case 1: Suma = (a + b); 
             System.out.println(Nombre+" el resultado de tu suma es: "+Suma);
             break;
             
     case 2: Resta = (a - b);
             System.out.println(Nombre+" el resultado de resta es: "+Resta);
             break;
             
     case 3: Multiplicacion = (a * b);       
             System.out.println(Nombre+" el resultado de tu multiplicacion es: "+Multiplicacion);
             break;
           
     case 4: Division = (a / b);
             System.out.println(Nombre+" el resultado de tu division es: "+Division);
             break;
             
     case 5: Raiz1 = Math.sqrt(a);
             Raiz2 = Math.sqrt(b);
             System.out.println(Nombre+" el resultado de tus raices son "+Raiz1+" y "+Raiz2);
             break;
             
     case 6: Potencia = Math.pow(a, b);
             System.out.println(Nombre+" el resultado de tu potyencia es: "+Potencia);
             break;
             
     default: System.out.println("Ninguna de las opciones son validas "+Nombre);
              break;      
    }
  }
}