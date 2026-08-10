//13 programa

package serienumerica;

public class SerieNumerica{
  public static void main(String args[]){
    
    int num1 = 1, num2 = 99;
    
    while(num1 <= 5){
      
      System.out.print(num1+",");
      num1 = num1 + 1;
        
      System.out.print(num2+",");
      num2 = num2 - 1;
      
      if(num1 == 5){
      
      System.out.print(num1+",");
      System.out.print(num2+"");
      num1 = num1 + 1;
      
      }else{}
    }
  }
}