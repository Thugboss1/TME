// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusGenerator;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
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
import thecodex6824.thaumicaugmentation.common.item.block.ItemBlockNoImpetusNodeNBT;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.block.property.IEnabledBlock;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockImpetusGenerator extends BlockTABase implements IDirectionalBlock, IEnabledBlock, IItemBlockProvider
{
    protected static final AxisAlignedBB DOWN_BOX;
    protected static final AxisAlignedBB EAST_BOX;
    protected static final AxisAlignedBB NORTH_BOX;
    protected static final AxisAlignedBB SOUTH_BOX;
    protected static final AxisAlignedBB UP_BOX;
    protected static final AxisAlignedBB WEST_BOX;
    
    public BlockImpetusGenerator() {
        super(Material.field_151573_f);
        this.func_149711_c(3.0f);
        this.func_149752_b(35.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.UP).func_177226_a((IProperty)IEnabledBlock.ENABLED, (Comparable)true));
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
        EnumFacing direction = EnumFacing.func_190914_a(pos, placer).func_176734_d();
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
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity t = world.func_175625_s(pos);
        if (t instanceof IBreakCallback) {
            ((IBreakCallback)t).onBlockBroken();
        }
        super.func_180663_b(world, pos, state);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        switch ((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)) {
            case DOWN: {
                return BlockImpetusGenerator.DOWN_BOX;
            }
            case EAST: {
                return BlockImpetusGenerator.EAST_BOX;
            }
            case NORTH: {
                return BlockImpetusGenerator.NORTH_BOX;
            }
            case SOUTH: {
                return BlockImpetusGenerator.SOUTH_BOX;
            }
            case WEST: {
                return BlockImpetusGenerator.WEST_BOX;
            }
            default: {
                return BlockImpetusGenerator.UP_BOX;
            }
        }
    }
    
    public boolean func_189539_a(final IBlockState state, final World world, final BlockPos pos, final int id, final int param) {
        if (id == 0) {
            return false;
        }
        if (!world.field_72995_K) {
            return true;
        }
        final TileEntity tile = world.func_175625_s(pos);
        return tile != null && tile.func_145842_c(id, param);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileImpetusGenerator();
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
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
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.SOLID;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    static {
        DOWN_BOX = new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 1.0, 0.8125);
        EAST_BOX = new AxisAlignedBB(0.0, 0.1875, 0.1875, 1.0, 0.8125, 0.8125);
        NORTH_BOX = new AxisAlignedBB(0.1875, 0.1875, 0.0, 0.8125, 0.8125, 1.0);
        SOUTH_BOX = new AxisAlignedBB(0.1875, 0.1875, 0.0, 0.8125, 0.8125, 1.0);
        UP_BOX = new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 1.0, 0.8125);
        WEST_BOX = new AxisAlignedBB(1.0, 0.1875, 0.1875, 0.0, 0.8125, 0.8125);
    }
}
