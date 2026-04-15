// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockFaceShape;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftFeeder;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.common.util.BitUtil;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.block.property.IEnabledBlock;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockRiftFeeder extends BlockTABase implements IDirectionalBlock, IEnabledBlock, IItemBlockProvider
{
    public BlockRiftFeeder() {
        super(Material.field_151573_f);
        this.func_149711_c(1.5f);
        this.func_149752_b(15.0f);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.UP).func_177226_a((IProperty)IEnabledBlock.ENABLED, (Comparable)true));
        this.func_149672_a(SoundType.field_185852_e);
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return new ItemBlock(this) {
            public IRarity getForgeRarity(final ItemStack stack) {
                return TAMaterials.RARITY_ELDRITCH;
            }
        };
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IDirectionalBlock.DIRECTION, (IProperty)IEnabledBlock.ENABLED });
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.func_82600_a(BitUtil.getBits(meta, 0, 3))).func_177226_a((IProperty)IEnabledBlock.ENABLED, (Comparable)BitUtil.isBitSet(meta, 3));
    }
    
    public int func_176201_c(final IBlockState state) {
        int meta = ((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)).func_176745_a();
        meta = BitUtil.setBit(meta, 3, (boolean)state.func_177229_b((IProperty)IEnabledBlock.ENABLED));
        return meta;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        EnumFacing direction = EnumFacing.func_190914_a(pos, placer);
        if (placer.func_70093_af()) {
            direction = direction.func_176734_d();
        }
        return this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)direction);
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)));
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
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileRiftFeeder();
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
        return BlockRenderLayer.SOLID;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
}
