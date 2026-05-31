package cursojava.executavel;

public class PrimeiraClasseJava {
	
	/*Variavel Global, e acessivel a todos*/
	int maiorIdadeGlobal = 30;
	
	/* Main e um metodo auto executavel em java*/
	public static void main(String[] args) {
		
		
		/*Variavel local, porque pertence somente a esse metodo*/
		int maiorIdade = 18;
		
		
	}
	public static void metodo2() {
		System.out.println("valor da variavel global e = " + maiorIdadeGlobal);
	
	}
}
