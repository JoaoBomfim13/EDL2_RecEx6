package controller;

public class InvertVetController {

	public InvertVetController() {}
	
	public int[] invertVet(int[] vet, int start, int end) {
		if (start >= end) {
			return vet;
		}
		else {
			int aux = vet[start];
			vet[start] = vet[end];
			vet[end] = aux;
			return invertVet(vet, start+1, end-1);
		}
	}
}
