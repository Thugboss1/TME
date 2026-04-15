// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import javax.annotation.Nonnull;
import net.minecraft.util.NonNullList;
import net.minecraft.block.Block;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import thaumcraft.common.lib.SoundsTC;
import thaumcraft.api.ThaumcraftMaterials;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import net.minecraftforge.common.IShearable;
import net.minecraftforge.common.IPlantable;
import thaumcraft.common.blocks.world.taint.ITaintBlock;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockTaintFlower extends BlockTABase implements ITaintBlock, IPlantable, IShearable, IItemBlockProvider
{
    protected static final AxisAlignedBB BOUNDING_BOX;
    
    public BlockTaintFlower() {
        super(ThaumcraftMaterials.MATERIAL_TAINT);
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundsTC.GORE);
    }
    
    public SoundType func_185467_w() {
        return SoundsTC.GORE;
    }
    
    public void die(final World world, final BlockPos pos, final IBlockState state) {
    }
    
    public IBlockState getPlant(final IBlockAccess world, final BlockPos pos) {
        return this.func_176223_P();
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Plains;
    }
    
    public boolean isShearable(@Nullable final ItemStack item, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    @Nonnull
    public List<ItemStack> onSheared(@Nullable final ItemStack item, final IBlockAccess world, final BlockPos pos, final int fortune) {
        return (List<ItemStack>)NonNullList.func_191197_a(1, (Object)new ItemStack((Block)this, 1));
    }
    
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        return (List<ItemStack>)NonNullList.func_191196_a();
    }
    
    protected boolean canStateSupportBlock(final IBlockState state) {
        return state.func_177230_c() == TABlocks.STONE && state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE) == ITAStoneType.StoneType.SOIL_STONE_TAINT_NODECAY;
    }
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        return this.canStateSupportBlock(world.func_180495_p(pos.func_177977_b()));
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (!this.canStateSupportBlock(world.func_180495_p(pos.func_177977_b()))) {
            world.func_175698_g(pos);
        }
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return 6;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return false;
    }
    
    public boolean func_176205_b(final IBlockAccess worldIn, final BlockPos pos) {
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
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockTaintFlower.BOUNDING_BOX;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return null;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 3;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 3;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return MapColor.field_151678_z;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    static {
        BOUNDING_BOX = new AxisAlignedBB(0.05, 0.0, 0.05, 0.95, 1.0, 0.95);
    }
}
