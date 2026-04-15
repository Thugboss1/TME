// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum EnumSlate implements IStringSerializable
{
    BLANK, 
    REINFORCED, 
    IMBUED, 
    DEMONIC, 
    ETHEREAL;
    
    @Override
    public String toString() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public String func_176610_l() {
        return this.toString();
    }
}
