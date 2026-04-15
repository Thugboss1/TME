// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.gadgets.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import slimeknights.mantle.block.EnumBlock;

public class BlockDriedClay extends EnumBlock<DriedClayType>
{
    public static final PropertyEnum<DriedClayType> TYPE;
    
    public BlockDriedClay() {
        super(Material.field_151576_e, (PropertyEnum)BlockDriedClay.TYPE, (Class)DriedClayType.class);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabGadgets);
        this.func_149711_c(1.5f);
        this.func_149752_b(20.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)DriedClayType.class);
    }
    
    public enum DriedClayType implements IStringSerializable, EnumBlock.IEnumMeta
    {
        CLAY, 
        BRICK;
        
        public final int meta;
        
        private DriedClayType() {
            this.meta = this.ordinal();
        }
        
        public String func_176610_l() {
            return this.toString().toLowerCase(Locale.US);
        }
        
        public int getMeta() {
            return this.meta;
        }
    }
}
