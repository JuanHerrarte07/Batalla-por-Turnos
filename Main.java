/*
Autor: Juan Jose Herrarte
Curso: CC2008 – Programación Orientada a Objetos (UVG, Semestre II 2025)
Proyecto: Batalla por Turnos
Fecha: 2025-09-28
Última edición: 2025-09-28
*/
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Item> starter = new ArrayList<>();
        starter.add(new Item("Poción", 15, 0));
        starter.add(new Item("Impulso", 0, 2));
        Player player = new Player("Héroe", "Guerrero", 50, 8, starter);

        Random rng = new Random();
        int n = 1 + rng.nextInt(3);
        List<Enemy> foes = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            boolean boss = rng.nextDouble() < 0.33 && i == 0;
            int hp = boss ? 40 : 25;
            int atk = boss ? 9 : 6;
            foes.add(new Enemy(boss ? "Jefe" : "Enemigo" + (i + 1), "Bestia", boss, hp, atk));
        }

        Battle battle = new Battle(player, foes);
        battle.start();

        System.out.println("Resumen (últimas 3 acciones):");
        for (String s : battle.recent()) System.out.println("- " + s);
        System.out.println("Estado final: " + (player.isAlive() ? "Jugador vivo" : "Jugador derrotado"));
        System.out.println("HP Jugador: " + player.getHp() + "/" + player.getMaxHp());
        for (Enemy e : foes) System.out.println(e.getName() + " HP: " + e.getHp() + "/" + e.getMaxHp());
    }
}
