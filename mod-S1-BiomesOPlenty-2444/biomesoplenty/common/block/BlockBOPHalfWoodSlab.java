// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import com.google.common.base.Predicate;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableSet;
import biomesoplenty.common.util.block.BlockStateUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.util.block.VariantPagingHelper;
import net.minecraft.block.BlockSlab;

public class BlockBOPHalfWoodSlab extends BlockSlab implements IBOPBlock
{
    public static VariantPagingHelper<BlockBOPHalfWoodSlab, BOPWoods> paging;
    private static IProperty currentVariantProperty;
    public IProperty variantProperty;
    
    public static void createAllPages() {
        for (int numPages = BlockBOPHalfWoodSlab.paging.getNumPages(), i = 0; i < numPages; ++i) {
            BlockBOPHalfWoodSlab.currentVariantProperty = (IProperty)BlockBOPHalfWoodSlab.paging.getVariantProperty(i);
            BlockBOPHalfWoodSlab.paging.addBlock(i, new BlockBOPHalfWoodSlab());
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        this.variantProperty = BlockBOPHalfWoodSlab.currentVariantProperty;
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPHalfWoodSlab.field_176554_a, this.variantProperty });
    }
    
    public Class<? extends ItemBlock> getItemClass() {
        return null;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { this.variantProperty };
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return ((BOPWoods)state.func_177229_b(this.variantProperty)).func_176610_l() + "_wood_slab";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    private BlockBOPHalfWoodSlab() {
        super(Material.field_151575_d);
        this.field_149783_u = true;
        this.func_149711_c(2.0f).func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.setHarvestLevel("axe", 0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPHalfWoodSlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM));
    }
    
    public String func_150002_b(final int meta) {
        return "tile." + this.getStateName(this.func_176203_a(meta));
    }
    
    public IProperty func_176551_l() {
        return this.variantProperty;
    }
    
    public Comparable<?> func_185674_a(final ItemStack stack) {
        return BlockBOPHalfWoodSlab.paging.getVariant(this, stack.func_77960_j() & 0x7);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a(this.variantProperty, (Comparable)BlockBOPHalfWoodSlab.paging.getVariant(this, meta & 0x7)).func_177226_a((IProperty)BlockBOPHalfWoodSlab.field_176554_a, (Comparable)(((meta & 0x8) == 0x0) ? BlockSlab.EnumBlockHalf.BOTTOM : BlockSlab.EnumBlockHalf.TOP));
    }
    
    public int func_176201_c(final IBlockState state) {
        final BOPWoods wood = (BOPWoods)state.func_177229_b(this.variantProperty);
        return ((state.func_177229_b((IProperty)BlockBOPHalfWoodSlab.field_176554_a) == BlockSlab.EnumBlockHalf.TOP) ? 8 : 0) + BlockBOPHalfWoodSlab.paging.getIndex(wood);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state.func_177226_a((IProperty)BlockBOPHalfWoodSlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM));
    }
    
    public boolean func_176552_j() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        final ImmutableSet<IBlockState> presets = BlockStateUtils.getBlockPresets((Block)this);
        for (final IBlockState state : presets) {
            list.add((Object)new ItemStack((Block)this, 1, this.func_176201_c(state)));
        }
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final BOPWoods wood = (BOPWoods)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (wood) {
            case HELLBARK: {
                return 0;
            }
            default: {
                return Blocks.field_150376_bx.getFlammability(world, pos, face);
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
                return Blocks.field_150376_bx.getFireSpreadSpeed(world, pos, face);
            }
        }
    }
    
    static {
        BlockBOPHalfWoodSlab.paging = new VariantPagingHelper<BlockBOPHalfWoodSlab, BOPWoods>(8, BOPWoods.class, (com.google.common.base.Predicate<BOPWoods>)BOPWoods.withPlanks);
    }
}
