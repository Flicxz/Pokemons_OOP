package Janis_Rolavs;

import java.util.Random;

public class Pokemons {
	private String element, name;
	private int power, level, HP, maxHP;
	private int healsLeft = 3;
	private int specialLeft = 3;

	protected static Random rnd = new Random();

	public Pokemons(String element, String name, int power, int level, int HP, int maxHP) {
		this.element = element;
		this.name = name;
		this.power = power;
		this.level = level;
		this.HP = HP;
		this.maxHP = maxHP;
	}

	public String noteiktElementu() {
		return element;
	}

	public String noteiktName() {
		return name;
	}

	public int noteiktlevel() {
		return level;
	}

	public int noteiktHP() {
		return HP;
	}

	public int noteiktMaxHP() {
		return maxHP;
	}

	public int noteiktPower() {
		return power;
	}

	public int noteiktHealsLeft() {
		return healsLeft;
	}

	public int noteiktSpecialLeft() {
		return specialLeft;
	}

	public boolean isFainted() {
		return HP <= 0;
	}

	public void takeDamage(int damage) {
		HP -= damage;
		if (HP < 0) {
			HP = 0;
		}
	}

	public void restoreHP() {
		HP = maxHP;
	}

	public void resetBattle() {
		healsLeft = 3;
		specialLeft = 3;
	}

	public void levelUp() {
		level++;
		power += 5;
		maxHP += 10;
		HP = maxHP;
	}


	public int punch() {
		return power + level * 2 + rnd.nextInt(6);
	}

	public int kick() {
		if (rnd.nextInt(100) < 30) {
			return 0;
		}
		return (int) (power * 1.5) + level * 2 + rnd.nextInt(6);
	}


	public int heal() {
		if (healsLeft <= 0) {
			return 0;
		}
		healsLeft--;
		int amount = Math.min(maxHP / 3, maxHP - HP);
		HP += amount;
		return amount;
	}

	public boolean run() {
		return rnd.nextInt(100) < 50;
	}

	public int special() {
		if (specialLeft <= 0) {
			return 0;
		}
		specialLeft--;
		return specialDamage();
	}

	protected int specialDamage() {
		return power * 2;
	}

	public String noteiktSpecialName() {
		return "Special";
	}

	// Elementu efektivitāte: electric > water > fire > electric
	public double typeMultiplier(String enemyElement) {
		String a = element.toLowerCase();
		String b = enemyElement.toLowerCase();
		if ((a.equals("electric") && b.equals("water")) || (a.equals("water") && b.equals("fire"))
				|| (a.equals("fire") && b.equals("electric"))) {
			return 1.5;
		}
		if ((a.equals("water") && b.equals("electric")) || (a.equals("fire") && b.equals("water"))
				|| (a.equals("electric") && b.equals("fire"))) {
			return 0.75;
		}
		return 1.0;
	}
}