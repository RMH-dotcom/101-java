// This script establishes the polarity of a mod.
// "Polarity" determines which mods can be installed on a particular item with reduced cost.

package codex.mods.enums;

public enum Polarity {
        MADURAI, // V (Damage, Powers)
        VAZARIN, // D (Defensive, Health, Armour)
        NARAMON, // — (Utility, Miscellaneous)
        ZENURIK, // = (Warframe Augmentation)
        UNAIRU, // R (Melee Stance)
        PENJAGA, // Y (Companion Abilities)
        UMBRA, // U (Anti-Sentient)
        ANY, // O (Universal polarity)

        DRAIN // This determines the amount of capacity points a mod consumes when installed.
}
