package cursojava.executavel;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		int nota1 = 91;
		int nota2 = 90;

		if (nota1 == nota2) {
			System.out.println("as notas sao iguais");
		} else {
			System.out.println("as notas sao diferentes");
		}
		if (nota1 != nota2) {
			System.out.println("as notas sao diferentes");
		} else {
			System.out.println("as notas sao iguais");
		}

		if (nota1 < nota2) {
			System.out.println("a nota 1 e menor");
		} else {
			System.out.println("a nota 2 e maior");
		}
		if (nota1 <= nota2) {
			System.out.println("a nota 1 e menor ou igual");
		} else {
			System.out.println("a nota 2 e maior ou igual");
		}
		if (nota1 > nota2) {
			System.out.println("a nota 1 e maior");
		} else {
			System.out.println("a nota 2 e maior ou igual");
		}
		if (nota1 >= nota2) {
			System.out.println("a nota 1 e maior ou igual");
		} else {
			System.out.println("a nota 2 e maior ou igual");
		}
	}
}
