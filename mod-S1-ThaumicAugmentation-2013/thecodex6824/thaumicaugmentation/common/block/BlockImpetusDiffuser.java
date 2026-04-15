// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusDiffuser;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.common.item.block.ItemBlockNoImpetusNodeNBT;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.block.property.IEnabledBlock;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockImpetusDiffuser extends BlockTABase implements IEnabledBlock, IItemBlockProvider
{
    protected static final AxisAlignedBB BOUNDING_BOX;
    
    public BlockImpetusDiffuser() {
        super(Material.field_151573_f);
        this.func_149711_c(3.0f);
        this.func_149752_b(35.0f);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IEnabledBlock.ENABLED, (Comparable)true));
        this.func_149672_a(SoundType.field_185852_e);
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return new ItemBlockNoImpetusNodeNBT(this) {
            public IRarity getForgeRarity(final ItemStack stack) {
                return TAMaterials.RARITY_ELDRITCH;
            }
        };
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)IEnabledBlock.ENABLED }).add(new IUnlistedProperty[] { Properties.AnimationProperty }).add(new IProperty[] { (IProperty)Properties.StaticProperty }).build();
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)IEnabledBlock.ENABLED)) ? 1 : 0;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)IEnabledBlock.ENABLED, (Comparable)(meta == 1));
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockImpetusDiffuser.BOUNDING_BOX;
    }
    
    protected void update(final IBlockState state, final World world, final BlockPos pos) {
        final boolean powered = world.func_175640_z(pos);
        if (powered == (boolean)state.func_177229_b((IProperty)IEnabledBlock.ENABLED)) {
            world.func_180501_a(pos, state.func_177231_a((IProperty)IEnabledBlock.ENABLED), 3);
        }
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        this.update(state, world, pos);
        super.func_176213_c(world, pos, state);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        this.update(state, world, pos);
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity t = world.func_175625_s(pos);
        if (t instanceof IBreakCallback) {
            ((IBreakCallback)t).onBlockBroken();
        }
        super.func_180663_b(world, pos, state);
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileImpetusDiffuser();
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
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    static {
        BOUNDING_BOX = new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 0.8125, 0.875);
    }
}
