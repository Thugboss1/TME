// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.util.block.VariantPagingHelper;
import net.minecraft.block.BlockLog;

public class BlockBOPLog extends BlockLog implements IBOPBlock
{
    public static VariantPagingHelper<BlockBOPLog, BOPWoods> paging;
    private static IProperty currentVariantProperty;
    public IProperty variantProperty;
    
    public static void createAllPages() {
        for (int numPages = BlockBOPLog.paging.getNumPages(), i = 0; i < numPages; ++i) {
            BlockBOPLog.currentVariantProperty = (IProperty)BlockBOPLog.paging.getVariantProperty(i);
            BlockBOPLog.paging.addBlock(i, new BlockBOPLog());
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        this.variantProperty = BlockBOPLog.currentVariantProperty;
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPLog.field_176299_a, this.variantProperty });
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
        final BOPWoods wood = (BOPWoods)state.func_177229_b(this.variantProperty);
        switch (wood) {
            case GIANT_FLOWER: {
                return wood.func_176610_l() + "_stem";
            }
            default: {
                return wood.func_176610_l() + "_log";
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    private BlockBOPLog() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y));
        this.setHarvestLevel("axe", 0);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPLog.field_176299_a, (Comparable)BlockLog.EnumAxis.values()[meta >> 2]).func_177226_a(this.variantProperty, (Comparable)BlockBOPLog.paging.getVariant(this, meta & 0x3));
    }
    
    public int func_176201_c(final IBlockState state) {
        final BOPWoods wood = (BOPWoods)state.func_177229_b(this.variantProperty);
        return ((BlockLog.EnumAxis)state.func_177229_b((IProperty)BlockBOPLog.field_176299_a)).ordinal() * 4 + BlockBOPLog.paging.getIndex(wood);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state.func_177226_a((IProperty)BlockBOPLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y));
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final BOPWoods wood = (BOPWoods)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (wood) {
            case HELLBARK: {
                return 0;
            }
            default: {
                return Blocks.field_150364_r.getFlammability(world, pos, face);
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
                return Blocks.field_150364_r.getFireSpreadSpeed(world, pos, face);
            }
        }
    }
    
    static {
        BlockBOPLog.paging = new VariantPagingHelper<BlockBOPLog, BOPWoods>(4, BOPWoods.class);
    }
}
