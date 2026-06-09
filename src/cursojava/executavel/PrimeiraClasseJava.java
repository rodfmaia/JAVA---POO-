package cursojava.executavel;

import javax.swing.JOptionPane;

import cursojava.classes.Aluno;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		/* new Aluno() e uma instancia (criacao de objeto) */
		/* aluno1 e uma referencia para o objeto aluno */
		/* Aluno e uma variavel de referencia criado na classe (MOLDE) */
		
		String nome = JOptionPane.showInputDialog("Qual o nome do aluno?");
		String idade = JOptionPane.showInputDialog("Qual a idade?");
		String dataNascimento = JOptionPane.showInputDialog("Data de Nascimento:");
		String rg = JOptionPane.showInputDialog("RG: ");
		String cpf = JOptionPane.showInputDialog("CPF: ");
		String nomemae = JOptionPane.showInputDialog("Nome da mae: ");
		String nomepai = JOptionPane.showInputDialog("Nome do pai: ");
		String dataMatricula = JOptionPane.showInputDialog("data da matricula: ");
		String seriematriculado = JOptionPane.showInputDialog("Serie do aluno: ");
		String disciplina1 = JOptionPane.showInputDialog("Qual e a disciplina 1");
		String nota1 = JOptionPane.showInputDialog("Qual e a primeira nota do aluno?");
		String disciplina2 = JOptionPane.showInputDialog("Qual e a disciplina 2");
		String nota2 = JOptionPane.showInputDialog("Qual e a segunda nota do aluno?");
		String disciplina3 = JOptionPane.showInputDialog("Qual e a disciplina 3");
		String nota3 = JOptionPane.showInputDialog("Qual e a terceira nota do aluno?");
		String disciplina4 = JOptionPane.showInputDialog("Qual e a disciplina 4");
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
		
		aluno1.getDisciplina().setNota1(Double.parseDouble(nota1));
		aluno1.getDisciplina().setNota2(Double.parseDouble(nota2));
		aluno1.getDisciplina().setNota3(Double.parseDouble(nota3));
		aluno1.getDisciplina().setNota4(Double.parseDouble(nota4));
		
		aluno1.getDisciplina().setDisciplina1(disciplina1);
		aluno1.getDisciplina().setDisciplina2(disciplina2);
		aluno1.getDisciplina().setDisciplina3(disciplina3);
		aluno1.getDisciplina().setDisciplina4(disciplina4);
		
		System.out.println(aluno1.toString()); /* Descricao do Objeto na memoria */
		System.out.println("Media do aluno= " + aluno1.getMediaNota());
		System.out.println("Resultado= " + aluno1.getAlunoAprovado());
		
		
		
	}
}
