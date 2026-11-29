
package atividade10;

import java.util.Scanner;


public class Atividade10 {

   
    public static void main(String[] args) {
       int[][] M;
       M = new int[3][3];
       int par = 0;
       int impar = 0;
       Scanner in = new Scanner(System.in);
       
       for(int i =0;i < 3;i++){
           System.out.println("Preencha a "+(i + 1)+"° linha!");
           for(int j =0;j < 3;j++){
               System.out.println("Digite o valor da "+(j + 1)+"° coluna: ");
               int valor = in.nextInt();
               M[i][j] = valor;
                if(M[i][j] % 2 == 0){
              par++;
           }else{
                 impar++;
                }
           }
       }
        System.out.print("Matriz criada: ");
           for(int i =0;i < 3;i++){
               System.out.println(" \n");
           for(int j =0;j < 3;j++){
               System.out.print(" | " +M[i][j]+ " | ");
           }
       }
           System.out.println("\nQuantidade de pares: " +par);
               System.out.println("Quantidade de impares: " +impar);
    }
    
}
