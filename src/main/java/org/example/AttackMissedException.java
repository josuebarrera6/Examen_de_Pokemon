package org.example.exceptions;

/**
 * Excepción lanzada cuando un ataque falla debido a su precisión
 */
public class AttackMissedException extends Exception {
    private String attackName;
    private double accuracy;

    public AttackMissedException(String message) {
        super(message);
    }

    public AttackMissedException(String attackName, double accuracy) {
        super(String.format("¡%s falló! (Precisión: %.0f%%)", attackName, accuracy * 100));
        this.attackName = attackName;
        this.accuracy = accuracy;
    }

    public String getAttackName() {
        return attackName;
    }

    public double getAccuracy() {
        return accuracy;
    }
}