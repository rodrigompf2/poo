package exemplos;

public class Execicios {

	   public static void main(String[] args) {
	        int pares = 0;
	        int impares = 0;

	        for (int i = 1; i <= 30; i++) {
	            if (i % 2 == 0) {
	                pares++;
	            } else {
	                impares++;
	            }
	        }

	        System.out.println("números pares: " + pares);
	        System.out.println("números ímpares: " + impares);
	  }
}
