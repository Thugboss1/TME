// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import thecodex6824.thaumicaugmentation.common.tile.TileWardedButton;
import thecodex6824.thaumicaugmentation.api.ward.WardHelper;
import net.minecraft.block.material.EnumPushReaction;
import com.google.common.base.Predicate;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import java.util.List;
import net.minecraft.util.math.Vec3i;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.Entity;
import java.util.Random;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.tile.CapabilityWardedTile;
import thecodex6824.thaumicaugmentation.api.ward.tile.IWardedTile;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import thecodex6824.thaumicaugmentation.common.util.BitUtil;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.api.block.property.IWardOpeningWeakPower;
import net.minecraft.block.state.BlockStateContainer;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.SoundType;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.api.block.property.IWardParticles;
import thecodex6824.thaumicaugmentation.api.block.property.IUnwardableBlock;
import thecodex6824.thaumicaugmentation.api.block.property.IWardOpeningBlock;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockWardedButton extends BlockTABase implements IItemBlockProvider, IDirectionalBlock, IWardOpeningBlock, IUnwardableBlock, IWardParticles
{
    protected static final AxisAlignedBB AABB_DOWN_OFF;
    protected static final AxisAlignedBB AABB_UP_OFF;
    protected static final AxisAlignedBB AABB_NORTH_OFF;
    protected static final AxisAlignedBB AABB_SOUTH_OFF;
    protected static final AxisAlignedBB AABB_WEST_OFF;
    protected static final AxisAlignedBB AABB_EAST_OFF;
    protected static final AxisAlignedBB AABB_DOWN_ON;
    protected static final AxisAlignedBB AABB_UP_ON;
    protected static final AxisAlignedBB AABB_NORTH_ON;
    protected static final AxisAlignedBB AABB_SOUTH_ON;
    protected static final AxisAlignedBB AABB_WEST_ON;
    protected static final AxisAlignedBB AABB_EAST_ON;
    protected final int tick;
    protected final boolean wood;
    
    public BlockWardedButton(final SoundType sound, final MapColor color, final int tickRate, final boolean woodBehavior) {
        super(Material.field_151594_q, color);
        this.func_149672_a(sound);
        this.tick = tickRate;
        this.wood = woodBehavior;
        this.func_149722_s();
        this.func_149752_b(2.1267647E37f);
        this.func_149675_a(true);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.UP).func_177226_a((IProperty)IWardOpeningBlock.WARD_OPENING, (Comparable)false));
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
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IDirectionalBlock.DIRECTION, (IProperty)IWardOpeningBlock.WARD_OPENING, (IProperty)IWardOpeningWeakPower.WEAK_POWER });
    }
    
    public int func_176201_c(final IBlockState state) {
        final int meta = ((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)).func_176745_a();
        return BitUtil.setBit(meta, 3, (boolean)state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING));
    }
    
    public IBlockState func_176203_a(final int meta) {
        final IBlockState state = this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.func_82600_a(BitUtil.getBits(meta, 0, 3)));
        return state.func_177226_a((IProperty)IWardOpeningBlock.WARD_OPENING, (Comparable)BitUtil.isBitSet(meta, 3));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state.func_177226_a((IProperty)IWardOpeningWeakPower.WEAK_POWER, (Comparable)true);
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return null;
    }
    
    public int func_149738_a(final World world) {
        return this.tick;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    protected void playPressSound(final World world, final BlockPos pos) {
        if (this.wood) {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187885_gS, SoundCategory.BLOCKS, 0.3f, 0.6f);
        }
        else {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187839_fV, SoundCategory.BLOCKS, 0.3f, 0.6f);
        }
    }
    
    protected void playReleaseSound(final World world, final BlockPos pos) {
        if (this.wood) {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187883_gR, SoundCategory.BLOCKS, 0.3f, 0.5f);
        }
        else {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187837_fU, SoundCategory.BLOCKS, 0.3f, 0.5f);
        }
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)facing);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final boolean pressed = (boolean)state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING);
        switch ((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)) {
            case EAST: {
                return pressed ? BlockWardedButton.AABB_EAST_ON : BlockWardedButton.AABB_EAST_OFF;
            }
            case WEST: {
                return pressed ? BlockWardedButton.AABB_WEST_ON : BlockWardedButton.AABB_WEST_OFF;
            }
            case SOUTH: {
                return pressed ? BlockWardedButton.AABB_SOUTH_ON : BlockWardedButton.AABB_SOUTH_OFF;
            }
            default: {
                return pressed ? BlockWardedButton.AABB_NORTH_ON : BlockWardedButton.AABB_NORTH_OFF;
            }
            case UP: {
                return pressed ? BlockWardedButton.AABB_UP_ON : BlockWardedButton.AABB_UP_OFF;
            }
            case DOWN: {
                return pressed ? BlockWardedButton.AABB_DOWN_ON : BlockWardedButton.AABB_DOWN_OFF;
            }
        }
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING) ? 15 : 0;
    }
    
    public int func_176211_b(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        if (!(boolean)state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING)) {
            return 0;
        }
        return (state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION) == side) ? 15 : 0;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING)) {
            return true;
        }
        if (!world.field_72995_K) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null) {
                final IWardedTile warded = (IWardedTile)tile.getCapability((Capability)CapabilityWardedTile.WARDED_TILE, (EnumFacing)null);
                if (warded != null && warded.hasPermission((EntityLivingBase)player)) {
                    world.func_180501_a(pos, state.func_177226_a((IProperty)IWardOpeningBlock.WARD_OPENING, (Comparable)true), 3);
                    world.func_175704_b(pos, pos);
                    this.playPressSound(world, pos);
                    world.func_175685_c(pos, (Block)this, false);
                    world.func_175685_c(pos.func_177972_a(((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)).func_176734_d()), (Block)this, false);
                    world.func_175684_a(pos, (Block)this, this.func_149738_a(world));
                    return true;
                }
            }
        }
        return true;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        if (state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING)) {
            world.func_175685_c(pos, (Block)this, false);
            world.func_175685_c(pos.func_177972_a(((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)).func_176734_d()), (Block)this, false);
        }
        super.func_180663_b(world, pos, state);
    }
    
    public void func_180645_a(final World world, final BlockPos pos, final IBlockState state, final Random random) {
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (!world.field_72995_K && (boolean)state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING)) {
            if (this.wood) {
                this.checkWoodPressState(state, world, pos);
            }
            else {
                world.func_175656_a(pos, state.func_177226_a((IProperty)IWardOpeningBlock.WARD_OPENING, (Comparable)false));
                world.func_175685_c(pos, (Block)this, false);
                world.func_175685_c(pos.func_177972_a(((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)).func_176734_d()), (Block)this, false);
                this.playReleaseSound(world, pos);
                world.func_175704_b(pos, pos);
            }
        }
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if (!world.field_72995_K && this.wood && !(boolean)state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING)) {
            this.checkWoodPressState(state, world, pos);
        }
    }
    
    protected boolean isEntityValidForWood(final EntityArrow e, final IWardedTile owner) {
        final Entity shooter = e.field_70250_c;
        return shooter instanceof EntityLivingBase && owner.hasPermission((EntityLivingBase)shooter);
    }
    
    protected void checkWoodPressState(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null) {
            final IWardedTile warded = (IWardedTile)tile.getCapability((Capability)CapabilityWardedTile.WARDED_TILE, (EnumFacing)null);
            if (warded != null) {
                final List<? extends Entity> list = world.func_175647_a((Class)EntityArrow.class, state.func_185900_c((IBlockAccess)world, pos).func_186670_a(pos), e -> this.isEntityValidForWood(e, warded));
                final boolean powered = (boolean)state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING);
                if (!list.isEmpty() && !powered) {
                    world.func_175656_a(pos, state.func_177226_a((IProperty)IWardOpeningBlock.WARD_OPENING, (Comparable)true));
                    world.func_175685_c(pos, (Block)this, false);
                    world.func_175685_c(pos.func_177972_a(((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)).func_176734_d()), (Block)this, false);
                    world.func_175704_b(pos, pos);
                    this.playPressSound(world, pos);
                }
                else if (list.isEmpty() && powered) {
                    world.func_175656_a(pos, state.func_177226_a((IProperty)IWardOpeningBlock.WARD_OPENING, (Comparable)false));
                    world.func_175685_c(pos, (Block)this, false);
                    world.func_175685_c(pos.func_177972_a(((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)).func_176734_d()), (Block)this, false);
                    world.func_175704_b(pos, pos);
                    this.playReleaseSound(world, pos);
                }
                if (!list.isEmpty()) {
                    world.func_175684_a(new BlockPos((Vec3i)pos), (Block)this, this.func_149738_a(world));
                }
            }
        }
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)));
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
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
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)player) && super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileWardedButton();
    }
    
    static {
        AABB_DOWN_OFF = new AxisAlignedBB(0.3125, 0.875, 0.375, 0.6875, 1.0, 0.625);
        AABB_UP_OFF = new AxisAlignedBB(0.3125, 0.0, 0.375, 0.6875, 0.125, 0.625);
        AABB_NORTH_OFF = new AxisAlignedBB(0.3125, 0.375, 0.875, 0.6875, 0.625, 1.0);
        AABB_SOUTH_OFF = new AxisAlignedBB(0.3125, 0.375, 0.0, 0.6875, 0.625, 0.125);
        AABB_WEST_OFF = new AxisAlignedBB(0.875, 0.375, 0.3125, 1.0, 0.625, 0.6875);
        AABB_EAST_OFF = new AxisAlignedBB(0.0, 0.375, 0.3125, 0.125, 0.625, 0.6875);
        AABB_DOWN_ON = new AxisAlignedBB(0.3125, 0.9375, 0.375, 0.6875, 1.0, 0.625);
        AABB_UP_ON = new AxisAlignedBB(0.3125, 0.0, 0.375, 0.6875, 0.0625, 0.625);
        AABB_NORTH_ON = new AxisAlignedBB(0.3125, 0.375, 0.9375, 0.6875, 0.625, 1.0);
        AABB_SOUTH_ON = new AxisAlignedBB(0.3125, 0.375, 0.0, 0.6875, 0.625, 0.0625);
        AABB_WEST_ON = new AxisAlignedBB(0.9375, 0.375, 0.3125, 1.0, 0.625, 0.6875);
        AABB_EAST_ON = new AxisAlignedBB(0.0, 0.375, 0.3125, 0.0625, 0.625, 0.6875);
    }
}
