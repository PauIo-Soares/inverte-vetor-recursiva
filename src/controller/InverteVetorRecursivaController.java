package controller;

public class InverteVetorRecursivaController {

	public InverteVetorRecursivaController() {
		super();
	}

	public int[] inverterVetor(int[] vetor, int inicio, int fim) {
		if (inicio >= fim) {
			return vetor;
		} else {
			int aux = vetor[inicio];
			vetor[inicio] = vetor[fim];
			vetor[fim] = aux;
			return inverterVetor(vetor, inicio + 1, fim - 1);
		}
	}
}