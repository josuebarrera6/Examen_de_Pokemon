package org.example;

import org.example.interfaces.DamageRule;
import org.example.exceptions.AttackMissedException;

/**
 * Clase que representa un ataque de Pokémon con sistema de precisión y reglas de daño
 */
public class Attack {
    private String name;
    private int baseDamage;
    private double accuracy; // Precisión del ataque (0.0 a 1.0)
    private String type; // Tipo del ataque (Fuego, Agua, Planta, Eléctrico, Normal)
    private DamageRule damageRule; // Regla lambda para calcular el daño final

    /**
     * Constructor completo para crear un ataque
     */
    public Attack(String name, int baseDamage, double accuracy, String type, DamageRule damageRule) {
        this.name = name;
        this.baseDamage = baseDamage;
        this.accuracy = accuracy;
        this.type = type;
        this.damageRule = damageRule;
    }

    /**
     * Constructor simplificado sin regla de daño personalizada
     * Usa una regla por defecto que solo retorna el daño base
     */
    public Attack(String name, int baseDamage, double accuracy, String type) {
        this(name, baseDamage, accuracy, type, (base, attType, defType) -> base);
    }

    /**
     * Calcula el daño del ataque considerando tipos y precisión
     * @param attacker Pokémon que realiza el ataque
     * @param defender Pokémon que recibe el ataque
     * @return Daño calculado
     * @throws AttackMissedException si el ataque falla por precisión
     */
    public int calculateDamage(Pokemon attacker, Pokemon defender) throws AttackMissedException {
        // Verificar si el ataque acierta basado en la precisión
        if (Math.random() > accuracy) {
            throw new AttackMissedException(name + " falló!");
        }

        // Si no hay regla de daño definida, usar daño base
        if (damageRule == null) {
            return baseDamage;
        }

        // Aplicar la regla de daño (lambda) considerando tipos
        int finalDamage = damageRule.calculate(baseDamage, attacker.getType(), defender.getType());

        // Asegurar que el daño no sea negativo
        return Math.max(0, finalDamage);
    }

    /**
     * Verifica si este ataque tiene ventaja de tipo contra el defensor
     */
    public boolean hasTypeAdvantage(String defenderType) {
        // Ventajas de tipo según Pokémon
        if (type.equals("Fuego") && defenderType.equals("Planta")) return true;
        if (type.equals("Agua") && defenderType.equals("Fuego")) return true;
        if (type.equals("Planta") && defenderType.equals("Agua")) return true;
        if (type.equals("Eléctrico") && defenderType.equals("Agua")) return true;
        return false;
    }

    /**
     * Verifica si este ataque tiene desventaja de tipo contra el defensor
     */
    public boolean hasTypeDisadvantage(String defenderType) {
        // Desventajas de tipo según Pokémon
        if (type.equals("Fuego") && defenderType.equals("Agua")) return true;
        if (type.equals("Agua") && defenderType.equals("Planta")) return true;
        if (type.equals("Planta") && defenderType.equals("Fuego")) return true;
        if (type.equals("Eléctrico") && defenderType.equals("Planta")) return true;
        return false;
    }

    /**
     * Crea una copia del ataque (útil para evitar modificaciones no deseadas)
     */
    public Attack copy() {
        return new Attack(name, baseDamage, accuracy, type, damageRule);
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

    public int getBaseDamage() {
        return baseDamage;
    }

    public void setBaseDamage(int baseDamage) {
        if (baseDamage >= 0) {
            this.baseDamage = baseDamage;
        }
    }

    public double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(double accuracy) {
        // Asegurar que la precisión esté entre 0 y 1
        this.accuracy = Math.max(0.0, Math.min(1.0, accuracy));
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public DamageRule getDamageRule() {
        return damageRule;
    }

    public void setDamageRule(DamageRule damageRule) {
        this.damageRule = damageRule;
    }

    @Override
    public String toString() {
        return String.format("%s [Tipo: %s, Daño: %d, Precisión: %.0f%%]",
                name, type, baseDamage, accuracy * 100);
    }

    /**
     * Método estático para crear ataques comunes rápidamente
     */
    public static class AttackFactory {

        // Ataques básicos comunes para todos los Pokémon
        public static Attack createTackle() {
            return new Attack("Placaje", 25, 0.95, "Normal");
        }

        public static Attack createScratch() {
            return new Attack("Arañazo", 20, 0.95, "Normal");
        }

        public static Attack createGrowl() {
            return new Attack("Gruñido", 0, 1.0, "Normal");
        }

        // Ataques específicos de tipo con reglas de daño
        public static Attack createEmber() {
            return new Attack("Ascuas", 35, 0.85, "Fuego",
                    (base, attType, defType) -> {
                        if (defType.equals("Planta")) return (int)(base * 1.5); // Super efectivo
                        if (defType.equals("Agua")) return (int)(base * 0.5);   // Poco efectivo
                        if (defType.equals("Fuego")) return (int)(base * 0.5);  // Poco efectivo
                        return base;
                    });
        }

        public static Attack createWaterGun() {
            return new Attack("Pistola de Agua", 35, 0.85, "Agua",
                    (base, attType, defType) -> {
                        if (defType.equals("Fuego")) return (int)(base * 1.5);  // Super efectivo
                        if (defType.equals("Planta")) return (int)(base * 0.5); // Poco efectivo
                        if (defType.equals("Agua")) return (int)(base * 0.5);   // Poco efectivo
                        return base;
                    });
        }

        public static Attack createVineWhip() {
            return new Attack("Látigo Cepa", 35, 0.85, "Planta",
                    (base, attType, defType) -> {
                        if (defType.equals("Agua")) return (int)(base * 1.5);   // Super efectivo
                        if (defType.equals("Fuego")) return (int)(base * 0.5);  // Poco efectivo
                        if (defType.equals("Planta")) return (int)(base * 0.5); // Poco efectivo
                        return base;
                    });
        }

        public static Attack createThunderShock() {
            return new Attack("Impactrueno", 35, 0.85, "Eléctrico",
                    (base, attType, defType) -> {
                        if (defType.equals("Agua")) return (int)(base * 1.5);      // Super efectivo
                        if (defType.equals("Planta")) return (int)(base * 0.5);    // Poco efectivo
                        if (defType.equals("Eléctrico")) return (int)(base * 0.5); // Poco efectivo
                        return base;
                    });
        }

        // Ataques más poderosos pero menos precisos
        public static Attack createFireBlast() {
            return new Attack("Llamarada", 55, 0.70, "Fuego",
                    (base, attType, defType) -> {
                        if (defType.equals("Planta")) return (int)(base * 1.5);
                        if (defType.equals("Agua")) return (int)(base * 0.5);
                        if (defType.equals("Fuego")) return (int)(base * 0.5);
                        return base;
                    });
        }

        public static Attack createHydroPump() {
            return new Attack("Hidrobomba", 55, 0.70, "Agua",
                    (base, attType, defType) -> {
                        if (defType.equals("Fuego")) return (int)(base * 1.5);
                        if (defType.equals("Planta")) return (int)(base * 0.5);
                        if (defType.equals("Agua")) return (int)(base * 0.5);
                        return base;
                    });
        }

        public static Attack createSolarBeam() {
            return new Attack("Rayo Solar", 55, 0.70, "Planta",
                    (base, attType, defType) -> {
                        if (defType.equals("Agua")) return (int)(base * 1.5);
                        if (defType.equals("Fuego")) return (int)(base * 0.5);
                        if (defType.equals("Planta")) return (int)(base * 0.5);
                        return base;
                    });
        }

        public static Attack createThunder() {
            return new Attack("Trueno", 55, 0.70, "Eléctrico",
                    (base, attType, defType) -> {
                        if (defType.equals("Agua")) return (int)(base * 1.5);
                        if (defType.equals("Planta")) return (int)(base * 0.5);
                        if (defType.equals("Eléctrico")) return (int)(base * 0.5);
                        return base;
                    });
        }
    }
}