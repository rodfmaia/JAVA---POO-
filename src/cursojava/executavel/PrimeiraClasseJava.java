package cursojava.executavel;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		int nota1 = 90;
		int nota2 = 90;
		int nota3 = 90;
		int nota4 = 90;
		int media = 0;

		media = (nota1 + nota2 + nota3 + nota4) / 4;

		/* SWITCH CASE: OPERACOES EXATAS */
		int dia = 3;

		switch (dia) {
		case 1:
			System.out.println("Domingo");
			break;

		case 2:
			System.out.println("Segunda");
			break;

		case 3:
			System.out.println("Terca");
			break;

		default:
			System.out.println("Outro dia qualquer ");
			break;
		}

	}
}
