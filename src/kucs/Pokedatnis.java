package kucs;

import java.util.Arrays;
import javax.swing.JOptionPane;

public class Pokedatnis {

	public static void main(String[] args) {
		String izvelne;
		int izvelesIndekss;
		String[] darbibas = {"Izveidot Pokemonu","Pokemonu saraksts","Darbības ar Pokemonu",
				"Cīņa","Iziet"
				};
		String[] veidi = {"Elektriskais","Ūdens","Uguns","Zāles"
		};

		do {
			izvelne = (String) JOptionPane.showInputDialog(null,
					"Izvēlies darbību", "Pokedatnis", JOptionPane.QUESTION_MESSAGE,
					null, darbibas, darbibas[0]);

			if (izvelne == null) break;
			izvelesIndekss = Arrays.asList(darbibas).indexOf(izvelne);

			switch (izvelesIndekss) {
			case 0:
				
				break;

			case 1:
				
				break;

			case 2:
				
				break;

			case 3:
				
				break;
			}

		} while (izvelesIndekss != 4);
	}
}