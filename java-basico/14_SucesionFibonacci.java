//14 programa

package sucesionfibonacci;

public class SucesionFibonacci{
  public static void main(String args[]){
  
    int a = 0, b = 1;
    
    do{
       
       System.out.print(a+",");
       System.out.print(b+",");
       
       a = a + b;
       b = b + a;
       
       if(a == 21){
         
        System.out.print(a+",");
        System.out.print(b+"");
        System.out.println("");
         
        a = a + b;
         
       }else{}
        
    }while(a <= 21);
  }
}