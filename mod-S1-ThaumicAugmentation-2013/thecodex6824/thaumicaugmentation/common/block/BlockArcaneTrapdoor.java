// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;
import net.minecraft.block.BlockLadder;
import thecodex6824.thaumicaugmentation.api.ward.WardHelper;
import thecodex6824.thaumicaugmentation.common.tile.TileArcaneTrapdoor;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import thecodex6824.thaumicaugmentation.common.util.BitUtil;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.tile.CapabilityWardedTile;
import thecodex6824.thaumicaugmentation.api.ward.tile.IWardedTile;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.BlockStateContainer;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.api.block.property.IWardParticles;
import thecodex6824.thaumicaugmentation.api.block.property.IUnwardableBlock;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.block.property.door.IArcaneDoorOpen;
import thecodex6824.thaumicaugmentation.api.block.property.door.IArcaneDoorHalf;
import thecodex6824.thaumicaugmentation.api.block.property.IHorizontallyDirectionalBlock;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockArcaneTrapdoor extends BlockTABase implements IHorizontallyDirectionalBlock, IArcaneDoorHalf, IArcaneDoorOpen, IItemBlockProvider, IUnwardableBlock, IWardParticles
{
    protected static final AxisAlignedBB EAST_OPEN_AABB;
    protected static final AxisAlignedBB WEST_OPEN_AABB;
    protected static final AxisAlignedBB SOUTH_OPEN_AABB;
    protected static final AxisAlignedBB NORTH_OPEN_AABB;
    protected static final AxisAlignedBB BOTTOM_AABB;
    protected static final AxisAlignedBB TOP_AABB;
    
    public BlockArcaneTrapdoor(final Material type) {
        super(type);
        this.func_149722_s();
        this.func_149752_b(2.1267647E37f);
        IBlockState state = this.func_176223_P();
        state = state.func_177226_a((IProperty)IArcaneDoorHalf.DOOR_HALF, (Comparable)ArcaneDoorHalf.LOWER);
        state = state.func_177226_a((IProperty)IArcaneDoorOpen.DOOR_OPEN, (Comparable)false);
        state = state.func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)EnumFacing.SOUTH);
        this.func_180632_j(state);
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return new ItemBlock(this) {
            public IRarity getForgeRarity(final ItemStack stack) {
                return TAMaterials.RARITY_ARCANE;
            }
        };
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IArcaneDoorHalf.DOOR_HALF, (IProperty)IHorizontallyDirectionalBlock.DIRECTION, (IProperty)IArcaneDoorOpen.DOOR_OPEN });
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        if (state.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN)) {
            switch ((EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION)) {
                default: {
                    return BlockArcaneTrapdoor.NORTH_OPEN_AABB;
                }
                case SOUTH: {
                    return BlockArcaneTrapdoor.SOUTH_OPEN_AABB;
                }
                case WEST: {
                    return BlockArcaneTrapdoor.WEST_OPEN_AABB;
                }
                case EAST: {
                    return BlockArcaneTrapdoor.EAST_OPEN_AABB;
                }
            }
        }
        else {
            if (state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.UPPER) {
                return BlockArcaneTrapdoor.TOP_AABB;
            }
            return BlockArcaneTrapdoor.BOTTOM_AABB;
        }
    }
    
    public boolean func_176205_b(final IBlockAccess world, final BlockPos pos) {
        return !(boolean)world.func_180495_p(pos).func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN);
    }
    
    protected SoundEvent getOpenSound(final IBlockState state) {
        return (this.field_149764_J == Material.field_151573_f) ? SoundEvents.field_187617_cK : SoundEvents.field_187879_gP;
    }
    
    protected SoundEvent getCloseSound(final IBlockState state) {
        return (this.field_149764_J == Material.field_151573_f) ? SoundEvents.field_187614_cJ : SoundEvents.field_187877_gO;
    }
    
    public SoundType func_185467_w() {
        return (this.field_149764_J == Material.field_151573_f) ? SoundType.field_185852_e : SoundType.field_185848_a;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null) {
                final IWardedTile warded = (IWardedTile)tile.getCapability((Capability)CapabilityWardedTile.WARDED_TILE, (EnumFacing)null);
                if (warded != null && warded.hasPermission((EntityLivingBase)player)) {
                    state = state.func_177231_a((IProperty)IArcaneDoorOpen.DOOR_OPEN);
                    world.func_180501_a(pos, state, 10);
                    world.func_175704_b(pos, pos);
                    world.func_184133_a((EntityPlayer)null, pos, ((boolean)state.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN)) ? this.getOpenSound(state) : this.getCloseSound(state), SoundCategory.BLOCKS, 1.0f, 1.0f);
                    return true;
                }
            }
        }
        return true;
    }
    
    public IBlockState func_176203_a(final int meta) {
        IBlockState state = this.func_176223_P();
        state = state.func_177226_a((IProperty)IArcaneDoorHalf.DOOR_HALF, (Comparable)(BitUtil.isBitSet(meta, 0) ? ArcaneDoorHalf.UPPER : ArcaneDoorHalf.LOWER));
        state = state.func_177226_a((IProperty)IArcaneDoorOpen.DOOR_OPEN, (Comparable)BitUtil.isBitSet(meta, 1));
        state = state.func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)EnumFacing.func_176731_b(BitUtil.getBits(meta, 2, 4)));
        return state;
    }
    
    public int func_176201_c(final IBlockState state) {
        int meta = 0;
        meta = BitUtil.setBit(meta, 0, state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.UPPER);
        meta = BitUtil.setBit(meta, 1, (boolean)state.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN));
        meta = BitUtil.setBits(meta, 2, 4, ((EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION)).func_176736_b());
        return meta;
    }
    
    public boolean func_176198_a(final World world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        IBlockState state = this.func_176223_P();
        if (facing.func_176740_k().func_176722_c()) {
            state = state.func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)facing).func_177226_a((IProperty)IArcaneDoorOpen.DOOR_OPEN, (Comparable)false);
            state = state.func_177226_a((IProperty)IArcaneDoorHalf.DOOR_HALF, (Comparable)((hitY > 0.5f) ? ArcaneDoorHalf.UPPER : ArcaneDoorHalf.LOWER));
        }
        else {
            state = state.func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)placer.func_174811_aO().func_176734_d()).func_177226_a((IProperty)IArcaneDoorOpen.DOOR_OPEN, (Comparable)false);
            state = state.func_177226_a((IProperty)IArcaneDoorHalf.DOOR_HALF, (Comparable)((facing == EnumFacing.UP) ? ArcaneDoorHalf.LOWER : ArcaneDoorHalf.UPPER));
        }
        return state;
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION)));
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (!world.field_72995_K) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null) {
                final IWardedTile warded = (IWardedTile)tile.getCapability((Capability)CapabilityWardedTile.WARDED_TILE, (EnumFacing)null);
                if (warded != null) {
                    warded.setOwner(placer.func_110124_au());
                }
            }
        }
        super.func_180633_a(world, pos, state, placer, stack);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileArcaneTrapdoor) {
            final TileArcaneTrapdoor trapdoor = (TileArcaneTrapdoor)tile;
            final IWardedTile warded = trapdoor.getCapability(CapabilityWardedTile.WARDED_TILE, null);
            if (warded != null) {
                final boolean shouldOpen = WardHelper.isOpenedByWardOpeningBlock(world, pos, warded.getOwner());
                if (shouldOpen != trapdoor.isPowered()) {
                    trapdoor.setPowered(shouldOpen);
                    if (shouldOpen != (boolean)state.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN)) {
                        world.func_180501_a(pos, state.func_177226_a((IProperty)IArcaneDoorOpen.DOOR_OPEN, (Comparable)shouldOpen), 2);
                        world.func_184133_a((EntityPlayer)null, pos, shouldOpen ? this.getOpenSound(state) : this.getCloseSound(state), SoundCategory.BLOCKS, 1.0f, 1.0f);
                    }
                }
            }
        }
    }
    
    public boolean isLadder(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLivingBase entity) {
        if (state.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN)) {
            final IBlockState down = world.func_180495_p(pos.func_177977_b());
            if (down.func_177230_c().isLadder(down, world, pos.func_177977_b(), entity) && down.func_177227_a().contains(BlockLadder.field_176382_a)) {
                return down.func_177229_b((IProperty)BlockLadder.field_176382_a) == state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION);
            }
        }
        return false;
    }
    
    public boolean func_176200_f(final IBlockAccess worldIn, final BlockPos pos) {
        return false;
    }
    
    public boolean isReplaceableOreGen(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Predicate<IBlockState> target) {
        return false;
    }
    
    public boolean canBeReplacedByLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return false;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 0;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 0;
    }
    
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.IGNORE;
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return false;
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
    
    public boolean func_149721_r(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)player) && super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileArcaneTrapdoor();
    }
    
    static {
        EAST_OPEN_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 0.1875, 1.0, 1.0);
        WEST_OPEN_AABB = new AxisAlignedBB(0.8125, 0.0, 0.0, 1.0, 1.0, 1.0);
        SOUTH_OPEN_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.1875);
        NORTH_OPEN_AABB = new AxisAlignedBB(0.0, 0.0, 0.8125, 1.0, 1.0, 1.0);
        BOTTOM_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.1875, 1.0);
        TOP_AABB = new AxisAlignedBB(0.0, 0.8125, 0.0, 1.0, 1.0, 1.0);
    }
}
