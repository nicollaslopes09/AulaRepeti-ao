package ExRepetiçao;

import java.util.Scanner;

public class ContadorMagicoCrescente {

	public static void main(String[] args) {
		int numero;
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Escolha um numero: ");
		numero = ler.nextInt();
		ler.close();
		for (int i = numero; i <= 10; i++) {
			System.out.println(i);
		}
	
	}
}
