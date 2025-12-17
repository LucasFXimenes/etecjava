package vetor;
import javax.swing.*;
public class exercicio3 {
public static void main(String[] args) {
int vetor[]= new int [2];
int vetor2[]= new int [2];
int vetor3[]= new int [2];
for (int i=0;i<2;i++){//condição
vetor[i]=Integer.parseInt(JOptionPane.showInputDialog("Digite um número"));
vetor2[i]=Integer.parseInt(JOptionPane.showInputDialog("Digite um número"));
vetor3[i]=(vetor[i] + vetor2[i]);
System.out.println ("o número "+vetor[i]+" + "+"o número "+vetor2[i]+" = "+vetor3[i]);










}
}
}