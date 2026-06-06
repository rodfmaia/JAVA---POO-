package cursojava.executavel;

import javax.swing.JOptionPane;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		/*
		 * Criando a caixa de entrada para o usuario informar as notas (tipo
		 * STRING(texto))
		 */
		String nota1 = JOptionPane.showInputDialog("Informe a nota 1");
		String nota2 = JOptionPane.showInputDialog("Informe a nota 2");
		String nota3 = JOptionPane.showInputDialog("Informe a nota 3");
		String nota4 = JOptionPane.showInputDialog("Informe a nota 4");

		/*
		 * Convertendo o tipo STRING(digitado anteriormente pelo usuario) para
		 * DOUBLE(Pelo fato de ser notas com valores numericos)
		 */
		double dNota1 = Double.parseDouble(nota1);
		double dNota2 = Double.parseDouble(nota2);
		double dNota3 = Double.parseDouble(nota3);
		double dNota4 = Double.parseDouble(nota4);

		/*
		 * Fazendo a Media dos valores que o usuario digitou (usando os valores ja
		 * convertidos acima).
		 */
		double media = (dNota1 + dNota2 + dNota3 + dNota4) / 4;
		/* Media para aprovacao e 70 */

		if (media >= 50) {
			if (media >= 70) {
				/*
				 * Criando a caixa de saida informando o usuario a MEDIA das notas digitadas por
				 * ele
				 */
				JOptionPane.showMessageDialog(null, "Aluno esta aprovado com media de: " + media);
			} else {
				/*
				 * Criando a caixa de saida informando o usuario a MEDIA das notas digitadas por
				 * ele
				 */
				JOptionPane.showMessageDialog(null, "Aluno esta em recuperacao com media de: " + media);
			}
		} else {
			/*
			 * Criando a caixa de saida informando o usuario a MEDIA das notas digitadas por
			 * ele
			 */
			JOptionPane.showMessageDialog(null, "Aluno reprovado com media de : " + media);
		}

	}
}
