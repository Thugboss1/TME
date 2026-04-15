// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.block;

import java.util.Locale;
import slimeknights.mantle.block.EnumBlock;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;

public class BlockSeared extends BlockEnumSmeltery<SearedType>
{
    public static final PropertyEnum<SearedType> TYPE;
    
    public BlockSeared() {
        super(Material.field_151576_e, BlockSeared.TYPE, SearedType.class);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabSmeltery);
        this.func_149711_c(3.0f);
        this.func_149752_b(20.0f);
        this.func_149672_a(SoundType.field_185852_e);
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)SearedType.class);
    }
    
    public enum SearedType implements IStringSerializable, EnumBlock.IEnumMeta
    {
        STONE, 
        COBBLE, 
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
        
        private SearedType() {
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
