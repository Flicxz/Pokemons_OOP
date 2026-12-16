package Janis_Rolavs;

import java.util.Random;

import javax.swing.JOptionPane;

public class Cina {
	public static int UZVARA = 1;
	public static int ZAUDEJUMS = 0;
	public static int PABEGA = -1;

	private static Random rand = new Random();

	public static Pokemons izveidotPretinieku(int level) {
		String[][] vardi = {
				{ "Pikachu", "Jolteon", "Zapdos", "Luxray", "Magnezone" },
				{ "Squirtle", "Gyarados", "Vaporeon", "Blastoise", "Greninja" },
				{ "Charmander", "Charizard", "Arcanine", "Flareon", "Blaziken" } };
		int tips = rand.nextInt(3);
		String name = vardi[tips][rand.nextInt(5)];
		int power = 20 + (level - 1) * 5;
		int maxHP = 100 + (level - 1) * 10;

		if (tips == 0) {
			return new ElektriskaisP("electric", name, power, level, maxHP, maxHP);
		} else if (tips == 1) {
			return new UdensP("water", name, power, level, maxHP, maxHP);
		} else {
			return new UgunsP("fire", name, power, level, maxHP, maxHP);
		}
	}

	private static String statuss(Pokemons p) {
		return p.noteiktName() + " (" + p.noteiktElementu() + ", Lvl " + p.noteiktlevel() + ")  HP: "
				+ p.noteiktHP() + "/" + p.noteiktMaxHP();
	}

	private static String uzbrukt(Pokemons a, Pokemons d, String veids) {
		int raw;
		String nosaukums;
		if (veids.equals("Punch")) {
			raw = a.punch();
			nosaukums = "Punch";
		} else if (veids.equals("Kick")) {
			raw = a.kick();
			nosaukums = "Kick";
		} else {
			raw = a.special();
			nosaukums = a.noteiktSpecialName();
		}

		if (raw <= 0) {
			return a.noteiktName() + " izmantoja " + nosaukums + ", bet netrāpīja!";
		}

		double m = a.typeMultiplier(d.noteiktElementu());
		int damage = (int) Math.round(raw * m);
		d.takeDamage(damage);

		String efekts = "";
		if (m > 1) {
			efekts = " Ļoti efektīvi!";
		} else if (m < 1) {
			efekts = " Nav īpaši efektīvi...";
		}
		return a.noteiktName() + " izmantoja " + nosaukums + " un nodarīja " + damage + " damage." + efekts;
	}

	private static String pretiniekaGajiens(Pokemons p, Pokemons s) {
		if (p.noteiktHP() < p.noteiktMaxHP() * 0.35 && p.noteiktHealsLeft() > 0 && rand.nextInt(100) < 50) {
			int h = p.heal();
			return p.noteiktName() + " healed " + h + " HP.";
		}
		int r = rand.nextInt(3);
		if (r == 2 && p.noteiktSpecialLeft() > 0) {
			return uzbrukt(p, s, "Special");
		} else if (r == 1) {
			return uzbrukt(p, s, "Kick");
		}
		return uzbrukt(p, s, "Punch");
	}

	public static int cinasanas(Pokemons speletajs, Pokemons pretinieks) {
		speletajs.resetBattle();
		pretinieks.resetBattle();

		String[] darbibas = { "Punch", "Kick", "Special", "Heal", "Run" };
		String zinojums = "Parādījās " + pretinieks.noteiktName() + " (" + pretinieks.noteiktElementu() + ", Lvl "
				+ pretinieks.noteiktlevel() + ")!";

		while (true) {
			String teksts = zinojums + "\n\n" + statuss(speletajs) + "\n" + statuss(pretinieks)
					+ "\n\nIzvēlies darbību (Special: " + speletajs.noteiktSpecialName() + " x"
					+ speletajs.noteiktSpecialLeft() + ", Heal x" + speletajs.noteiktHealsLeft() + "):";

			String izv = (String) JOptionPane.showInputDialog(null, teksts, "Cīņa", JOptionPane.QUESTION_MESSAGE, null,
					darbibas, darbibas[0]);

			if (izv == null) {
				zinojums = "Izvēlies darbību (vai Run, lai bēgtu).";
				continue;
			}

			String sZin;
			switch (izv) {
			case "Punch":
				sZin = uzbrukt(speletajs, pretinieks, "Punch");
				break;
			case "Kick":
				sZin = uzbrukt(speletajs, pretinieks, "Kick");
				break;
			case "Special":
				if (speletajs.noteiktSpecialLeft() <= 0) {
					zinojums = "Special attack vairs nav pieejams!";
					continue;
				}
				sZin = uzbrukt(speletajs, pretinieks, "Special");
				break;
			case "Heal":
				if (speletajs.noteiktHealsLeft() <= 0) {
					zinojums = "heal reizes ir beigušās!";
					continue;
				}
				if (speletajs.noteiktHP() >= speletajs.noteiktMaxHP()) {
					zinojums = "HP jau ir pilns!";
					continue;
				}
				sZin = speletajs.noteiktName() + " healed " + speletajs.heal() + " HP.";
				break;
			default: // Run
				if (speletajs.run()) {
					JOptionPane.showMessageDialog(null, speletajs.noteiktName() + " veiksmīgi aizbēga!");
					return PABEGA;
				}
				sZin = speletajs.noteiktName() + " mēģināja aizbēgt, bet neizdevās!";
				break;
			}

			if (pretinieks.isFainted()) {
				JOptionPane.showMessageDialog(null,
						sZin + "\n" + pretinieks.noteiktName() + " zaudēja samaņu! Tu uzvarēji cīņā!");
				return UZVARA;
			}

			String pZin = pretiniekaGajiens(pretinieks, speletajs);

			if (speletajs.isFainted()) {
				JOptionPane.showMessageDialog(null,
						sZin + "\n" + pZin + "\n" + speletajs.noteiktName() + " zaudēja samaņu! Tu zaudēji cīņu.");
				return ZAUDEJUMS;
			}

			zinojums = sZin + "\n" + pZin;
		}
	}
}