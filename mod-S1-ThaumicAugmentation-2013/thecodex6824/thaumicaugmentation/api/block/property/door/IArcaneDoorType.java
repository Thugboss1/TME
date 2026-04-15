// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property.door;

import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.PropertyEnum;

@Deprecated
public interface IArcaneDoorType
{
    public static final PropertyEnum<ArcaneDoorType> TYPE = PropertyEnum.func_177709_a("ta_doortype", (Class)ArcaneDoorType.class);
    
    public enum ArcaneDoorType implements IStringSerializable
    {
        WOOD, 
        METAL;
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
    }
}
