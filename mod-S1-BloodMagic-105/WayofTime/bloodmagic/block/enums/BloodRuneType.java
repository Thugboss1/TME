// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum BloodRuneType implements IStringSerializable
{
    BLANK, 
    SPEED, 
    EFFICIENCY, 
    SACRIFICE, 
    SELF_SACRIFICE, 
    DISPLACEMENT, 
    CAPACITY, 
    AUGMENTED_CAPACITY, 
    ORB, 
    ACCELERATION, 
    CHARGING;
    
    @Override
    public String toString() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public String func_176610_l() {
        return this.toString();
    }
}
