// 
// Decompiled by Procyon v0.6.0
// 

package forestry.greenhouse.blocks;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum BlockGreenhouseType implements IStringSerializable
{
    PLAIN, 
    BORDER, 
    BORDER_CENTER(true), 
    GEARBOX, 
    CONTROL, 
    SCREEN(true);
    
    public static final BlockGreenhouseType[] VALUES;
    public final boolean twoLayers;
    
    private BlockGreenhouseType(final boolean twoLayers) {
        this.twoLayers = twoLayers;
    }
    
    private BlockGreenhouseType() {
        this(false);
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    static {
        VALUES = values();
    }
}
