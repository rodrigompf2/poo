package exemplos;

public class ExemplosSwitch {

	public static void main(String[] args) {
		int avaliacao = 2;
				
		switch (avaliacao) {
		case 0:
			System.out.println("ruim");
			break;
		case 1:
			System.out.println("regular");
			break;
		case 2:
			System.out.println("bom");
			break;

		default:
			System.out.println("opção invalida");
			break;
		}
		
	}

}
