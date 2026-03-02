package view;
import java.util.*;

import controller.InvertVetController;

public class Principal {
	public static void main(String[] args) {
		
        int[] vet10 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] vet11 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};

        InvertVetController invertVet = new InvertVetController() {};
        
        int[] invertVet11 = invertVet.invertVet(vet11, 0, vet11.length-1);
        int[] invertVet10 = invertVet.invertVet(vet10, 0, vet10.length-1);
        
        System.out.println("Vetor de 11 espaços invertido: " + Arrays.toString(invertVet11)); //essa classe do java util transforma o vetor em string para poder exi
        System.out.println("Vetor de 10 espaços invertido: " + Arrays.toString(invertVet10));
    }
}
