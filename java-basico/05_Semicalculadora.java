//Quinto programa

package semicalculadora;
public class Semicalculadora{
  public static void main (String args[]){
   
   int boton = 5;  
   int a = 9;
   int b = 3;
   
   if(boton == 1){
   int suma = 0;
   suma = a + b;
   System.out.println("El resultado de la suma es: "+suma);
   } else if(boton == 2) {
     int resta = 0;
     resta = a - b;
     System.out.println("El resultado de la resta es: "+resta);
   } else if(boton == 3){
     int multiplicacion = 0;
     multiplicacion = a*b;
     System.out.println("El resultado de la multiplicacion es: "+multiplicacion);
   } else if(boton == 4){
     int division = 0;
     division = a/b;
     System.out.println("El resultado de la division es: "+division);
   } else {
     System.out.println("Opcion no disponible.");
   }
 }
}