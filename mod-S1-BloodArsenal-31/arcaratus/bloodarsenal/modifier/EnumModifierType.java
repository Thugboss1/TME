// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier;

public enum EnumModifierType
{
    HEAD(3), 
    CORE(2), 
    HANDLE(2), 
    ABILITY(1);
    
    private final int max;
    
    private EnumModifierType(final int max) {
        this.max = max;
    }
    
    public int getMax() {
        return this.max;
    }
}
