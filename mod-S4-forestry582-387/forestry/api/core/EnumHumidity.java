// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

public enum EnumHumidity
{
    ARID("Arid", 11194587), 
    NORMAL("Normal", 4946943), 
    DAMP("Damp", 7231155);
    
    public static final EnumHumidity[] VALUES;
    public final String name;
    public final int color;
    
    private EnumHumidity(final String name, final int color) {
        this.name = name;
        this.color = color;
    }
    
    public String getName() {
        return this.name;
    }
    
    public static EnumHumidity getFromValue(final float rawHumidity) {
        if (rawHumidity > 0.85f) {
            return EnumHumidity.DAMP;
        }
        if (rawHumidity >= 0.3f) {
            return EnumHumidity.NORMAL;
        }
        return EnumHumidity.ARID;
    }
    
    static {
        VALUES = values();
    }
}
