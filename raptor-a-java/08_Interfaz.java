//8 programa rap

package interfaz;

import javax.swing.*;
import java.util.Scanner;
import java.awt.*;

public class Interfaz extends JFrame{
    
  public Interfaz(){
    
   setTitle("Interfaz Grafica");

  }
    
  public static void main(String[] args) {
  
    Scanner Input = new Scanner(System.in);
    int Repeticiones, Ciclos = 0;
  
    System.out.println("Cuantas veces vas a repetir la animacion?");
    Repeticiones = Input.nextInt();
    
    Interfaz ventana = new Interfaz();
    ventana.setBounds(0,0,600,400);
    ventana.setLocationRelativeTo(null);
    
    while(Ciclos != Repeticiones){
        
      ventana.getContentPane().setBackground(Color.blue);
      ventana.setVisible(true);
      
      ventana.getContentPane().setBackground(Color.red);
      ventana.setVisible(true);
      
      ventana.getContentPane().setBackground(Color.magenta);
      ventana.setVisible(true);
      
      Ciclos++;
    }
    
    System.out.println("");
    System.out.println("Animacion terminara.");
  }
}