package cursojava.executavel;

import cursojava.classes.Aluno;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		/* new Aluno() e uma instancia (criacao de objeto) */
		/* aluno1 e uma referencia par ao objeto aluno */
		Aluno aluno1 = new Aluno();/* Aqui sera o Joao */

		Aluno aluno2 = new Aluno();/* Aqui sera o Pedro */

		Aluno aluno3 = new Aluno();/* Aqui sera o Rodrigho */

		Aluno aluno4 = new Aluno("Maria"); /* Objeto sempre tera por padrao o nome Maria */

		Aluno aluno5 = new Aluno("Jose", 50); /* Definindo o nome e a idade do Jose, usando o construtor definido */
	}
}
