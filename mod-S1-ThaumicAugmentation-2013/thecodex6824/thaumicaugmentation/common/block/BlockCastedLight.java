// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import thaumcraft.api.aspects.Aspect;
import java.util.Random;
import net.minecraft.creativetab.CreativeTabs;
import thecodex6824.thaumicaugmentation.common.tile.TileCastedLight;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.block.property.ILightSourceBlock;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockCastedLight extends BlockTABase implements ILightSourceBlock, IItemBlockProvider
{
    protected static final AxisAlignedBB BOUNDING_BOX;
    
    public BlockCastedLight() {
        super(Material.field_151580_n);
        this.func_149711_c(0.0f);
        this.func_149752_b(0.0f);
        this.func_149713_g(0);
        this.func_149672_a(SoundType.field_185854_g);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)ILightSourceBlock.LIGHT_LEVEL, (Comparable)0));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)ILightSourceBlock.LIGHT_LEVEL });
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)ILightSourceBlock.LIGHT_LEVEL);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)ILightSourceBlock.LIGHT_LEVEL, (Comparable)meta);
    }
    
    @Override
    public int getLightLevel(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return (int)state.func_177229_b((IProperty)ILightSourceBlock.LIGHT_LEVEL);
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return this.getLightLevel(state, world, pos);
    }
    
    public boolean func_181623_g() {
        return true;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockCastedLight.BOUNDING_BOX;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return null;
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return false;
    }
    
    public boolean func_176200_f(final IBlockAccess worldIn, final BlockPos pos) {
        return true;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_185481_k(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return TAConfig.reducedEffects.getValue() ? EnumBlockRenderType.MODEL : EnumBlockRenderType.INVISIBLE;
    }
    
    public float func_185485_f(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)ILightSourceBlock.LIGHT_LEVEL) / 15.0f;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileCastedLight();
    }
    
    public void func_149666_a(final CreativeTabs itemIn, final NonNullList<ItemStack> items) {
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        if (!TAConfig.reducedEffects.getValue() && rand.nextBoolean()) {
            final int color = Aspect.LIGHT.getColor();
            ThaumicAugmentation.proxy.getRenderHelper().renderWispyMotes(world, pos.func_177958_n() + 0.5f + rand.nextGaussian() / 4.0, pos.func_177956_o() + 0.5f + rand.nextGaussian() / 4.0, pos.func_177952_p() + 0.5f + rand.nextGaussian() / 4.0, 0.0, 0.0, 0.0, 40, (color >> 16 & 0xFF) / 255.0f, (color >> 8 & 0xFF) / 255.0f, (color & 0xFF) / 255.0f, 0.01f);
        }
    }
    
    static {
        BOUNDING_BOX = new AxisAlignedBB(0.375, 0.375, 0.375, 0.625, 0.625, 0.625);
    }
}
