
package desafio;

import java.util.Scanner;


public class Desafio {

    public static void main(String[] args) {
        char[][] M;
        M = new char [3][3];
        String jogador1;
        String jogador2;
        int pA =1;
        int jogadas =0;
        Scanner in = new Scanner(System.in);
        boolean go = true;
        
        
        for(int i = 0; i < 3;i++){
            System.out.println(" \n");
         for(int j = 0; j < 3;j++){
             M[i][j] = '-';
             System.out.print(" | " +M[i][j]+ " | ");
       }
        }
       while(go == true){
           System.out.println("\nVez do Jogador " +pA);
           System.out.println("Informe a linha que deseja preencher: ");
           int l = in.nextInt();
           l = l - 1;
           System.out.println("Informe a coluna que deseja preencher: ");
           int c = in.nextInt();
           c = c - 1;
           
           if(l < 3 && l >= 0 && c < 3 && c>= 0 && M[l][c] == '-'){
               jogadas++;
               
               if(pA == 1){
                 M[l][c] = 'X';
                 pA = 2;
               }else{
               M[l][c] = 'O';
               pA = 1;
           }
          
           }else{
               System.out.println("Posição inválida!");
           }

            for(int i = 0; i < 3;i++){
            System.out.println(" \n");
            for(int j = 0; j < 3;j++){
             System.out.print(" | " +M[i][j]+ " | ");
       }
        }
            for(int i = 0; i < 3;i++){
                 if(M[i][0] == M[i][1] && M[i][0] == M[i][2] && M[i][0] != '-') {
                     go = false;
                if(pA == 2){
                    System.out.println("\nJogador 1 vence!");
                }else{
                     System.out.println("\nJogador 2 vence!");
                }
            }
            }
             for(int i = 0; i < 3;i++){
                 if(M[0][i] == M[1][i] && M[0][i] == M[2][i] && M[0][i] != '-') {
                     go = false;
                if(pA == 2){
                    System.out.println("\nJogador 1 vence!");
                }else{
                     System.out.println("\nJogador 2 vence!");
                }
            }      
            }
                 if((M[0][0] == M[1][1] && M[0][0] == M[2][2] && M[0][0] != '-')
                  ||(M[0][2] == M[1][1] && M[0][2] == M[2][0] && M[0][2] != '-')) {
                     go = false;
                if(pA == 2){
                    System.out.println("\nJogador 1 vence!");
                }else{
                     System.out.println("\nJogador 2 vence!");
                }
            }  
                 if(jogadas == 9 && go == true){
                     System.out.println("Empate!");
                 }
            }
       }
    }
