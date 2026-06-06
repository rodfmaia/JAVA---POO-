package cursojava.executavel;

import javax.swing.JOptionPane;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		String carros = JOptionPane.showInputDialog("Informe a quantidade de carros");
		String pessoas = JOptionPane.showInputDialog("Informe a quantidade de pessoas");
		
		double carroNumero = Double.parseDouble(carros);
		double pessoasNumero = Double.parseDouble(pessoas);
		
		int divisao = (int) (carroNumero / pessoasNumero);
		
		int resto = (int) (carroNumero % pessoasNumero);
		
		
		JOptionPane.showMessageDialog(null, "Divisao para pessoas deu: " + divisao + " carros, e sobrou: " + resto + " carros");
	}
}
