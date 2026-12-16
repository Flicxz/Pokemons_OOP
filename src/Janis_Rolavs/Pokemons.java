package Janis_Rolavs;

import javax.swing.JOptionPane;

public class Pokemons {
private String element, name;
private int power, level, HP, maxHP;

public Pokemons(String element, String name, int power, int level, int HP, int maxHP) {
	this.element = element;
	this.name = name;
	this.power = 20;
	this.level = 1;
	this.HP = 100;
	this.maxHP = 100;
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


}
