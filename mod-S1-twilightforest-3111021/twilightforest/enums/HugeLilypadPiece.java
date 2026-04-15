// 
// Decompiled by Procyon v0.6.0
// 

package twilightforest.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum HugeLilypadPiece implements IStringSerializable
{
    NW, 
    NE, 
    SE, 
    SW;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
