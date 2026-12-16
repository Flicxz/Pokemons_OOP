package Janis_Rolavs;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Pokedatnis {
	public static Scanner scan = new Scanner(System.in);
	public static Pokemons[] Pokemoni = new Pokemons[100];
	public static int pIndekss = -1;
	public static String fails = "treneri.txt";
	public static String tVards = null;

	public static void izveletiesP() {
		if (pIndekss >= 99) {
			JOptionPane.showMessageDialog(null, "Pokemonu limits sasniegts!", "Brīdinājums",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String[] elements = { "Electric", "Water", "Fire" };
		String izv = (String) JOptionPane.showInputDialog(null, "Izvēlies elementu", "Izvēle",
				JOptionPane.QUESTION_MESSAGE, null, elements, elements[0]);
		if (izv == null)
			return;

		String element;
		String[] pokemoni;
		switch (izv) {
		case "Electric":
			element = "electric";
			pokemoni = new String[] { "Pikachu", "Jolteon", "Zapdos", "Luxray", "Magnezone" };
			break;
		case "Water":
			element = "water";
			pokemoni = new String[] { "Squirtle", "Gyarados", "Vaporeon", "Blastoise", "Greninja" };
			break;
		default:
			element = "fire";
			pokemoni = new String[] { "Charmander", "Charizard", "Arcanine", "Flareon", "Blaziken" };
			break;
		}

		String name = (String) JOptionPane.showInputDialog(null, "Izvēlies pokemonu", "Izvēle",
				JOptionPane.QUESTION_MESSAGE, null, pokemoni, pokemoni[0]);
		if (name == null)
			return;

		int power = 20, level = 1, HP = 100, maxHP = 100;
		pIndekss++;
		if (element.equals("electric")) {
			Pokemoni[pIndekss] = new ElektriskaisP(element, name, power, level, HP, maxHP);
		} else if (element.equals("water")) {
			Pokemoni[pIndekss] = new UdensP(element, name, power, level, HP, maxHP);
		} else {
			Pokemoni[pIndekss] = new UgunsP(element, name, power, level, HP, maxHP);
		}

		Metodes.saglabatFaila(fails);
		JOptionPane.showMessageDialog(null, "Jūs izvēlējāties " + name + ", kuram elements ir " + element);
	}

	public static void turnirs() {
		if (pIndekss < 0) {
			JOptionPane.showMessageDialog(null, "Vispirms izvēlies vismaz vienu pokemonu!", "Brīdinājums",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String[] opcijas = new String[pIndekss + 1];
		for (int i = 0; i <= pIndekss; i++) {
			Pokemons p = Pokemoni[i];
			opcijas[i] = i + ". " + p.noteiktName() + " (" + p.noteiktElementu() + ", Lvl " + p.noteiktlevel() + ")";
		}

		String izv = (String) JOptionPane.showInputDialog(null, "Izvēlies pokemonu turnīram", "Turnīrs",
				JOptionPane.QUESTION_MESSAGE, null, opcijas, opcijas[0]);
		if (izv == null)
			return;

		int idx = 0;
		for (int i = 0; i < opcijas.length; i++) {
			if (opcijas[i].equals(izv)) {
				idx = i;
			}
		}
		Pokemons speletajs = Pokemoni[idx];
		speletajs.restoreHP();

		int KARTAS = 3;
		int rezultats = Cina.UZVARA;

		for (int k = 1; k <= KARTAS; k++) {
			JOptionPane.showMessageDialog(null, "Turnīrs: " + k + ". kārta no " + KARTAS, "Turnīrs",
					JOptionPane.INFORMATION_MESSAGE);
			Pokemons pretinieks = Cina.izveidotPretinieku(speletajs.noteiktlevel());
			rezultats = Cina.cinasanas(speletajs, pretinieks);
			if (rezultats != Cina.UZVARA) {
				break;
			}
		}

		if (rezultats == Cina.UZVARA) {
			speletajs.levelUp();
			JOptionPane.showMessageDialog(null, "Tu uzvarēji turnīru! " + speletajs.noteiktName()
					+ " pacēlās uz līmeni " + speletajs.noteiktlevel() + "!", "Turnīrs", JOptionPane.INFORMATION_MESSAGE);
		} else if (rezultats == Cina.PABEGA) {
			JOptionPane.showMessageDialog(null, "Tu pameti turnīru.", "Turnīrs", JOptionPane.INFORMATION_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(null, "Turnīrs zaudēts. Mēģini vēlreiz!", "Turnīrs",
					JOptionPane.INFORMATION_MESSAGE);
		}

		speletajs.restoreHP();
		Metodes.saglabatFaila(fails);
	}

	public static void main(String[] args) {
		Metodes.ieladetNoFaila(fails);
		String izvelne;
		String[] darbibas = { "Ievadīt trenera vārdu", "Izvēlēties pokemonu",
				"Apskatīt pokemonus", "Turnīrs", "Apturēt" };

		do {
			izvelne = (String) JOptionPane.showInputDialog(null, "Izvēlies darbību", "Izvēle",
					JOptionPane.QUESTION_MESSAGE, null, darbibas, darbibas[0]);

			if (izvelne == null)
				break;

			switch (izvelne) {

			case "Ievadīt trenera vārdu":
				do {
					tVards = JOptionPane.showInputDialog(null, "Kā sauks treneri?");
				} while (tVards == null || tVards.trim().isEmpty());
				Metodes.saglabatFaila(fails);
				break;

			case "Izvēlēties pokemonu":
				izveletiesP();
				break;

			case "Apskatīt pokemonus":
				Metodes.apskatitFailu(fails);
				break;

			case "Turnīrs":
				turnirs();
				break;
			}
		} while (!izvelne.equals("Apturēt"));
	}
}