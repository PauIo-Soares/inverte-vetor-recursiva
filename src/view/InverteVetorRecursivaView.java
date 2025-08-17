package view;

import controller.InverteVetorRecursivaController;

public class InverteVetorRecursivaView {

	public static void main(String[] args) {
		int[] vetor = { 37, 8, 29, 14, 53, 6, 41, 22, 10, 67, 55 };
		InverteVetorRecursivaController inverteVetorRecursiva = new InverteVetorRecursivaController();
		inverteVetorRecursiva.inverterVetor(vetor, 0, vetor.length - 1);
		for (int i = 0; i < vetor.length; i++) {
			System.out.println(vetor[i]);
		}
	}
}
