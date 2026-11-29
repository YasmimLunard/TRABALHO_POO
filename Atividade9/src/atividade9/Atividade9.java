
package atividade9;

import java.util.Random;

public class Atividade9 {

    public static void main(String[] args) {
        int[][] M;
        M = new int [4][4];
        Random in = new Random();
        int maior = M[0][0];
        int linha = 0;
        int coluna = 0;
        
        for(int i = 0;i < 4;i++){
            for(int j = 0;j < 4;j++){
                int mA = in.nextInt(10);
                M[i][j] = mA;
            }
        }
        System.out.println("Matriz: ");
        for(int i = 0;i < 4;i++){
            for(int j = 0;j < 4;j++){
                System.out.print(M[i][j]+ " ");
            }
        }
        for(int i = 0;i < 4;i++){
            for(int j = 0;j < 4;j++){
               if(M[i][j] > maior){
                   maior = M[i][j];
                   linha = i;
                   coluna = j;
                   
               }
            }
        }    
        System.out.println("\nMaior numero: " +maior);
        System.out.println("Posição:\nLinha: " +(linha + 1)+
                "\nColuna: "+(coluna + 1));
        
    }
    
}
