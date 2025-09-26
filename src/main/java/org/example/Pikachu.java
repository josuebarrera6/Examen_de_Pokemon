package org.example;

public class Pikachu extends Pokemon {
    public Pikachu() {
        super("Pikachu", 100, "Eléctrico");
        initializeAttacks();
    }

    @Override
    public void initializeAttacks() {
        // Ataques básicos
        addAttack(Attack.AttackFactory.createScratch());
        addAttack(Attack.AttackFactory.createTackle());

        // Ataques únicos eléctricos
        addAttack(Attack.AttackFactory.createThunderShock());
        addAttack(Attack.AttackFactory.createThunder());
    }
}