package org.example;

public class Bulbasaur extends Pokemon {
    public Bulbasaur() {
        super("Bulbasaur", 100, "Planta");
        initializeAttacks();
    }

    @Override
    public void initializeAttacks() {
        // Ataques básicos
        addAttack(Attack.AttackFactory.createScratch());
        addAttack(Attack.AttackFactory.createTackle());

        // Ataques únicos de planta
        addAttack(Attack.AttackFactory.createVineWhip());
        addAttack(Attack.AttackFactory.createTackle());
    }
}