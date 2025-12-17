package vetor;
import javax.swing.*;
public class exercicio2 {
public static void main (String Args []){
	   int numero[]= new int [11];//vetor
	   int maior=0,menor=0,colocacao1=0,colocacao2=0;//variavel
	   for (int i=1;i<11;i++){//condição
        numero[i]=Integer.parseInt(JOptionPane.showInputDialog("Digite um número"));
}
	   for (int i=1;i<11;i++){ //condição para seu programa funcionar
	    if ((numero [i] <= menor) || (menor==0)){
           colocacao1=i;
           menor=numero[i];
}
	     if  (numero[i]>maior){
	      colocacao2=i;
	      maior=numero[i];  
}
	      
}
	   	  System.out.println ("O maior número é "+maior +" na colocação "+colocacao2);
	      System.out.println ("O menor número é "+menor +" na colocação "+colocacao1);  
}
}