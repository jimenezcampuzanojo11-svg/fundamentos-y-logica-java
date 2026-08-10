//Cuatro Programa

package primerifelse;
public class PrimerIfElse {
  public static void main(String args []){
   int sueldo = 5000;
   int gastos = 7000;
   int situacion = 0;
   situacion = sueldo - gastos;
   if(situacion>=100){
    System.out.println("Todavia te quedan: "+situacion);
  } else {
    System.out.println("Estas en bacarrotar, debes: "+situacion*-1+" pesos.");
  }
 }
}
