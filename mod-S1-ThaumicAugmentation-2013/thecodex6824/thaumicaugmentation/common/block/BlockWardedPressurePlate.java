// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import thecodex6824.thaumicaugmentation.common.tile.TileWardedPressurePlate;
import thecodex6824.thaumicaugmentation.api.ward.WardHelper;
import net.minecraft.block.material.EnumPushReaction;
import com.google.common.base.Predicate;
import net.minecraft.block.state.BlockFaceShape;
import java.util.Iterator;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.tile.CapabilityWardedTile;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.EntityLivingBase;
import java.util.ArrayDeque;
import java.util.HashSet;
import thecodex6824.thaumicaugmentation.api.ward.tile.IWardedTile;
import net.minecraft.entity.Entity;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import thecodex6824.thaumicaugmentation.common.util.BitUtil;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockPressurePlate;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.api.block.property.IWardParticles;
import thecodex6824.thaumicaugmentation.api.block.property.IUnwardableBlock;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.block.property.IWardOpeningBlock;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockWardedPressurePlate extends BlockTABase implements IWardOpeningBlock, IItemBlockProvider, IUnwardableBlock, IWardParticles
{
    protected static final AxisAlignedBB PRESSED_AABB;
    protected static final AxisAlignedBB UNPRESSED_AABB;
    protected static final AxisAlignedBB PRESSURE_AABB;
    protected final BlockPressurePlate.Sensitivity sens;
    
    public BlockWardedPressurePlate(final Material material, final BlockPressurePlate.Sensitivity sensitivity, final SoundType sound) {
        super(material);
        this.sens = sensitivity;
        this.func_149672_a(sound);
        this.func_149722_s();
        this.func_149752_b(2.1267647E37f);
        this.func_149675_a(true);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IWardOpeningBlock.WARD_OPENING, (Comparable)false));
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
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IWardOpeningBlock.WARD_OPENING });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING)) ? 1 : 0;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)IWardOpeningBlock.WARD_OPENING, (Comparable)BitUtil.isBitSet(meta, 0));
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING) ? BlockWardedPressurePlate.PRESSED_AABB : BlockWardedPressurePlate.UNPRESSED_AABB;
    }
    
    public int func_149738_a(final World worldIn) {
        return 20;
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return null;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176205_b(final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public boolean func_181623_g() {
        return true;
    }
    
    protected void playPressSound(final World world, final BlockPos pos) {
        if (this.field_149764_J == Material.field_151575_d) {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187885_gS, SoundCategory.BLOCKS, 0.3f, 0.6f);
        }
        else {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187839_fV, SoundCategory.BLOCKS, 0.3f, 0.6f);
        }
    }
    
    protected void playReleaseSound(final World world, final BlockPos pos) {
        if (this.field_149764_J == Material.field_151575_d) {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187883_gR, SoundCategory.BLOCKS, 0.3f, 0.5f);
        }
        else {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187837_fU, SoundCategory.BLOCKS, 0.3f, 0.5f);
        }
    }
    
    public void func_180645_a(final World worldIn, final BlockPos pos, final IBlockState state, final Random random) {
    }
    
    protected boolean isEntityValid(final Entity firstEntity, final IWardedTile owner) {
        final HashSet<Entity> visited = new HashSet<Entity>();
        final ArrayDeque<Entity> toCheck = new ArrayDeque<Entity>();
        toCheck.add(firstEntity);
        do {
            final Entity e = toCheck.pop();
            if (!visited.contains(e)) {
                visited.add(e);
                if (e instanceof EntityLivingBase && owner.hasPermission((EntityLivingBase)e)) {
                    return true;
                }
                if (e instanceof EntityArrow && ((EntityArrow)e).field_70250_c != null) {
                    toCheck.add(((EntityArrow)e).field_70250_c);
                }
                else if (e instanceof EntityThrowable && ((EntityThrowable)e).field_70192_c != null) {
                    toCheck.add((Entity)((EntityThrowable)e).field_70192_c);
                }
                else {
                    if (!(e instanceof EntityFireball) || ((EntityFireball)e).field_70235_a == null) {
                        continue;
                    }
                    toCheck.add((Entity)((EntityFireball)e).field_70235_a);
                }
            }
        } while (!toCheck.isEmpty());
        return false;
    }
    
    protected boolean shouldBePressed(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null) {
            final IWardedTile warded = (IWardedTile)tile.getCapability((Capability)CapabilityWardedTile.WARDED_TILE, (EnumFacing)null);
            if (warded != null) {
                List<Entity> list = null;
                if (this.sens == BlockPressurePlate.Sensitivity.EVERYTHING) {
                    list = world.func_175647_a((Class)Entity.class, BlockWardedPressurePlate.PRESSURE_AABB.func_186670_a(pos), e -> this.isEntityValid(e, warded));
                }
                else {
                    list = world.func_175647_a((Class)EntityLivingBase.class, BlockWardedPressurePlate.PRESSURE_AABB.func_186670_a(pos), e -> this.isEntityValid(e, warded));
                }
                for (final Entity e : list) {
                    if (!e.func_145773_az()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    protected void updateState(final World world, final BlockPos pos, final IBlockState state) {
        final boolean wasPressed = (boolean)state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING);
        final boolean isPressed = this.shouldBePressed(world, pos, state);
        if (wasPressed != isPressed) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)IWardOpeningBlock.WARD_OPENING, (Comparable)isPressed), 2);
            world.func_175685_c(pos, (Block)this, false);
            world.func_175704_b(pos, pos);
        }
        if (!isPressed && wasPressed) {
            this.playReleaseSound(world, pos);
        }
        else if (isPressed && !wasPressed) {
            this.playPressSound(world, pos);
        }
        if (isPressed) {
            world.func_175684_a(pos, (Block)this, this.func_149738_a(world));
        }
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (!world.field_72995_K && (boolean)state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING)) {
            this.updateState(world, pos, state);
        }
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        if (!world.field_72995_K && !(boolean)state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING)) {
            this.updateState(world, pos, state);
        }
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        if (state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING)) {
            world.func_175685_c(pos, (Block)this, false);
        }
        super.func_180663_b(world, pos, state);
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING) ? 15 : 0;
    }
    
    public int func_176211_b(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        if (side == EnumFacing.UP) {
            return state.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING) ? 15 : 0;
        }
        return 0;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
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
        return new TileWardedPressurePlate();
    }
    
    static {
        PRESSED_AABB = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.03125, 0.9375);
        UNPRESSED_AABB = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.0625, 0.9375);
        PRESSURE_AABB = new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 0.25, 0.875);
    }
}
