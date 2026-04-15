// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.block.BlockDirt;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.SoundType;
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
import biomesoplenty.common.util.block.VariantPagingHelper;
import net.minecraft.block.BlockGrassPath;

public class BlockBOPGrassPath extends BlockGrassPath implements IBOPBlock
{
    public static VariantPagingHelper<BlockBOPGrassPath, BlockBOPDirt.BOPDirtType> paging;
    private static IProperty currentVariantProperty;
    public IProperty variantProperty;
    
    public static void createAllPages() {
        for (int numPages = BlockBOPGrassPath.paging.getNumPages(), i = 0; i < numPages; ++i) {
            BlockBOPGrassPath.currentVariantProperty = (IProperty)BlockBOPGrassPath.paging.getVariantProperty(i);
            BlockBOPGrassPath.paging.addBlock(i, new BlockBOPGrassPath());
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        this.variantProperty = BlockBOPGrassPath.currentVariantProperty;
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
        return "grass_" + ((BlockBOPDirt.BOPDirtType)state.func_177229_b(this.variantProperty)).func_176610_l() + "_path";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public BlockBOPGrassPath() {
        this.func_149711_c(0.65f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149649_H();
        this.field_149783_u = true;
        this.setHarvestLevel("shovel", 0);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a(this.variantProperty, (Comparable)BlockBOPGrassPath.paging.getVariant(this, Math.min(2, meta & 0x7)));
    }
    
    public int func_176201_c(final IBlockState state) {
        final BlockBOPDirt.BOPDirtType dirt = (BlockBOPDirt.BOPDirtType)state.func_177229_b(this.variantProperty);
        return BlockBOPGrassPath.paging.getIndex(dirt);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a(BOPBlocks.dirt);
    }
    
    public int func_180651_a(final IBlockState state) {
        return BOPBlocks.dirt.func_176201_c(this.getDirtBlockState(state));
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, BOPBlocks.dirt.func_176201_c(this.getDirtBlockState(world.func_180495_p(pos))));
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos neighborPos) {
        if (world.func_180495_p(pos.func_177984_a()).func_185904_a().func_76220_a()) {
            world.func_175656_a(pos, this.getDirtBlockState(world.func_180495_p(pos)));
        }
    }
    
    public IBlockState getDirtBlockState(final IBlockState state) {
        switch ((BlockBOPDirt.BOPDirtType)state.func_177229_b(this.variantProperty)) {
            case LOAMY: {
                return BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.LOAMY);
            }
            case SANDY: {
                return BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.SANDY);
            }
            case SILTY: {
                return BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.SILTY);
            }
            default: {
                return Blocks.field_150346_d.func_176203_a(BlockDirt.DirtType.DIRT.func_176925_a());
            }
        }
    }
    
    static {
        BlockBOPGrassPath.paging = new VariantPagingHelper<BlockBOPGrassPath, BlockBOPDirt.BOPDirtType>(3, BlockBOPDirt.BOPDirtType.class);
    }
}
