// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import binnie.core.util.I18N;

public enum EnumTubeMaterial
{
    COPPER(14923662, "copper"), 
    TIN(14806772, "tin"), 
    BRONZE(14533238, "bronze"), 
    IRON(14211288, "iron");
    
    public static final EnumTubeMaterial[] VALUES;
    private final int color;
    private final String uid;
    
    private EnumTubeMaterial(final int color, final String uid) {
        this.color = color;
        this.uid = uid;
    }
    
    public static EnumTubeMaterial get(final int meta) {
        return EnumTubeMaterial.VALUES[meta % EnumTubeMaterial.VALUES.length];
    }
    
    public String getUid() {
        return this.uid;
    }
    
    public int getColor() {
        return this.color;
    }
    
    public String getDisplayName() {
        return I18N.localise("botany.tube.material." + this.uid + ".name");
    }
    
    static {
        VALUES = values();
    }
}
