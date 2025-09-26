package org.example.interfaces;

/**
 * Interfaz funcional para definir reglas de cálculo de daño
 * Permite usar expresiones lambda para crear diferentes fórmulas de daño
 */
@FunctionalInterface
public interface DamageRule {
    /**
     * Calcula el daño final basado en el tipo del atacante y defensor
     * @param baseDamage Daño base del ataque
     * @param attackerType Tipo del Pokémon atacante
     * @param defenderType Tipo del Pokémon defensor
     * @return Daño final calculado
     */
    int calculate(int baseDamage, String attackerType, String defenderType);
}