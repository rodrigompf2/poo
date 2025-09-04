package exemplos;

public class Exemplo2Switch {

	public static void main(String[] args) {
		String cidade = "Petropolis";
	
		String resultado = switch (cidade) {
		case "Pretopolis", "Tresopolis","Areal" -> "Rio de janeiro ";
		case "Mar de Espanha", "Juiz de fora","Rio pomba" -> "Minas gerais ";
		default -> "outro estado";
		 
		};
		System.out.println(resultado);
		
	}
}


