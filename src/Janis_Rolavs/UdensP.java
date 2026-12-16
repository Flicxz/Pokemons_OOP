package Janis_Rolavs;
 
public class UdensP extends Pokemons {
 
	public UdensP(String element, String name, int power, int level, int HP, int maxHP) {
		super(element, name, power, level, HP, maxHP);
	}
 
	public int noteiktWaterPower() {
		return noteiktPower() * 2;
	}
 
	@Override
	protected int specialDamage() {
		return noteiktWaterPower() + noteiktlevel() * 2 + rnd.nextInt(6);
	}
 
	@Override
	public String noteiktSpecialName() {
		return "Hydro Pump";
	}
}