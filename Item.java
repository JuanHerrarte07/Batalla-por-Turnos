/*
Autor: Juan Jose Herrarte
Curso: CC2008 – Programación Orientada a Objetos (UVG, Semestre II 2025)
Proyecto: Batalla por Turnos
Fecha: 2025-09-28
Última edición: 2025-09-28
*/
import java.util.*;

public class Item {
    private String name;
    private int heal;
    private int atkBoost;

    public Item(String name, int heal, int atkBoost) {
        this.name = name;
        this.heal = Math.max(0, heal);
        this.atkBoost = atkBoost;
    }

    public void apply(Player user, List<Character> targets) {
        if (user == null) return;
        if (heal > 0) {
            int newHp = Math.min(user.getMaxHp(), user.getHp() + heal);
            int delta = newHp - user.getHp();
            if (delta > 0) user.receiveDamage(-delta);
        }
        if (atkBoost != 0) user.addAttack(atkBoost);
        if (targets != null && !targets.isEmpty() && atkBoost < 0) {
            for (Character c : targets) if (c != null) c.receiveDamage(-atkBoost);
        }
    }

    public String getName() { return name; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Item)) return false;
        Item other = (Item)o;
        return Objects.equals(name, other.name) && heal == other.heal && atkBoost == other.atkBoost;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, heal, atkBoost);
    }
}
