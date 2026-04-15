// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.shared.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import net.minecraftforge.fluids.Fluid;
import slimeknights.tconstruct.TinkerIntegration;
import slimeknights.tconstruct.shared.TinkerFluids;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import slimeknights.mantle.block.EnumBlock;

public class BlockMetal extends EnumBlock<MetalTypes>
{
    public static final PropertyEnum<MetalTypes> TYPE;
    
    public BlockMetal() {
        super(Material.field_151573_f, (PropertyEnum)BlockMetal.TYPE, (Class)MetalTypes.class);
        this.func_149711_c(5.0f);
        this.setHarvestLevel("pickaxe", -1);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabGeneral);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final MetalTypes type : MetalTypes.values()) {
            if (type != MetalTypes.ALUBRASS || TinkerIntegration.isIntegrated(TinkerFluids.alubrass)) {
                list.add((Object)new ItemStack((Block)this, 1, type.getMeta()));
            }
        }
    }
    
    public boolean isBeaconBase(final IBlockAccess worldObj, final BlockPos pos, final BlockPos beacon) {
        return true;
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)MetalTypes.class);
    }
    
    public enum MetalTypes implements IStringSerializable, EnumBlock.IEnumMeta
    {
        COBALT, 
        ARDITE, 
        MANYULLYN, 
        KNIGHTSLIME, 
        PIGIRON, 
        ALUBRASS, 
        SILKY_JEWEL;
        
        public final int meta;
        
        private MetalTypes() {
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
