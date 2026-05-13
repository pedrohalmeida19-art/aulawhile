package while1;


	import java.util.Random;
	import java.util.Scanner;

	public class adivinhação1 {
		
		public static void main(String[] args) {
			Scanner ler = new Scanner(System.in);
			Random ale = new Random();
					
			int numAle, numDig; 
			int tentativas = 0;
			
			
			System.out.println("Informe um numero de 1 a 100...");
			numDig = ler.nextInt();
			
			numAle = ale.nextInt(99) + 1;
			
			while (numDig != numAle) {
				tentativas++;
				System.out.println("voce errou !!! tente novamente!!!");
				System.out.println(tentativas + " Tentativas");
				numDig = ler.nextInt();
			}
				
		
			
			ler.close();
		}

	}

	 

