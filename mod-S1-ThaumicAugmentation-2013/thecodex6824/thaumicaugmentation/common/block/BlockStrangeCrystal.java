// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import thaumcraft.client.fx.particles.FXGeneric;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Random;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.api.ThaumcraftApiHelper;
import thecodex6824.thaumicaugmentation.api.aspect.AspectUtil;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.BlockFaceShape;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.block.SoundType;
import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.common.block.trait.IStoredBlockstate;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockStrangeCrystal extends BlockTABase implements IDirectionalBlock, IItemBlockProvider
{
    protected static final AxisAlignedBB DOWN_BOX;
    protected static final AxisAlignedBB EAST_BOX;
    protected static final AxisAlignedBB NORTH_BOX;
    protected static final AxisAlignedBB SOUTH_BOX;
    protected static final AxisAlignedBB UP_BOX;
    protected static final AxisAlignedBB WEST_BOX;
    
    public BlockStrangeCrystal() {
        super(Material.field_151592_s);
        this.func_149711_c(0.25f);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.UP));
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
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)IDirectionalBlock.DIRECTION }).add(new IUnlistedProperty[] { IStoredBlockstate.BLOCKSTATE }).build();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)EnumFacing.func_82600_a(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)).func_176745_a();
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final BlockPos check = pos.func_177972_a(((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)).func_176734_d());
        final IBlockState toStore = world.func_180495_p(check);
        return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)IStoredBlockstate.BLOCKSTATE, (Object)(toStore.func_177230_c().isAir(toStore, world, check) ? TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.STONE_CRUSTED) : toStore));
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)facing);
    }
    
    public boolean func_176198_a(final World world, final BlockPos pos, final EnumFacing side) {
        final BlockPos test = pos.func_177972_a(side.func_176734_d());
        return world.func_180495_p(test).isSideSolid((IBlockAccess)world, test, side);
    }
    
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        switch ((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)) {
            case DOWN: {
                return BlockStrangeCrystal.DOWN_BOX;
            }
            case EAST: {
                return BlockStrangeCrystal.EAST_BOX;
            }
            case NORTH: {
                return BlockStrangeCrystal.NORTH_BOX;
            }
            case SOUTH: {
                return BlockStrangeCrystal.SOUTH_BOX;
            }
            case WEST: {
                return BlockStrangeCrystal.WEST_BOX;
            }
            default: {
                return BlockStrangeCrystal.UP_BOX;
            }
        }
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)IDirectionalBlock.DIRECTION, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)));
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return 15;
    }
    
    public int getLightOpacity(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return 0;
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return null;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149637_q(final IBlockState state) {
        return false;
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
    
    public boolean func_149751_l(final IBlockState state) {
        return true;
    }
    
    public SoundType getSoundType(final IBlockState state, final World world, final BlockPos pos, @Nullable final Entity entity) {
        return SoundsTC.CRYSTAL;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : BlockStrangeCrystal.RANDOM;
        for (int i = 0; i < rand.nextInt(3) + ((fortune > 0) ? rand.nextInt(fortune) : 0) + 1; ++i) {
            drops.add((Object)ThaumcraftApiHelper.makeCrystal(AspectUtil.getRandomAspect(rand)));
        }
        int special = 50;
        if (fortune > 0) {
            special /= fortune;
        }
        if (rand.nextInt(Math.max(special, 1)) == 0) {
            drops.add((Object)new ItemStack(ItemsTC.curio, 1, 0));
        }
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final EnumFacing dir = ((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)).func_176734_d();
        if (!world.func_180495_p(pos.func_177972_a(dir)).isSideSolid((IBlockAccess)world, pos.func_177972_a(dir), dir.func_176734_d())) {
            world.func_175698_g(pos);
            this.func_176226_b(world, pos, state, 0);
        }
        else if (fromPos.equals((Object)pos.func_177972_a(dir))) {
            world.func_175704_b(pos, pos);
        }
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return true;
    }
    
    protected ItemStack func_180643_i(final IBlockState state) {
        return new ItemStack(Item.func_150898_a((Block)this), 1, 0);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        final FXGeneric fx = new FXGeneric(world, (double)(pos.func_177958_n() + rand.nextFloat()), (double)(pos.func_177956_o() + rand.nextFloat()), (double)(pos.func_177952_p() + rand.nextFloat()), 0.0, 0.0, 0.0);
        fx.func_187114_a(40 + rand.nextInt(21));
        fx.func_70538_b(0.8f, 0.8f, 0.8f);
        fx.setAlphaF(new float[] { 0.0f, 0.6f, 0.6f, 0.0f });
        fx.setGridSize(64);
        fx.setParticles(512, 16, 1);
        fx.setScale(new float[] { 1.0f, 0.5f });
        fx.setLoop(true);
        fx.setNoClip(false);
        fx.setWind(0.001);
        fx.setGravity(0.03f);
        fx.setRandomMovementScale(0.0025f, 0.0f, 0.0025f);
        ParticleEngine.addEffect(world, (Particle)fx);
    }
    
    static {
        DOWN_BOX = new AxisAlignedBB(0.125, 0.25, 0.125, 0.875, 1.0, 0.875);
        EAST_BOX = new AxisAlignedBB(0.0, 0.125, 0.125, 0.75, 0.875, 0.875);
        NORTH_BOX = new AxisAlignedBB(0.125, 0.125, 0.25, 0.875, 0.875, 1.0);
        SOUTH_BOX = new AxisAlignedBB(0.125, 0.125, 0.0, 0.875, 0.875, 0.75);
        UP_BOX = new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 0.75, 0.875);
        WEST_BOX = new AxisAlignedBB(0.25, 0.125, 0.125, 1.0, 0.875, 0.875);
    }
}
