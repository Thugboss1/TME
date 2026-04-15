// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property.door;

import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.PropertyEnum;

public interface IArcaneDoorHalf
{
    public static final PropertyEnum<ArcaneDoorHalf> DOOR_HALF = PropertyEnum.func_177709_a("ta_door_half", (Class)ArcaneDoorHalf.class);
    
    public enum ArcaneDoorHalf implements IStringSerializable
    {
        UPPER, 
        LOWER;
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
    }
}
