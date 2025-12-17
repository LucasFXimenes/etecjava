package vetor;
import javax.swing.*;
public class exercicio5vetor{
	public static void main (String Args []){
		   int numero[]= new int [7];//vetor
		   String x[]=new String[7];
		   int n;
		   x[0]="Domingo";
		   x[1]="Segunda";
		   x[2]="Terça";
		   x[3]="Quarta";
		   x[4]="Quinta";
		   x[5]="Sexta";
		   x[6]="Sabádo";
		 
		   
		   n=Integer.parseInt(JOptionPane.showInputDialog("Digite um número para exibir o dia correspondente"));
		   if (n==1){   
		   JOptionPane.showMessageDialog(null,"Você escolheu domingo");
		   }
		   else if (n==2){	
	       JOptionPane.showMessageDialog(null,"Você escolheu segunda");
		   }
		   else if (n==3){
		   JOptionPane.showMessageDialog(null,"Você escolheu terça");
		   }
		   else if (n==4){
		   JOptionPane.showMessageDialog(null,"Você escolheu quarta");
		   }
		   else if(n==5){
		   JOptionPane.showMessageDialog(null,"Você escolheu quinta");
		   }
		   else if (n==6){
		   JOptionPane.showMessageDialog(null,"Você escolheu sexta");	
		   }
		   else if (n==7){
		   JOptionPane.showMessageDialog(null,"Você escolheu sabádo"); 
		   }
		   else{
		   JOptionPane.showMessageDialog(null,"A semana só tem 7 dias!!!");
		   }
		   


} 
}
   