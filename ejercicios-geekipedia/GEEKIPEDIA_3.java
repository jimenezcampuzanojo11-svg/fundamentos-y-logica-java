//Practica 3

package geekipedia_3;

public class GEEKIPEDIA_3{
  public static void main(String args[]){
  
    int a = 1, v = 0;
    double b = 0;
    
    while(v != 7){
      
      v++;
      b = Math.pow(a, 2);
      System.out.print(b+", ");
      a+=2;
      
    }
  }
}