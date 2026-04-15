// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api;

public enum EnumStrength
{
    NONE(0), 
    WEAK(1), 
    MEDIUM(2), 
    STRONG(3);
    
    final int strength;
    
    public static EnumStrength getFromStrenght(final int strength) {
        for (final EnumStrength s : values()) {
            if (s.strength == strength) {
                return s;
            }
        }
        return EnumStrength.NONE;
    }
    
    private EnumStrength(final int strength) {
        this.strength = strength;
    }
    
    public int getStrength() {
        return this.strength;
    }
    
    public boolean isStrongerThan(final EnumStrength compare) {
        return this.strength > compare.strength;
    }
}
