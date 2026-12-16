package Janis_Rolavs;

public class UgunsP extends Pokemons {

	public UgunsP(String element, String name, int power, int level, int HP, int maxHP) {
		super(element, name, power, level, HP, maxHP);
	}

	@Override
	protected int specialDamage() {
		int burn = 8;
		return noteiktPower() * 2 + noteiktlevel() * 2 + burn + rnd.nextInt(6);
	}

	@Override
	public String noteiktSpecialName() {
		return "Flamethrower";
	}
}