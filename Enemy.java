/*
Autor: Juan Jose Herrarte
Curso: CC2008 – Programación Orientada a Objetos (UVG, Semestre II 2025)
Proyecto: Batalla por Turnos
Fecha: 2025-09-28
Última edición: 2025-09-28
*/
import java.util.*;

public class Enemy extends Character {
    private String type;
    private boolean boss;

    public Enemy(String name, String type, boolean boss, int maxHp, int attack) {
        super(name, maxHp, attack);
        this.type = type;
        this.boss = boss;
        if (boss) this.addAttack(2);
    }

    public void special(List<Character> targets) {
        if (targets == null || targets.isEmpty() || !isAlive()) return;
        Character t = targets.get(0);
        int dmg = (int)Math.ceil(this.attack * 1.5);
        t.receiveDamage(dmg);
    }

    public String getType() { return type; }
    public boolean isBoss() { return boss; }
}
