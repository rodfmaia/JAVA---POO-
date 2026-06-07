package cursojava.classes;

/*Essa e nossa Classe/Objeto que representa o Aluno*/
public class Aluno {

	/* Atributos do Aluno */
	public String nome;
	public int idade;
	String dataNascimento;
	String registroGeral;
	String numeroCpf;
	String nomeMae;
	String nomePai;
	String dataMatricula;
	String nomeEscola;
	String serieMatriculado;

	public Aluno() { /* Cria os dados na memoria - Sendo padrao do Java */

	}

	public Aluno(String nomePadrao) { /* Construtor */
		nome = nomePadrao;
	}

	public Aluno(String nomePadrao, int idadePadrao) {
		nome = nomePadrao;
		idade = idadePadrao;
	}
}
