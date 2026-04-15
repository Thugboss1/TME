// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.PropertyEnum;

public interface IArcaneTerraformerHalf
{
    public static final PropertyEnum<ArcaneTerraformerHalf> TERRAFORMER_HALF = PropertyEnum.func_177709_a("ta_terraformer_half", (Class)ArcaneTerraformerHalf.class);
    
    public enum ArcaneTerraformerHalf implements IStringSerializable
    {
        UPPER, 
        LOWER;
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
    }
}
