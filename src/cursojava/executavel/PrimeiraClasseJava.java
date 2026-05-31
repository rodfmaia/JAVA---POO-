package cursojava.executavel;

public class PrimeiraClasseJava {
	
	/*Variavel Global, e acessivel a todos e seu valor e compartilado*/
	static int maiorIdadeGlobal = 30;
	
	/* Main e um metodo auto executavel em java*/
	public static void main(String[] args) {
		
		
		/*Variavel local, porque pertence somente a esse metodo, e o valor fica dentro do metodo*/
		int maiorIdade = 18;
		System.out.println(maiorIdade);
		
		//  CHAMA O METODO 2 AQUI PARA ELE SER EXECUTADO!
				metodo2();
	}
	
	public static void metodo2() {
		System.out.println("valor da variavel global e = " + maiorIdadeGlobal);
	
	}
	
}
