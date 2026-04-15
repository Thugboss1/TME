// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.blocks;

import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import forestry.cultivation.tiles.TilePlanter;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.ParticleRender;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import forestry.core.blocks.BlockBase;

public class BlockPlanter extends BlockBase<BlockTypePlanter>
{
    public static final PropertyBool MANUAL;
    
    public BlockPlanter(final BlockTypePlanter blockType) {
        super(blockType, Material.field_151575_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockPlanter.FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)BlockPlanter.MANUAL, (Comparable)false));
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockPlanter.FACING, (IProperty)BlockPlanter.MANUAL });
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        if (this.blockType == BlockTypePlanter.FARM_ENDER) {
            for (int i = 0; i < 3; ++i) {
                ParticleRender.addPortalFx(worldIn, pos, rand);
            }
        }
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        final int facing = meta & 0x7;
        return this.func_176223_P().func_177226_a((IProperty)BlockPlanter.FACING, (Comparable)EnumFacing.func_176733_a((double)facing)).func_177226_a((IProperty)BlockPlanter.MANUAL, (Comparable)((meta & 0x8) == 0x8));
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        if (state.func_177229_b((IProperty)BlockPlanter.MANUAL)) {
            return 8 + ((EnumFacing)state.func_177229_b((IProperty)BlockPlanter.FACING)).ordinal();
        }
        return ((EnumFacing)state.func_177229_b((IProperty)BlockPlanter.FACING)).ordinal();
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        final TileEntity tile = super.func_149915_a(world, 0);
        if (tile instanceof TilePlanter) {
            final TilePlanter planter = (TilePlanter)tile;
            planter.setManual((boolean)state.func_177229_b((IProperty)BlockPlanter.MANUAL));
        }
        return tile;
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)BlockPlanter.MANUAL)) ? 1 : 0;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerStateMapper() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new PlanterStateMapper());
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        final ItemStack stack = placer.func_184586_b(hand);
        return this.func_176223_P().func_177226_a((IProperty)BlockPlanter.MANUAL, (Comparable)isManual(stack));
    }
    
    public void func_149666_a(final CreativeTabs itemIn, final NonNullList<ItemStack> items) {
        for (byte i = 0; i < 2; ++i) {
            items.add((Object)this.get(i == 1));
        }
    }
    
    public static boolean isManual(final ItemStack stack) {
        return stack.func_77960_j() == 1;
    }
    
    public ItemStack get(final boolean isManual) {
        return new ItemStack((Block)this, 1, (int)(isManual ? 1 : 0));
    }
    
    static {
        MANUAL = PropertyBool.func_177716_a("manual");
    }
}
