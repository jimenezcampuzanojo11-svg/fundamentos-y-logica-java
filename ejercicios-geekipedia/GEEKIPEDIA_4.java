//Practica 4

package geekipedia_4;

public class GEEKIPEDIA_4{
  public static void main (String args[]){
  
    int s = 4, a = 36, i = 52;
    double c = 0;
    
    do{
    
       c++;
       
       if( c == 1){
           
        System.out.print(s+", ");
          
       }else if(Math.floor(c/2) == (c/2)){
         
        if(c != 6){
         
         s += i;
         System.out.print(s+", ");
         
        }else{
          
         s += i;
         System.out.print(s);
         System.out.println("");}
        
       }else{ 
           
        s += a;
        System.out.print(s+", ");}
         
    }while(c != 6);
  }
}