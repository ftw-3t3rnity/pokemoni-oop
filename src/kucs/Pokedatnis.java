package kucs;

import java.util.Arrays;

import javax.swing.JOptionPane;

public class Pokedatnis {

	public static void main(String[] args) {
		String izvelne;
		int izvelesIndekss;
		String[] darbibas = {"Izveidot Pokemonu","Pokemonu saraksts","Darbības ar Pokemonu",
				"Cīņa","Turnirs","Iziet"};
		
		String[] veidi = {"Elektriskais","Ūdens","Uguns","Zāles"};

		Pokemons[] pokemoni = new Pokemons[100];
		int pokIndekss = 0;

		do {
			izvelne = (String) JOptionPane.showInputDialog(null,
					"Izvēlies darbību", "Pokedatnis", JOptionPane.QUESTION_MESSAGE,
					null, darbibas, darbibas[0]);

			if (izvelne == null) break;
			izvelesIndekss = Arrays.asList(darbibas).indexOf(izvelne);

			switch (izvelesIndekss) {
			case 0:
				izvelne = (String) JOptionPane.showInputDialog(null,
						"Izvēlies Pokemona tipu", "Izvēle", JOptionPane.QUESTION_MESSAGE,
						null, veidi, veidi[0]);
				if (izvelne == null) break;

				int veidaIndekss = Arrays.asList(veidi).indexOf(izvelne);

				String nosaukums = JOptionPane.showInputDialog("Norādi Pokemona nosaukumu:");
				if (nosaukums == null) break;

				String treneris = JOptionPane.showInputDialog("Norādi trenera vārdu:");
				if (treneris == null) break;

				String limenis;
				do {
					limenis = JOptionPane.showInputDialog("Norādi līmeni (1-10):");
					if (limenis == null) break;
				} while (!limenis.matches("\\d+") || Integer.parseInt(limenis) < 1 || Integer.parseInt(limenis) > 10);
				if (limenis == null) break;

				String maxDziviba;
				do {
					maxDziviba = JOptionPane.showInputDialog("Norādi maksimālo dzīvību HP (10-20):");
					if (maxDziviba == null) break;
				} while (!maxDziviba.matches("\\d+") || Integer.parseInt(maxDziviba) < 10 || Integer.parseInt(maxDziviba) > 20);
				if (maxDziviba == null) break;
				
				if (veidaIndekss == 0) {
					String spriegums;
					do {
						spriegums = JOptionPane.showInputDialog("Norādi spriegumu (1-50):");
						if (spriegums == null) break;
					} while (!spriegums.matches("\\d+") || Integer.parseInt(spriegums) < 1 || Integer.parseInt(spriegums) > 50);
					if (spriegums == null) break;

					pokemoni[pokIndekss] = new ElektriskaisP(nosaukums, treneris,
							Integer.parseInt(limenis), Integer.parseInt(maxDziviba), Integer.parseInt(spriegums));
				} else if (veidaIndekss == 1) {
					String spiediens;
					do {
						spiediens = JOptionPane.showInputDialog("Norādi ūdens spiedienu (1-50):");
						if (spiediens == null) break;
					} while (!spiediens.matches("\\d+") || Integer.parseInt(spiediens) < 1 || Integer.parseInt(spiediens) > 50);
					if (spiediens == null) break;

					pokemoni[pokIndekss] = new UdensP(nosaukums, treneris,
							Integer.parseInt(limenis), Integer.parseInt(maxDziviba), Integer.parseInt(spiediens));
				} else if (veidaIndekss == 2) {
					String temperatura;
					do {
						temperatura = JOptionPane.showInputDialog("Norādi temperatūru (1-100):");
						if (temperatura == null) break;
					} while (!temperatura.matches("\\d+") || Integer.parseInt(temperatura) < 1 || Integer.parseInt(temperatura) > 100);
					if (temperatura == null) break;

					pokemoni[pokIndekss] = new UgunsP(nosaukums, treneris,
							Integer.parseInt(limenis), Integer.parseInt(maxDziviba), Integer.parseInt(temperatura));
				} else if (veidaIndekss == 3) {
					String saknuSpeks;
					do {
						saknuSpeks = JOptionPane.showInputDialog("Norādi sakņu spēku (1-50):");
						if (saknuSpeks == null) break;
					} while (!saknuSpeks.matches("\\d+") || Integer.parseInt(saknuSpeks) < 1 || Integer.parseInt(saknuSpeks) > 50);
					if (saknuSpeks == null) break;

					pokemoni[pokIndekss] = new ZalesP(nosaukums, treneris,
							Integer.parseInt(limenis), Integer.parseInt(maxDziviba), Integer.parseInt(saknuSpeks));
				}
				pokIndekss++;

				JOptionPane.showMessageDialog(null, "Pokemons veiksmīgi izveidots!");
				break;

			case 1:
				if (pokIndekss == 0) {
					JOptionPane.showMessageDialog(null, "Vispirms izveido Pokemonu!",
							"Brīdinājums", JOptionPane.WARNING_MESSAGE);
				} else {
					String saraksts = "";
					for (int i = 0; i < pokIndekss; i++) {
						saraksts += (i + 1) + ".\n" + pokemoni[i].info() + "\n\n";
					}
					JOptionPane.showMessageDialog(null, saraksts,
							"Pokemonu saraksts", JOptionPane.INFORMATION_MESSAGE);
				}
				break;

			case 2:
				if (pokIndekss == 0) {
					JOptionPane.showMessageDialog(null, "Vispirms izveido Pokemonu!",
							"Brīdinājums", JOptionPane.WARNING_MESSAGE);
				} else {
					String[] pokSaraksts = new String[pokIndekss];
					for (int i = 0; i < pokIndekss; i++) {
						pokSaraksts[i] = (i + 1) + ". " + pokemoni[i].dabutNosaukums()
								+ " (" + pokemoni[i].dabutTreneris() + ")";
					}

					String izvPokStr = (String) JOptionPane.showInputDialog(null,
							"Izvēlies Pokemonu", "Darbības ar Pokemonu",
							JOptionPane.QUESTION_MESSAGE, null, pokSaraksts, pokSaraksts[0]);
					if (izvPokStr == null) break;

					int izvPok = Arrays.asList(pokSaraksts).indexOf(izvPokStr);

					String[] pokDarbibas = {"Ārstēt", "Attīstīt", "Informācija"};
					String pokDarb = (String) JOptionPane.showInputDialog(null,
							"Izvēlies darbību ar " + pokemoni[izvPok].dabutNosaukums(),
							"Darbība", JOptionPane.QUESTION_MESSAGE,
							null, pokDarbibas, pokDarbibas[0]);
					if (pokDarb == null) break;

					if (pokDarb.equals("Ārstēt")) {
						JOptionPane.showMessageDialog(null, pokemoni[izvPok].dziedet(),
								"Rezultāts", JOptionPane.INFORMATION_MESSAGE);
					} else if (pokDarb.equals("Attīstīt")) {
						JOptionPane.showMessageDialog(null, pokemoni[izvPok].attistit(),
								"Rezultāts", JOptionPane.INFORMATION_MESSAGE);
					} else if (pokDarb.equals("Informācija")) {
						JOptionPane.showMessageDialog(null, pokemoni[izvPok].info(),
								"Pokemona informācija", JOptionPane.INFORMATION_MESSAGE);
					}
				}
				break;
				
			case 3:
				if (pokIndekss < 2) {
					JOptionPane.showMessageDialog(null, "Cīņai ir nepieciešami vismaz 2 Pokemoni!",
							"Brīdinājums", JOptionPane.WARNING_MESSAGE);
				} else {
					String[] pokSaraksts = new String[pokIndekss];
					for (int i = 0; i < pokIndekss; i++) {
						pokSaraksts[i] = (i + 1) + ". " + pokemoni[i].dabutNosaukums()
								+ " (HP: " + pokemoni[i].dabutDziviba() + "/" + pokemoni[i].dabutMaxDziviba() + ")";
					}

					String p1Str = (String) JOptionPane.showInputDialog(null,
							"Izvēlies 1. Pokemonu", "Cīņa", JOptionPane.QUESTION_MESSAGE,
							null, pokSaraksts, pokSaraksts[0]);
					if (p1Str == null) break;
					int izv1 = Arrays.asList(pokSaraksts).indexOf(p1Str);

					String p2Str = (String) JOptionPane.showInputDialog(null,
							"Izvēlies 2. Pokemonu", "Cīņa", JOptionPane.QUESTION_MESSAGE,
							null, pokSaraksts, pokSaraksts[0]);
					if (p2Str == null) break;
					int izv2 = Arrays.asList(pokSaraksts).indexOf(p2Str);

					if (izv1 == izv2) {
						JOptionPane.showMessageDialog(null, "Pokemons nevar cīnīties pats ar sevi!",
								"Brīdinājums", JOptionPane.WARNING_MESSAGE);
						break;
					}

					Pokemons p1 = pokemoni[izv1];
					Pokemons p2 = pokemoni[izv2];

					if (p1.dabutDziviba() <= 0 || p2.dabutDziviba() <= 0) {
						JOptionPane.showMessageDialog(null, "Kāds no Pokemoniem ir bezsamaņā! Vispirms izārstē to.",
								"Brīdinājums", JOptionPane.WARNING_MESSAGE);
						break;
					}

					int raunds = 1;
					while (p1.dabutDziviba() > 0 && p2.dabutDziviba() > 0) {
						int turpinat = JOptionPane.showConfirmDialog(null,
								"Raunds " + raunds + "\n"
										+ p1.dabutNosaukums() + ": " + p1.dabutDziviba() + "/" + p1.dabutMaxDziviba() + " HP\n"
										+ p2.dabutNosaukums() + ": " + p2.dabutDziviba() + "/" + p2.dabutMaxDziviba() + " HP\n\n"
										+ "Uzbrukt?",
								"Cīņa", JOptionPane.YES_NO_OPTION);

						if (turpinat != JOptionPane.YES_OPTION) break;

						String logs = "Raunds " + raunds + ":\n" + p1.uzbrukt(p2);

						if (p2.dabutDziviba() > 0) {
							logs += "\n" + p2.uzbrukt(p1);
						}

						JOptionPane.showMessageDialog(null, logs,
								"Raunda rezultāts", JOptionPane.INFORMATION_MESSAGE);
						raunds++;
					}

					if (p1.dabutDziviba() <= 0) {
						JOptionPane.showMessageDialog(null, "Uzvarētājs: " + p2.dabutNosaukums() + "!",
								"Cīņa beigusies", JOptionPane.INFORMATION_MESSAGE);
					} else if (p2.dabutDziviba() <= 0) {
						JOptionPane.showMessageDialog(null, "Uzvarētājs: " + p1.dabutNosaukums() + "!",
								"Cīņa beigusies", JOptionPane.INFORMATION_MESSAGE);
					}
				}
				break;
				
			case 4:
				if (pokIndekss < 2) {
					JOptionPane.showMessageDialog(null, "Turnīram ir nepieciešami vismaz 2 Pokemoni!",
							"Brīdinājums", JOptionPane.WARNING_MESSAGE);
				} else {
					for (int i = 0; i < pokIndekss; i++) {
						if (pokemoni[i].dabutDziviba() <= 0) {
							JOptionPane.showMessageDialog(null,
									"Kāds no Pokemoniem ir bezsamaņā! Vispirms izārstē visus Pokemonus.",
									"Brīdinājums", JOptionPane.WARNING_MESSAGE);
							break;
						}
					}

					boolean visiDzivi = true;
					for (int i = 0; i < pokIndekss; i++) {
						if (pokemoni[i].dabutDziviba() <= 0) {
							visiDzivi = false;
							break;
						}
					}
					if (!visiDzivi) break;

					Pokemons cempions = pokemoni[0];
					String turniraLogs = "TURNĪRA GAITA:\n\n";

					for (int i = 1; i < pokIndekss; i++) {
						Pokemons pretinieks = pokemoni[i];
						turniraLogs += i + ". cīņa: " + cempions.dabutNosaukums()
								+ " pret " + pretinieks.dabutNosaukums() + "\n";

						while (cempions.dabutDziviba() > 0 && pretinieks.dabutDziviba() > 0) {
							cempions.uzbrukt(pretinieks);
							if (pretinieks.dabutDziviba() > 0) {
								pretinieks.uzbrukt(cempions);
							}
						}

						if (cempions.dabutDziviba() > 0) {
							turniraLogs += "Uzvarēja: " + cempions.dabutNosaukums()
									+ " (atlikušie HP: " + cempions.dabutDziviba() + "/" + cempions.dabutMaxDziviba() + ")\n\n";
						} else {
							cempions = pretinieks;
							turniraLogs += "Uzvarēja: " + cempions.dabutNosaukums()
									+ " (atlikušie HP: " + cempions.dabutDziviba() + "/" + cempions.dabutMaxDziviba() + ")\n\n";
						}
					}

					turniraLogs += "TURNĪRA ČEMPIONS: " + cempions.dabutNosaukums()
							+ " (Treneris: " + cempions.dabutTreneris() + ")!\n"
							+ cempions.attistit();

					JOptionPane.showMessageDialog(null, turniraLogs,
							"Turnīra rezultāti", JOptionPane.INFORMATION_MESSAGE);
				}
				break;

			}

		} while (izvelesIndekss != 5);
	}
}