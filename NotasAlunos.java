package while1;

import java.util.Scanner;

public class NotasAlunos {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        int TotalAluno = 0;
        int SomaNotas = 0;
        
        String continuar = "S";
        
        while (continuar.equalsIgnoreCase("S")) {
        	
        	int acertos = 0;
        	for (int questao = 1; questao <= 10; questao++) {

                System.out.print("Resposta da questão " + questao + ": ");
                String resposta = ler.next();

                switch (questao) {

                    case 1:
                        if (resposta.equalsIgnoreCase("A")) {
                            acertos++;
                        }
                        break;

                    case 2:
                        if (resposta.equalsIgnoreCase("B")) {
                            acertos++;
                        }
                        break;

                    case 3:
                        if (resposta.equalsIgnoreCase("C")) {
                            acertos++;
                        }
                        break;

                    case 4:
                        if (resposta.equalsIgnoreCase("D")) {
                            acertos++;
                        }
                        break;

                    case 5:
                        if (resposta.equalsIgnoreCase("E")) {
                            acertos++;
                        }
                        break;

                    case 6:
                        if (resposta.equalsIgnoreCase("E")) {
                            acertos++;
                        }
                        break;

                    case 7:
                        if (resposta.equalsIgnoreCase("D")) {
                            acertos++;
                        }
                        break;

                    case 8:
                        if (resposta.equalsIgnoreCase("C")) {
                            acertos++;
                        }
                        break;

                    case 9:
                        if (resposta.equalsIgnoreCase("B")) {
                            acertos++;
                        }
                        break;

                    case 10:
                        if (resposta.equalsIgnoreCase("A")) {
                            acertos++;
                        }
                        break;
                }
            }

            System.out.println("Total de acertos: " + acertos);
            System.out.println("Nota do aluno: " + acertos);

            TotalAluno += acertos;
            SomaNotas++;

            System.out.print("Outro aluno vai utilizar o sistema? (S/N): ");
            continuar = ler.next();
        }

        double media = (double) SomaNotas /TotalAluno;

        System.out.println("Total de alunos: " + TotalAluno);
        System.out.println("Média da turma: " + media);

        ler.close();
    }
        
        	
        
        

      
    }
