package org.example;

public class Squirtle extends Pokemon {
    public Squirtle() {
        super("Squirtle", 100, "Agua");
        initializeAttacks();
    }

    @Override
    public void initializeAttacks() {
        // Ataques básicos
        addAttack(Attack.AttackFactory.createScratch());
        addAttack(Attack.AttackFactory.createTackle());

        // Ataques únicos de agua
        addAttack(Attack.AttackFactory.createWaterGun());
        addAttack(Attack.AttackFactory.createSolarBeam());
    }
}