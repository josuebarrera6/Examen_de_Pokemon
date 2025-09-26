package org.example;

public class Charmander extends Pokemon {
    public Charmander() {
        super("Charmander", 100, "Fuego");
        initializeAttacks();
    }

    @Override
    public void initializeAttacks() {
        // Ataques básicos
        addAttack(Attack.AttackFactory.createScratch());
        addAttack(Attack.AttackFactory.createTackle());

        // Ataques únicos de fuego
        addAttack(Attack.AttackFactory.createEmber());
        addAttack(Attack.AttackFactory.createFireBlast());
    }
}