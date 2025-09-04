package exemplos;

public class Conta {
	//ATRIBUTOS
	int numero;
	String titular;
	double saldo;
	
	//COMPORTAMENTOS DA CLASSE - METODOS
	
	//METODO SEM RETORNO
	public void deposito(double valor) {
		saldo = saldo + valor;
		
	}
	
	//METODO COM RETORNO

	public boolean saque (double valor) {
		if (saldo >= valor) {
			saldo = saldo - valor;
			//System.out.println("Saque efetuado");
			return true;
		} else {
			//System.out.println("Saque não efetuado!");
			return false;
		}
	}
}
