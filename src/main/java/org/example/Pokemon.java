package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase abstracta que representa un Pokémon
 * Define las propiedades y comportamientos básicos que todos los Pokémon deben tener
 */
public abstract class Pokemon {
    private String name;
    private int maxHP;
    private int currentHP;
    private String type; // "Fuego", "Agua", "Planta", "Eléctrico"
    private List<Attack> attacks;

    /**
     * Constructor para crear un Pokémon
     * @param name Nombre del Pokémon
     * @param maxHP Puntos de vida máximos
     * @param type Tipo elemental del Pokémon
     */
    public Pokemon(String name, int maxHP, String type) {
        this.name = name;
        this.maxHP = maxHP;
        this.currentHP = maxHP;
        this.type = type;
        this.attacks = new ArrayList<>();
    }

    /**
     * Método abstracto que las subclases deben implementar
     * para inicializar los ataques específicos de cada Pokémon
     */
    public abstract void initializeAttacks();

    /**
     * Método para recibir daño
     * @param damage Cantidad de daño a recibir
     */
    public void receiveDamage(int damage) {
        this.currentHP = Math.max(0, this.currentHP - damage);
    }

    /**
     * Verifica si el Pokémon sigue con vida
     * @return true si tiene HP > 0, false si está debilitado
     */
    public boolean isAlive() {
        return currentHP > 0;
    }

    /**
     * Cura al Pokémon una cantidad específica
     * @param amount Cantidad de HP a curar
     */
    public void heal(int amount) {
        this.currentHP = Math.min(maxHP, this.currentHP + amount);
    }

    /**
     * Restaura completamente los HP del Pokémon
     */
    public void fullHeal() {
        this.currentHP = this.maxHP;
    }

    /**
     * Calcula el porcentaje de HP restante
     * @return Porcentaje de HP (0-100)
     */
    public double getHPPercentage() {
        return (currentHP * 100.0) / maxHP;
    }

    /**
     * Obtiene el estado de salud del Pokémon como texto
     * @return String describiendo el estado de salud
     */
    public String getHealthStatus() {
        double percentage = getHPPercentage();
        if (percentage > 75) return "Saludable";
        if (percentage > 50) return "Herido";
        if (percentage > 25) return "Malherido";
        if (percentage > 0) return "Crítico";
        return "Debilitado";
    }

    /**
     * Agrega un ataque a la lista de ataques del Pokémon
     * @param attack Ataque a agregar
     */
    public void addAttack(Attack attack) {
        if (attacks.size() < 4) { // Los Pokémon solo pueden tener máximo 4 ataques
            attacks.add(attack);
        }
    }

    /**
     * Obtiene un ataque por su índice
     * @param index Índice del ataque (0-3)
     * @return El ataque en la posición especificada
     */
    public Attack getAttack(int index) {
        if (index >= 0 && index < attacks.size()) {
            return attacks.get(index);
        }
        return null;
    }

    /**
     * Busca un ataque por su nombre
     * @param name Nombre del ataque a buscar
     * @return El ataque si se encuentra, null si no
     */
    public Attack getAttackByName(String name) {
        return attacks.stream()
                .filter(attack -> attack.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    /**
     * Muestra la barra de HP del Pokémon
     * @return String representando visualmente los HP
     */
    public String getHPBar() {
        int barLength = 20;
        int filledBars = (int) ((currentHP * barLength) / maxHP);
        StringBuilder bar = new StringBuilder("[");

        for (int i = 0; i < barLength; i++) {
            if (i < filledBars) {
                bar.append("█");
            } else {
                bar.append("░");
            }
        }

        bar.append("] ");
        bar.append(String.format("%d/%d HP", currentHP, maxHP));
        return bar.toString();
    }

    // Getters y Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public int getMaxHP() {
        return maxHP;
    }

    public void setMaxHP(int maxHP) {
        if (maxHP > 0) {
            this.maxHP = maxHP;
        }
    }

    public int getCurrentHP() {
        return currentHP;
    }

    public void setCurrentHP(int currentHP) {
        this.currentHP = Math.max(0, Math.min(maxHP, currentHP));
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Attack> getAttacks() {
        return new ArrayList<>(attacks); // Retorna una copia para evitar modificaciones externas
    }

    public void setAttacks(List<Attack> attacks) {
        this.attacks = new ArrayList<>(attacks);
    }

    @Override
    public String toString() {
        return String.format("%s [Tipo: %s, HP: %d/%d, Estado: %s]",
                name, type, currentHP, maxHP, getHealthStatus());
    }

    /**
     * Muestra información detallada del Pokémon
     */
    public void displayInfo() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║ " + String.format("%-38s", name.toUpperCase()) + " ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ Tipo: " + String.format("%-32s", type) + " ║");
        System.out.println("║ HP: " + getHPBar() + String.format("%7s", "") + "║");
        System.out.println("║ Estado: " + String.format("%-30s", getHealthStatus()) + " ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ ATAQUES:                               ║");
        for (int i = 0; i < attacks.size(); i++) {
            Attack attack = attacks.get(i);
            String attackInfo = String.format("%d. %s", i + 1, attack.toString());
            System.out.println("║ " + String.format("%-38s", attackInfo.substring(0, Math.min(38, attackInfo.length()))) + " ║");
        }
        System.out.println("╚════════════════════════════════════════╝");
    }
}