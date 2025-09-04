package exemplos;

public class Comparar {

	public static void main(String[] args) {
		int num1 = 10, num2 = 5;
		String resultado;
/*		
		if (num1 > num2) {
			System.out.println("Num1 maior"); 
			
		} else if (num2 > num1){
			System.out.println("Num2 maior");

		}else {
			System.out.println("iguais");
		}
*/
		//ternario
		System.out.println(num1 > num2 ? "num1 maior" : num2 > num1 ? "num2 maior" : "iguais");
	}
}


