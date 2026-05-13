package precondicionais;

import java.util.Scanner;

public class desafio2 {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		int quantidade = 0;
		double soma = 0;
		int continuar= 1;
		 
		while(continuar ==1)  {
			int acertos = 0;
			int i = 1;
		quantidade++;
		
		System.out.println("aluno" + quantidade);
		
		while (i <= 10)  {
			System.out.println("Resposta questao" + i + ": ");
			String resp = ler.next();
			 if (i== 1 && resp.equals("A")) acertos++;
			 if (i== 2 && resp.equals("B"))acertos++;
			 if (i== 3 && resp.equals("C"))acertos++;
			 if (i== 4 && resp.equals("D"))acertos++;
			 if (i== 5 && resp.equals("E"))acertos++;
			 if (i== 5 && resp.equals("D"))acertos++;
			 if (i== 5 && resp.equals("C"))acertos++;
			 if (i== 5 && resp.equals("B"))acertos++;
			 if (i== 5 && resp.equals("A"))acertos++;
			 i++;
		}
		soma += acertos;
		System.out.println("acertos : " + acertos);
		System.out.println("outro aluno? 1-sim / 0-nao: ");
		continuar = ler.nextInt();
		}
		double media = soma / quantidade;
		System.out.println("total alunos:" + quantidade);
		System.out.println("media turma:" + media);
			
		}
}