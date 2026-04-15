// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.shared.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import slimeknights.mantle.block.EnumBlock;

public class BlockFirewood extends EnumBlock<FirewoodType>
{
    public static final PropertyEnum<FirewoodType> TYPE;
    
    public BlockFirewood() {
        super(Material.field_151575_d, (PropertyEnum)BlockFirewood.TYPE, (Class)FirewoodType.class);
        this.func_149711_c(2.0f);
        this.func_149752_b(7.0f);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabGeneral);
        this.func_149715_a(0.5f);
        this.func_149672_a(SoundType.field_185848_a);
        this.setHarvestLevel("axe", -1);
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)FirewoodType.class);
    }
    
    public enum FirewoodType implements IStringSerializable, EnumBlock.IEnumMeta
    {
        LAVAWOOD, 
        FIREWOOD;
        
        public final int meta;
        
        private FirewoodType() {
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
