//28 programa

package casting;
public class Casting{
  public static void main(String args[]){
  
    double R1 = 0, R2 = 0, R3 = 0;
    
    R1 = 10.0/3.0;
    R2 = 7.0/2.0;
    R3 = 9.0/2.0;
      
    int x = (int) R1;
    int y = (int) R2;
    int z = (int) R3;
    
    System.out.println("Sin casting");
    System.out.println("1. 10 / 3 = "+R1);
    System.out.println("2. 7 / 2 = "+R2);
    System.out.println("3. 9 / 2 = "+R3);
    
    System.out.println("");
    
    System.out.println("Con casting");
    System.out.println("1. casting(10 / 3) = "+x);
    System.out.println("2. casting(7 / 2) = "+y);
    System.out.println("3. casting(9 / 2) = "+z);
  }
}