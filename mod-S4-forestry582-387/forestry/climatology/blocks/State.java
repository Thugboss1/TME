// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.blocks;

import java.util.Locale;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.IStringSerializable;

public enum State implements IStringSerializable
{
    ON, 
    OFF;
    
    public static final PropertyEnum<State> PROPERTY;
    
    public static State fromBool(final boolean value) {
        return value ? State.ON : State.OFF;
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    static {
        PROPERTY = PropertyEnum.func_177709_a("state", (Class)State.class);
    }
}
