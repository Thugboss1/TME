// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.gadgets.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import slimeknights.mantle.block.EnumBlock;

public class BlockBrownstone extends EnumBlock<BrownstoneType>
{
    public static final PropertyEnum<BrownstoneType> TYPE;
    
    public BlockBrownstone() {
        super(Material.field_151576_e, (PropertyEnum)BlockBrownstone.TYPE, (Class)BrownstoneType.class);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabGadgets);
        this.func_149711_c(3.0f);
        this.func_149752_b(20.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public void func_176199_a(final World worldIn, final BlockPos pos, final Entity entity) {
        if (entity.func_70090_H()) {
            entity.field_70159_w *= 1.2;
            entity.field_70179_y *= 1.2;
        }
        else {
            entity.field_70159_w *= 1.25;
            entity.field_70179_y *= 1.25;
        }
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)BrownstoneType.class);
    }
    
    public enum BrownstoneType implements IStringSerializable, EnumBlock.IEnumMeta
    {
        SMOOTH, 
        ROUGH, 
        PAVER, 
        BRICK, 
        BRICK_CRACKED, 
        BRICK_FANCY, 
        BRICK_SQUARE, 
        ROAD, 
        CREEPER, 
        BRICK_TRIANGLE, 
        BRICK_SMALL, 
        TILE;
        
        public final int meta;
        
        private BrownstoneType() {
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
