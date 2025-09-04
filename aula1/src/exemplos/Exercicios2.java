package exemplos;

public class Exercicios2 {

	public static void main(String[] args) {
		int contador = 0;

        for (int i = 1; i <= 22; i++) {
            if (i % 2 == 0) { 
                System.out.println(i + " -> Java");
                contador++;
            }
        }

        System.out.println("múltiplos de 2: " + contador);
    }
}
