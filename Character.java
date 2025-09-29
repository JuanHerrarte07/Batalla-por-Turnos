/*
Autor: Juan Jose Herrarte
Curso: CC2008 – Programación Orientada a Objetos (UVG, Semestre II 2025)
Proyecto: Batalla por Turnos
Fecha: 2025-09-28
Última edición: 2025-09-28
*/
import java.util.*;

public abstract class Character {
    protected String name;
    protected int maxHp;
    protected int hp;
    protected int attack;

    public Character(String name, int maxHp, int attack) {
        this.name = name;
        this.maxHp = Math.max(1, maxHp);
        this.hp = this.maxHp;
        this.attack = Math.max(1, attack);
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void receiveDamage(int d) {
        hp = Math.max(0, hp - Math.max(0, d));
    }

    public void basicAttack(Character target) {
        if (target != null && this.isAlive()) target.receiveDamage(attack);
    }

    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getAttack() { return attack; }
    public void addAttack(int bonus) { attack = Math.max(1, attack + bonus); }
}
