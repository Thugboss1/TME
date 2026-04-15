// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.shared.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import slimeknights.mantle.block.EnumBlock;

public class BlockOre extends EnumBlock<OreTypes>
{
    public static final PropertyEnum<OreTypes> TYPE;
    
    public BlockOre() {
        this(Material.field_151576_e);
    }
    
    public BlockOre(final Material material) {
        super(material, (PropertyEnum)BlockOre.TYPE, (Class)OreTypes.class);
        this.func_149711_c(10.0f);
        this.setHarvestLevel("pickaxe", 4);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabWorld);
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT_MIPPED;
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)OreTypes.class);
    }
    
    public enum OreTypes implements IStringSerializable, EnumBlock.IEnumMeta
    {
        COBALT, 
        ARDITE;
        
        public final int meta;
        
        private OreTypes() {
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
