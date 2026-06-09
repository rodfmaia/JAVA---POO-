package cursojava.executavel;

import javax.swing.JOptionPane;

import cursojava.classes.Aluno;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		/* new Aluno() e uma instancia (criacao de objeto) */
		/* aluno1 e uma referencia para o objeto aluno */
		/* Aluno e uma variavel de referencia criado na classe (MOLDE) */
		/*
		String nome = JOptionPane.showInputDialog("Qual o nome do aluno?");
		String idade = JOptionPane.showInputDialog("Qual a idade?");
		String dataNascimento = JOptionPane.showInputDialog("Data de Nascimento:");
		String rg = JOptionPane.showInputDialog("RG: ");
		String cpf = JOptionPane.showInputDialog("CPF: ");
		String nomemae = JOptionPane.showInputDialog("Nome da mae: ");
		String nomepai = JOptionPane.showInputDialog("Nome do pai: ");
		String dataMatricula = JOptionPane.showInputDialog("data da matricula: ");
		String seriematriculado = JOptionPane.showInputDialog("Serie do aluno: ");
		String nota1 = JOptionPane.showInputDialog("Qual e a primeira nota do aluno?");
		String nota2 = JOptionPane.showInputDialog("Qual e a segunda nota do aluno?");
		String nota3 = JOptionPane.showInputDialog("Qual e a terceira nota do aluno?");
		String nota4 = JOptionPane.showInputDialog("Qual e a quarta nota do aluno?");
		
		Aluno aluno1 = new Aluno();
		aluno1.setNome(nome);
		aluno1.setIdade(Integer.valueOf(idade));
		aluno1.setDataNascimento(dataNascimento);
		aluno1.setRegistroGeral(rg);
		aluno1.setNumeroCpf(cpf);
		aluno1.setNomeMae(nomemae);
		aluno1.setNomePai(nomepai);
		aluno1.setDataMatricula(dataMatricula);
		aluno1.setSerieMatriculado(seriematriculado);
		aluno1.setNota1(Double.parseDouble(nota1));
		aluno1.setNota2(Double.parseDouble(nota2));
		aluno1.setNota3(Double.parseDouble(nota3));
		aluno1.setNota4(Double.parseDouble(nota4));
		*/
		
		/*System.out.println(aluno1.toString()); /* Descricao do Objeto na memoria */
		/*System.out.println("Media do aluno= " + aluno1.getMediaNota());
		System.out.println("Resultado= " + aluno1.getAlunoAprovado());*/
		
		/*Equals e hashcode (Diferenciar e comparar Objetos) */
		
		Aluno aluno1 = new Aluno();
		aluno1.setNome("Rod");
		aluno1.setNome("123");
		Aluno aluno2 = new Aluno();
		aluno2.setNome("Rod");
		aluno2.setNome("345");
		
		if (aluno1.equals(aluno2)) {
			System.out.println("Alunos sao iguais");
		}else {
			System.out.println("Alunos nao sao iguais");
		}
		
	}
}
