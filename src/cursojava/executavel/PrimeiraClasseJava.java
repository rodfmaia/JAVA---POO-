package cursojava.executavel;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {
		
		/*Estrutura de repeticao FOR*/
		
		for (int num = 0; num <= 10; num++) { /*posso declarar a variavel dentro dos parenteses (), logo em seguida definir a quantidade de repeticoes e colocar o incremento*/
			System.out.println("O numero atual e: " + num);
		}
		for (int num2 = 10; num2 >= 0; num2--) { /*usando FOR para fazer contagem regressiva*/
			System.out.println("O numero atual e: " + num2);
		}
	}
}
