// Gauss Prime

import com.sun.tools.javac.comp.Check;

class GaussPrime {
        // Initial stats at rank 30 (class variables)
        int health = 185;
        int shields = 550;
        int armour = 185;
        int energy = 100;
        double sprintSpeed = 1.5;
        String name = "Gauss Prime";
        boolean machRush = true;
        boolean kineticPlating = true;
        boolean thermalSunder = true;
        boolean redline = true;
        boolean hasNourish = false;

        // Gauss Abilities (class methods)
        private void useMachRush() { // Ability 1
                if (energy >= 25) {
                        System.out.println("Ability cast: Mach Rush");
                        energy -= 25;
                } else {
                        System.out.println("Not enough energy");
                }
        }

        private void useKineticPlating() { // Ability 2
                if (energy >= 50) {
                        System.out.println("Ability cast: Kinetic Plating");
                        energy -= 50;
                } else {
                        System.out.println("Not enough energy");
                }
        }

        private void useThermalSunder() { // Ability 3
                if (energy >= 50) {
                        System.out.println("Ability cast: Thermal Sunder");
                        energy -= 50;
                } else {
                        System.out.println("Not enough energy");
                }
        }

        private void useRedline() { // Ability 4
                if (energy >= 100) {
                        System.out.println("Ability cast: Redline");
                        energy -= 100;
                } else {
                        System.out.println("Not enough energy");
                }
        }

        // Damage system
        // ENTITIES:
        // - Warframe (Gauss Prime - has health, shields, armour, energy, sprint speed)
        // - Damage (has an amount)

        // RULES:
        // - Damage hits shields first
        // - Shields don't reduce damage
        // - Armour reduces damage to health
        // - Health cannot go below 0

        public void takeDamage(double incomingDamage) {
                // Apply shield mitigation first
                // If shield > 0, then shieldDamage (which is influenced when incomingDamage inflicts shields) depletes
                // Hierarchy: incomingDamage > shieldDamage > shields
                if (shields > 0) {
                        double shieldDamage = Math.min(s:hields, incomingDamage);
                        shields -= shieldDamage;
                        incomingDamage -= shieldDamage;

                        // If there's remaining damage after shields are depleted
                        if (incomingDamage > 0 && health > 0) {
                                // Calculate armour reduction
                                // Formula: Damage reduction = Armour / (Armour + 300)
                                double damageReduction = (double)armour / (armour + 300);
                                double reducedDamage = incomingDamage * (1 - damageReduction);

                                //Apply the reducted damage to health
                                health -= reducedDamage;

                                // Check if health is less than 0
                                // If so, set health to 0
                                if (health < 0) {
                                        health = 0;
                                }
                        }
                } else {
                        // If no shields are left, apply damage directly to health with armour damageReduction
                        double damageReduction =  (double)armour / (armour + 300);
                        double reducedDamage = incomingDamage * (1 - damageReduction);

                        health -= reducedDamage;

                        // Check if health < 0
                        // If so, set health to 0
                        if (health < 0) {
                                health = 0;
                        }
                }

                System.out.println("Took damage! Remaining - Health: " + health + ", Shields: " + shields);
        }

        // Method to heal and restore shields
        public void heal(int healingAmount) {
                health += healingAmount;
                System.out.println("Current health: " + health);
        }

        public void restoreShields(int shieldRestoreAmount) {
                shields += shieldRestoreAmount;
                sysout("Current shields: " + shields);
        }

        // Current build. This category analyses the current equiped mods, and how their
        // atributes influence the base stats of the frame.
        // Config A: Deathrash
        public void configA() {
        }
}
