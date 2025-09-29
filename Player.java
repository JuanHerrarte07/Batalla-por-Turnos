/*
Autor: Juan Jose Herrarte
Curso: CC2008 – Programación Orientada a Objetos (UVG, Semestre II 2025)
Proyecto: Batalla por Turnos
Fecha: 2025-09-28
Última edición: 2025-09-28
*/
import java.util.*;

public class Player extends Character {
    private String role;
    private List<Item> items;

    public Player(String name, String role, int maxHp, int attack, List<Item> items) {
        super(name, maxHp, attack);
        this.role = role;
        this.items = new ArrayList<>();
        if (items != null) this.items.addAll(items);
    }

    public boolean useItem(Item item, List<Character> targets) {
        if (item == null) return false;
        int idx = items.indexOf(item);
        if (idx < 0) return false;
        item.apply(this, targets);
        items.remove(idx);
        return true;
    }

    public String getRole() { return role; }
    public List<Item> getItems() { return Collections.unmodifiableList(items); }
    public void addItem(Item it) { if (it != null) items.add(it); }
}
