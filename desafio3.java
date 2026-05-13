package precondicionais;

import java.util.Random;

import java.util.Scanner


public class desafio3 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Random ale = new Random();
		int numUser, numCode, caminho = 0;
		numCode = ler.nextInt();
		numUser = ler.nextInt();
		System.out.println("bem vindo ao jogo caverna dos tesouros !! onde voce ganhara tesouros");
		
		System.out.println("para ir para esquerda voce manda -1 para ir para direita -2 para a frente -3");
		
		numCode = ale.nextInt(2)+1;
		System.out.println("digite um numero de 1 a 3");
		numUser = ler.nextInt();
		
		while (numUser = numCode )  
			caminho ++;
		System.out.println("errou o dragao te pegou");
		System.out.println("voce escapou, ufa");
		
		numCode = ale.nextInt();
		System.out.println("digite um numero de 1 a 3");
		numUser = ler.nextInt();
		
	}

}
