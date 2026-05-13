package while1;

import java.util.Random;
import java.util.Scanner;

public class jogodração {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);
        Random ale = new Random();

        int numUser, numCode, caminho = 0;

        System.out.println("Bem-vindo ao jogo Caverna dos Tesouros!!");
        System.out.println("Onde voce ganhara tesouros e enfrentara dragoes!");
        System.out.println("Comandos: Esquerda -1  Direita -2  Frente -3");
        numCode = ale.nextInt(3) + 1; 
        System.out.println("Digite um numero de 1 a 3 para escolher seu caminho:");
        numUser = ler.nextInt();

        while (numUser != numCode) {
            caminho++;
            System.out.println("Errou! O dragao te pegou!");
            System.out.println("Sorte que voce escapou... ufa! Tente outro caminho.");
            
            numCode = ale.nextInt(3) + 1;
            
            System.out.println("Digite um numero de 1 a 3:");
            numUser = ler.nextInt();
        }

        System.out.println("Parabens! Voce encontrou o tesouro!");
        System.out.println("Voce enfrentou " + caminho + " dragoes antes de vencer.");
        
       
    }
}