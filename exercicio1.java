package vetor;

import javax.swing.*;
public class exercicio1 {
public static void main (String Args []){
   int numero[]= new int [20];
   int n=0;
   float media;
   for (int i=0;i<20;i++)
  
   {
       numero[i]=Integer.parseInt(JOptionPane.showInputDialog("Digite um número"));
       n=n+numero[i];
        System.out.println(n);
  }
       media=n/20; 
        System.out.println ("A media é "+media);
  }
  }

