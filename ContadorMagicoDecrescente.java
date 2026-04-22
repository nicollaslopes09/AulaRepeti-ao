package ExRepetiçao;

import java.util.Scanner;

public class ContadorMagicoDecrescente {

	public static void main(String[] args) {
		int numero;
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Escolha um numero: ");
		numero = ler.nextInt();
		ler.close();
		for (int i = numero; i >= 0; i--) {
			System.out.println(i);
		}
	
	}
}
