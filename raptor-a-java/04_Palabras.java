//Cuatro programa de rap

package palabras;
import java.util.Scanner;

public class Palabras{
  public static void main (String args[]){
  
   Scanner palabra1 = new Scanner (System.in); 
   Scanner palabra2 = new Scanner (System.in);
   Scanner palabra3 = new Scanner (System.in);
   Scanner palabra4 = new Scanner (System.in);
   Scanner palabra5 = new Scanner (System.in);
   
   String a = "";
   String b = "";
   String c = "";
   String d = "";
   String f = "";
   
   System.out.println("Dame la primera palabra");
   a = palabra1.nextLine();
   System.out.println("Dame la segunda palabra");
   b = palabra2.nextLine();
   System.out.println("Dame la tercera palabra");
   c = palabra3.nextLine();
   System.out.println("Dame la cuatra palabra");
   d = palabra4.nextLine();
   System.out.println("Dame la quinta palabra");
   f = palabra5.nextLine();
   
   String oracion = "";
   oracion = a+b+c+d+f;
   
   System.out.println(""+oracion);
 }
}