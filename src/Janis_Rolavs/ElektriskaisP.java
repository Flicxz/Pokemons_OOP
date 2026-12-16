package Janis_Rolavs;

public class ElektriskaisP extends Pokemons {

	public ElektriskaisP(String element, String name, int power, int level, int HP, int maxHP) {
		super(element, name, power, level, HP, maxHP);
	}

	@Override
	protected int specialDamage() {
		int damage = noteiktPower() * 2 + noteiktlevel() * 2 + rnd.nextInt(6);
		if (rnd.nextInt(100) < 30) {
			damage *= 2;
		}
		return damage;
	}

	@Override
	public String noteiktSpecialName() {
		return "Thunderbolt";
	}
}