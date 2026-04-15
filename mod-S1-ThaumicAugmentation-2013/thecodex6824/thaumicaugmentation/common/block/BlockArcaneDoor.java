// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import thecodex6824.thaumicaugmentation.common.tile.TileArcaneDoor;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import thecodex6824.thaumicaugmentation.api.ward.WardHelper;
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
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.api.block.property.IWardOpenedBlock;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.api.block.property.IWardParticles;
import thecodex6824.thaumicaugmentation.api.block.property.IUnwardableBlock;
import thecodex6824.thaumicaugmentation.api.block.property.door.IArcaneDoorOpen;
import thecodex6824.thaumicaugmentation.api.block.property.door.IArcaneDoorHinge;
import thecodex6824.thaumicaugmentation.api.block.property.door.IArcaneDoorHalf;
import thecodex6824.thaumicaugmentation.api.block.property.IHorizontallyDirectionalBlock;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockArcaneDoor extends BlockTABase implements IHorizontallyDirectionalBlock, IArcaneDoorHalf, IArcaneDoorHinge, IArcaneDoorOpen, IUnwardableBlock, IWardParticles
{
    protected static final AxisAlignedBB SOUTH_AABB;
    protected static final AxisAlignedBB NORTH_AABB;
    protected static final AxisAlignedBB WEST_AABB;
    protected static final AxisAlignedBB EAST_AABB;
    private int assignedMeta;
    
    public BlockArcaneDoor(final Material mat, final int meta) {
        super(mat);
        this.assignedMeta = meta;
        this.func_149722_s();
        this.func_149752_b(2.1267647E37f);
        IBlockState state = this.field_176227_L.func_177621_b();
        state = state.func_177226_a((IProperty)IArcaneDoorHalf.DOOR_HALF, (Comparable)ArcaneDoorHalf.LOWER);
        state = state.func_177226_a((IProperty)IArcaneDoorOpen.DOOR_OPEN, (Comparable)false);
        state = state.func_177226_a((IProperty)IArcaneDoorHinge.HINGE_SIDE, (Comparable)BlockDoor.EnumHingePosition.LEFT);
        this.func_180632_j(state);
    }
    
    public AxisAlignedBB func_185496_a(IBlockState state, final IBlockAccess source, final BlockPos pos) {
        state = this.func_176221_a(state, source, pos);
        if (state.func_177230_c() != this) {
            return BlockArcaneDoor.SOUTH_AABB;
        }
        final EnumFacing enumfacing = (EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION);
        final boolean flag = !(boolean)state.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN);
        final boolean flag2 = state.func_177229_b((IProperty)IArcaneDoorHinge.HINGE_SIDE) == BlockDoor.EnumHingePosition.RIGHT;
        switch (enumfacing) {
            default: {
                return flag ? BlockArcaneDoor.EAST_AABB : (flag2 ? BlockArcaneDoor.NORTH_AABB : BlockArcaneDoor.SOUTH_AABB);
            }
            case SOUTH: {
                return flag ? BlockArcaneDoor.SOUTH_AABB : (flag2 ? BlockArcaneDoor.EAST_AABB : BlockArcaneDoor.WEST_AABB);
            }
            case WEST: {
                return flag ? BlockArcaneDoor.WEST_AABB : (flag2 ? BlockArcaneDoor.SOUTH_AABB : BlockArcaneDoor.NORTH_AABB);
            }
            case NORTH: {
                return flag ? BlockArcaneDoor.NORTH_AABB : (flag2 ? BlockArcaneDoor.WEST_AABB : BlockArcaneDoor.EAST_AABB);
            }
        }
    }
    
    public boolean func_176205_b(final IBlockAccess world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        return (boolean)((state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.LOWER) ? state.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN) : ((boolean)world.func_180495_p(pos.func_177977_b()).func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN)));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IArcaneDoorHalf.DOOR_HALF, (IProperty)IHorizontallyDirectionalBlock.DIRECTION, (IProperty)IArcaneDoorOpen.DOOR_OPEN, (IProperty)IArcaneDoorHinge.HINGE_SIDE, (IProperty)IWardOpenedBlock.WARD_OPENED });
    }
    
    protected SoundEvent getOpenSound(final IBlockState state) {
        return (this.field_149764_J == Material.field_151573_f) ? SoundEvents.field_187611_cI : SoundEvents.field_187875_gN;
    }
    
    protected SoundEvent getCloseSound(final IBlockState state) {
        return (this.field_149764_J == Material.field_151573_f) ? SoundEvents.field_187608_cH : SoundEvents.field_187873_gM;
    }
    
    public SoundType func_185467_w() {
        return (this.field_149764_J == Material.field_151573_f) ? SoundType.field_185852_e : SoundType.field_185848_a;
    }
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos) && world.func_180495_p(pos.func_177984_a()).func_177230_c().func_176200_f((IBlockAccess)world, pos);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            final BlockPos blockpos = (state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.LOWER) ? pos : pos.func_177977_b();
            final IBlockState lower = pos.equals((Object)blockpos) ? state : world.func_180495_p(blockpos);
            final IBlockState upper = pos.equals((Object)blockpos.func_177984_a()) ? state : world.func_180495_p(blockpos.func_177984_a());
            if (lower.func_177230_c() != this) {
                return false;
            }
            final TileEntity tile = world.func_175625_s(blockpos);
            if (tile != null) {
                final IWardedTile warded = (IWardedTile)tile.getCapability((Capability)CapabilityWardedTile.WARDED_TILE, (EnumFacing)null);
                if (warded != null && warded.hasPermission((EntityLivingBase)player)) {
                    state = lower.func_177231_a((IProperty)IArcaneDoorOpen.DOOR_OPEN);
                    world.func_180501_a(blockpos, state, 3);
                    world.func_175704_b(blockpos, pos);
                    world.func_184133_a((EntityPlayer)null, blockpos, ((boolean)state.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN)) ? this.getOpenSound(state) : this.getCloseSound(state), SoundCategory.BLOCKS, 1.0f, 1.0f);
                    final EnumFacing doorFacing = (EnumFacing)upper.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION);
                    final EnumFacing offset = (state.func_177229_b((IProperty)IArcaneDoorHinge.HINGE_SIDE) == BlockDoor.EnumHingePosition.LEFT) ? doorFacing.func_176746_e() : doorFacing.func_176735_f();
                    final IBlockState otherDoorLower = world.func_180495_p(blockpos.func_177972_a(offset));
                    if (otherDoorLower.func_177230_c() == this && otherDoorLower.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.LOWER && otherDoorLower.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN) == lower.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN) && otherDoorLower.func_177229_b((IProperty)IArcaneDoorHinge.HINGE_SIDE) != lower.func_177229_b((IProperty)IArcaneDoorHinge.HINGE_SIDE)) {
                        otherDoorLower.func_177230_c().func_180639_a(world, blockpos.func_177972_a(offset), otherDoorLower, player, hand, facing, hitX, hitY, hitZ);
                    }
                    return true;
                }
            }
        }
        return true;
    }
    
    public IBlockState func_176203_a(final int meta) {
        IBlockState state = this.func_176223_P();
        final boolean isLower = !BitUtil.isBitSet(meta, 0);
        state = state.func_177226_a((IProperty)IArcaneDoorHalf.DOOR_HALF, (Comparable)(isLower ? ArcaneDoorHalf.LOWER : ArcaneDoorHalf.UPPER));
        if (isLower) {
            state = state.func_177226_a((IProperty)IArcaneDoorOpen.DOOR_OPEN, (Comparable)BitUtil.isBitSet(meta, 1));
            state = state.func_177226_a((IProperty)IArcaneDoorHinge.HINGE_SIDE, (Comparable)(BitUtil.isBitSet(meta, 2) ? BlockDoor.EnumHingePosition.RIGHT : BlockDoor.EnumHingePosition.LEFT));
        }
        else {
            state = state.func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)EnumFacing.func_176731_b(BitUtil.getBits(meta, 1, 3)));
            state = state.func_177226_a((IProperty)IWardOpenedBlock.WARD_OPENED, (Comparable)BitUtil.isBitSet(meta, 3));
        }
        return state;
    }
    
    public int func_176201_c(final IBlockState state) {
        int meta = 0;
        meta = BitUtil.setBit(meta, 0, state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.UPPER);
        if (state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.LOWER) {
            meta = BitUtil.setBit(meta, 1, (boolean)state.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN));
            meta = BitUtil.setBit(meta, 2, state.func_177229_b((IProperty)IArcaneDoorHinge.HINGE_SIDE) == BlockDoor.EnumHingePosition.RIGHT);
        }
        else {
            meta = BitUtil.setBits(meta, 1, 3, ((EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION)).func_176736_b());
            meta = BitUtil.setBit(meta, 3, (boolean)state.func_177229_b((IProperty)IWardOpenedBlock.WARD_OPENED));
        }
        return meta;
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.LOWER && world.func_180495_p(pos.func_177984_a()).func_177230_c() == this) {
            final IBlockState upper = world.func_180495_p(pos.func_177984_a());
            return state.func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, upper.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION)).func_177226_a((IProperty)IWardOpenedBlock.WARD_OPENED, upper.func_177229_b((IProperty)IWardOpenedBlock.WARD_OPENED));
        }
        if (world.func_180495_p(pos.func_177977_b()).func_177230_c() == this) {
            final IBlockState lower = world.func_180495_p(pos.func_177977_b());
            state = state.func_177226_a((IProperty)IArcaneDoorOpen.DOOR_OPEN, lower.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN));
            state = state.func_177226_a((IProperty)IArcaneDoorHinge.HINGE_SIDE, lower.func_177229_b((IProperty)IArcaneDoorHinge.HINGE_SIDE));
            return state;
        }
        return state;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        boolean removed = false;
        if (state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.UPPER) {
            if (world.func_180495_p(pos.func_177977_b()).func_177230_c() != this) {
                world.func_175698_g(pos);
                removed = true;
            }
        }
        else if (world.func_180495_p(pos.func_177984_a()).func_177230_c() != this) {
            world.func_175698_g(pos);
            removed = true;
        }
        if (!removed) {
            BlockPos openPos = pos;
            BlockPos powerPos = pos;
            IBlockState setOpenOn = state;
            IBlockState setPoweredOn = state;
            if (state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.LOWER) {
                final IBlockState upper = world.func_180495_p(pos.func_177984_a());
                if (upper.func_177230_c() == this) {
                    setPoweredOn = upper;
                    powerPos = pos.func_177984_a();
                }
            }
            else if (world.func_180495_p(pos.func_177977_b()).func_177230_c() == this) {
                final IBlockState lower = world.func_180495_p(pos.func_177977_b());
                if (lower.func_177230_c() == this) {
                    setOpenOn = lower;
                    openPos = pos.func_177977_b();
                }
            }
            final TileEntity tile = world.func_175625_s(openPos);
            if (tile != null) {
                final IWardedTile warded = (IWardedTile)tile.getCapability((Capability)CapabilityWardedTile.WARDED_TILE, (EnumFacing)null);
                if (warded != null) {
                    boolean shouldOpen = WardHelper.isOpenedByWardOpeningBlock(world, openPos.equals((Object)pos) ? openPos : powerPos, warded.getOwner());
                    if (!shouldOpen) {
                        shouldOpen = WardHelper.isOpenedByWardOpeningBlock(world, openPos.equals((Object)pos) ? powerPos : openPos, warded.getOwner());
                    }
                    if (!shouldOpen) {
                        final EnumFacing doorFacing = (EnumFacing)world.func_180495_p(powerPos).func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION);
                        final IBlockState lower2 = world.func_180495_p(openPos);
                        final EnumFacing offset = (lower2.func_177229_b((IProperty)IArcaneDoorHinge.HINGE_SIDE) == BlockDoor.EnumHingePosition.LEFT) ? doorFacing.func_176746_e() : doorFacing.func_176735_f();
                        final BlockPos otherDoor = openPos.func_177972_a(offset);
                        final IBlockState otherDoorLower = world.func_180495_p(otherDoor);
                        if (otherDoorLower.func_177230_c() == this && otherDoorLower.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.LOWER && (boolean)world.func_180495_p(otherDoor.func_177984_a()).func_177229_b((IProperty)IWardOpenedBlock.WARD_OPENED) && otherDoorLower.func_177229_b((IProperty)IArcaneDoorHinge.HINGE_SIDE) != lower2.func_177229_b((IProperty)IArcaneDoorHinge.HINGE_SIDE)) {
                            final TileEntity otherDoorTile = world.func_175625_s(otherDoor);
                            if (otherDoorTile != null) {
                                final IWardedTile wardedOther = (IWardedTile)otherDoorTile.getCapability((Capability)CapabilityWardedTile.WARDED_TILE, (EnumFacing)null);
                                if (wardedOther != null && wardedOther.getOwner().equals(warded.getOwner())) {
                                    shouldOpen = WardHelper.isOpenedByWardOpeningBlock(world, otherDoor, wardedOther.getOwner());
                                    if (!shouldOpen) {
                                        shouldOpen = WardHelper.isOpenedByWardOpeningBlock(world, otherDoor.func_177984_a(), wardedOther.getOwner());
                                    }
                                }
                            }
                        }
                    }
                    if (shouldOpen != (boolean)setPoweredOn.func_177229_b((IProperty)IWardOpenedBlock.WARD_OPENED)) {
                        world.func_180501_a(powerPos, setPoweredOn.func_177226_a((IProperty)IWardOpenedBlock.WARD_OPENED, (Comparable)shouldOpen), 3);
                        if (shouldOpen != (boolean)setOpenOn.func_177229_b((IProperty)IArcaneDoorOpen.DOOR_OPEN)) {
                            world.func_180501_a(openPos, setOpenOn.func_177226_a((IProperty)IArcaneDoorOpen.DOOR_OPEN, (Comparable)shouldOpen), 3);
                            world.func_184133_a((EntityPlayer)null, openPos, shouldOpen ? this.getOpenSound(state) : this.getCloseSound(state), SoundCategory.BLOCKS, 1.0f, 1.0f);
                        }
                    }
                }
            }
        }
    }
    
    public void func_176208_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        if (state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.UPPER) {
            if (worldIn.func_180495_p(pos.func_177977_b()).func_177230_c() == this) {
                worldIn.func_175698_g(pos.func_177977_b());
            }
        }
        else if (worldIn.func_180495_p(pos.func_177984_a()).func_177230_c() == this) {
            worldIn.func_175698_g(pos.func_177984_a());
        }
        super.func_176208_a(worldIn, pos, state, player);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        if (state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.LOWER) {
            drops.add((Object)new ItemStack(TAItems.ARCANE_DOOR, 1, this.assignedMeta));
        }
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.LOWER) {
            return new ItemStack(TAItems.ARCANE_DOOR, 1, this.assignedMeta);
        }
        final IBlockState below = worldIn.func_180495_p(pos.func_177977_b());
        if (below.func_177230_c() == this) {
            return new ItemStack(TAItems.ARCANE_DOOR, 1, this.assignedMeta);
        }
        return ItemStack.field_190927_a;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer, hand).func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)placer.func_174811_aO().func_176734_d());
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
        return state.func_177229_b((IProperty)IArcaneDoorHalf.DOOR_HALF) == ArcaneDoorHalf.LOWER;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileArcaneDoor();
    }
    
    static {
        SOUTH_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.1875);
        NORTH_AABB = new AxisAlignedBB(0.0, 0.0, 0.8125, 1.0, 1.0, 1.0);
        WEST_AABB = new AxisAlignedBB(0.8125, 0.0, 0.0, 1.0, 1.0, 1.0);
        EAST_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 0.1875, 1.0, 1.0);
    }
}
