//Practica 5

package geekipedia_5;

public class GEEKIPEDIA_5{
  public static void main(String args[]){
  
    int c = 0, s = 99, r = 9;
    
    while(c != 6){
    
     c++;
     if(c != 6){
      
       System.out.print(s+", ");
       s-=r;
       r-=2;
       
     }else{System.out.print(s);
           System.out.println("");} 
    }
  }
}