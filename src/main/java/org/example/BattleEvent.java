package org.example.models;

import java.time.LocalDateTime;

/**
 * Clase que representa un evento durante la batalla
 * Se usa para el log y las estadísticas finales
 */
public class BattleEvent {
    private String actor; // "Jugador" o "CPU"
    private String action; // Descripción de la acción
    private String attackName;
    private int damage;
    private boolean isMiss;
    private LocalDateTime timestamp;
    private String targetPokemon;
    private int remainingHP;

    // Constructor para ataque exitoso
    public BattleEvent(String actor, String attackName, int damage, String targetPokemon, int remainingHP) {
        this.actor = actor;
        this.attackName = attackName;
        this.damage = damage;
        this.isMiss = false;
        this.targetPokemon = targetPokemon;
        this.remainingHP = remainingHP;
        this.timestamp = LocalDateTime.now();
        this.action = String.format("%s usó %s causando %d de daño a %s",
                actor, attackName, damage, targetPokemon);
    }

    // Constructor para ataque fallido
    public BattleEvent(String actor, String attackName, String targetPokemon) {
        this.actor = actor;
        this.attackName = attackName;
        this.damage = 0;
        this.isMiss = true;
        this.targetPokemon = targetPokemon;
        this.timestamp = LocalDateTime.now();
        this.action = String.format("%s usó %s pero falló", actor, attackName);
    }

    // Constructor genérico
    public BattleEvent(String actor, String action) {
        this.actor = actor;
        this.action = action;
        this.damage = 0;
        this.isMiss = false;
        this.timestamp = LocalDateTime.now();
    }

    // Getters
    public String getActor() {
        return actor;
    }

    public String getAction() {
        return action;
    }

    public String getAttackName() {
        return attackName;
    }

    public int getDamage() {
        return damage;
    }

    public boolean isMiss() {
        return isMiss;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getTargetPokemon() {
        return targetPokemon;
    }

    public int getRemainingHP() {
        return remainingHP;
    }

    @Override
    public String toString() {
        if (isMiss) {
            return String.format("[%s] %s usó %s pero falló!", actor, actor, attackName);
        } else if (damage > 0) {
            return String.format("[%s] %s usó %s: %d daño (HP restante de %s: %d)",
                    actor, actor, attackName, damage, targetPokemon, remainingHP);
        } else {
            return String.format("[%s] %s", actor, action);
        }
    }
}