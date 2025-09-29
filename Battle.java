/*
Autor: Juan Jose Herrarte
Curso: CC2008 – Programación Orientada a Objetos (UVG, Semestre II 2025)
Proyecto: Batalla por Turnos
Fecha: 2025-09-28
Última edición: 2025-09-28
*/
import java.util.*;

public class Battle {
    private Player player;
    private List<Enemy> enemies;
    private Deque<String> log;
    private Random rng;

    public Battle(Player player, List<Enemy> enemies) {
        this.player = player;
        this.enemies = new ArrayList<>();
        if (enemies != null) this.enemies.addAll(enemies);
        this.log = new ArrayDeque<>();
        this.rng = new Random();
    }

    public void start() {
        while (!isOver()) {
            if (player.isAlive()) {
                Enemy target = firstAliveEnemy();
                if (target != null) {
                    boolean used = false;
                    if (player.getHp() <= player.getMaxHp() / 3 && !player.getItems().isEmpty()) {
                        Item it = player.getItems().get(0);
                        List<Character> targets = new ArrayList<>();
                        targets.add(player);
                        used = player.useItem(it, targets);
                        if (used) pushLog(player.getName() + " usa " + it.getName());
                    }
                    if (!used) {
                        player.basicAttack(target);
                        pushLog(player.getName() + " ataca a " + target.getName() + " (" + target.getHp() + "/" + target.getMaxHp() + ")");
                    }
                }
            }
            for (Enemy e : enemies) {
                if (!player.isAlive()) break;
                if (e.isAlive()) {
                    if (e.isBoss() && rng.nextDouble() < 0.4) {
                        List<Character> ts = Arrays.asList(player);
                        e.special(ts);
                        pushLog(e.getName() + " usa especial sobre " + player.getName() + " (" + player.getHp() + "/" + player.getMaxHp() + ")");
                    } else {
                        e.basicAttack(player);
                        pushLog(e.getName() + " ataca a " + player.getName() + " (" + player.getHp() + "/" + player.getMaxHp() + ")");
                    }
                }
            }
        }
        if (player.isAlive()) pushLog("Victoria");
        else pushLog("Derrota");
    }

    public boolean isOver() {
        if (!player.isAlive()) return true;
        for (Enemy e : enemies) if (e.isAlive()) return false;
        return true;
    }

    public void pushLog(String msg) {
        log.addFirst(msg);
        while (log.size() > 3) log.removeLast();
    }

    public List<String> recent() {
        return new ArrayList<>(log);
    }

    private Enemy firstAliveEnemy() {
        for (Enemy e : enemies) if (e.isAlive()) return e;
        return null;
    }

    public Player getPlayer() { return player; }
    public List<Enemy> getEnemies() { return Collections.unmodifiableList(enemies); }
}
