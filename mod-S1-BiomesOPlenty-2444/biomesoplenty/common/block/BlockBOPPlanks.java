// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import com.google.common.base.Predicate;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.util.block.VariantPagingHelper;
import net.minecraft.block.Block;

public class BlockBOPPlanks extends Block implements IBOPBlock
{
    public static VariantPagingHelper<BlockBOPPlanks, BOPWoods> paging;
    private static IProperty currentVariantProperty;
    public IProperty variantProperty;
    
    public static void createAllPages() {
        for (int numPages = BlockBOPPlanks.paging.getNumPages(), i = 0; i < numPages; ++i) {
            BlockBOPPlanks.currentVariantProperty = (IProperty)BlockBOPPlanks.paging.getVariantProperty(i);
            BlockBOPPlanks.paging.addBlock(i, new BlockBOPPlanks());
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        this.variantProperty = BlockBOPPlanks.currentVariantProperty;
        return new BlockStateContainer((Block)this, new IProperty[] { this.variantProperty });
    }
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { this.variantProperty };
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return ((BOPWoods)state.func_177229_b(this.variantProperty)).func_176610_l() + "_planks";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public BlockBOPPlanks() {
        super(Material.field_151575_d);
        this.func_180632_j(this.field_176227_L.func_177621_b());
        this.func_149711_c(2.0f).func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.setHarvestLevel("axe", 0);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a(this.variantProperty, (Comparable)BlockBOPPlanks.paging.getVariant(this, meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        final BOPWoods wood = (BOPWoods)state.func_177229_b(this.variantProperty);
        return BlockBOPPlanks.paging.getIndex(wood);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final BOPWoods wood = (BOPWoods)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (wood) {
            case HELLBARK: {
                return 0;
            }
            default: {
                return Blocks.field_150344_f.getFlammability(world, pos, face);
            }
        }
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final BOPWoods wood = (BOPWoods)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (wood) {
            case HELLBARK: {
                return 0;
            }
            default: {
                return Blocks.field_150344_f.getFireSpreadSpeed(world, pos, face);
            }
        }
    }
    
    static {
        BlockBOPPlanks.paging = new VariantPagingHelper<BlockBOPPlanks, BOPWoods>(16, BOPWoods.class, (com.google.common.base.Predicate<BOPWoods>)BOPWoods.withPlanks);
    }
}
