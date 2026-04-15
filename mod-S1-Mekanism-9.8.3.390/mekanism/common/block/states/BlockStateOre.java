// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.states;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.BlockOre;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockStateContainer;

public class BlockStateOre extends BlockStateContainer
{
    public static final PropertyEnum<EnumOreType> typeProperty;
    
    public BlockStateOre(final BlockOre block) {
        super((Block)block, new IProperty[] { (IProperty)BlockStateOre.typeProperty });
    }
    
    static {
        typeProperty = PropertyEnum.func_177709_a("type", (Class)EnumOreType.class);
    }
    
    public enum EnumOreType implements IStringSerializable
    {
        OSMIUM, 
        COPPER, 
        TIN;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }
}
