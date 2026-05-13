package precondicionais;

import java.util.Scanner;

public class ativ1 {
	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		 
		int numero;
		System.out.println("digite um numero :");
		numero = ler.nextInt();
		
		while ( numero % 2 !=0 )  {
			System.out.println("o numero digitado nao e par. Digite novamente");
			numero= ler.nextInt();
					
		}
		System.out.println("o numero"+ numero +"e par!");
		ler.close();
		
	}

}
