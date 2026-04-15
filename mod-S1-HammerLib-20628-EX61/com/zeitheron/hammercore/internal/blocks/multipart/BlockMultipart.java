// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.blocks.multipart;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.BlockEvent;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.WorldServer;
import java.util.Iterator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.raytracer.RayTracer;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.util.EnumActionResult;
import com.zeitheron.hammercore.api.multipart.ItemBlockMultipartProvider;
import net.minecraft.util.EnumHand;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.SoundType;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.hammercore.api.multipart.MultipartSignature;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import com.zeitheron.hammercore.api.inconnect.InConnectAPI;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.utils.math.vec.Cuboid6;
import com.zeitheron.hammercore.api.blocks.INoBlockstate;
import com.zeitheron.hammercore.api.ITileBlock;
import com.zeitheron.hammercore.api.INoItemBlock;
import com.zeitheron.hammercore.api.mhb.ICubeManager;
import net.minecraft.block.ITileEntityProvider;
import com.zeitheron.hammercore.api.mhb.BlockTraceable;

public class BlockMultipart extends BlockTraceable implements ITileEntityProvider, ICubeManager, INoItemBlock, ITileBlock<TileMultipart>, INoBlockstate
{
    private static final Cuboid6[] EMPTY_CUBOID_ARRAY;
    
    public BlockMultipart() {
        super(Material.field_151573_f);
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_149663_c("multipart");
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return InConnectAPI.makeExtendedPositionedState(world, pos, state);
    }
    
    public Class<TileMultipart> getTileClass() {
        return TileMultipart.class;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileMultipart tmp = Cast.cast(world.func_175625_s(pos));
        final Cuboid6 cbd = this.getCuboidFromPlayer(player, pos);
        if (tmp != null && cbd != null) {
            final MultipartSignature signature = tmp.getSignature(cbd.center().toVec3d());
            if (signature != null) {
                return signature.getPickBlock(player);
            }
        }
        return super.getPickBlock(state, target, world, pos, player);
    }
    
    @Override
    public AxisAlignedBB getFullBoundingBox(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return BlockMultipart.field_185505_j;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public SoundType getSoundType(final IBlockState state, final World world, final BlockPos pos, final Entity entity) {
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            final Cuboid6 cbd = this.getCuboidFromPlayer(player, pos);
            final TileMultipart tmp = Cast.cast(world.func_175625_s(pos), TileMultipart.class);
            if (tmp != null && cbd != null) {
                final MultipartSignature s = tmp.getSignature(cbd.center().toVec3d());
                if (s.getState() != null) {
                    return s.getSoundType(player);
                }
            }
        }
        return super.getSoundType(state, world, pos, entity);
    }
    
    public boolean func_149662_c(final IBlockState p_isOpaqueCube_1_) {
        return false;
    }
    
    public boolean func_149721_r(final IBlockState p_isOpaqueCube_1_) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState p_isFullCube_1_) {
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return false;
    }
    
    public int getLightOpacity(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return 0;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileMultipart();
    }
    
    public Cuboid6[] getCuboids(final World world, final BlockPos pos, final IBlockState state) {
        final TileMultipart tmp = Cast.cast(world.func_175625_s(pos), TileMultipart.class);
        return (tmp != null) ? tmp.getCuboids() : BlockMultipart.EMPTY_CUBOID_ARRAY;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileMultipart tmp = Cast.cast(world.func_175625_s(pos), TileMultipart.class);
        return (tmp != null) ? tmp.getLightLevel() : 0;
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return false;
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    @Override
    public boolean onBoxActivated(final int boxID, final Cuboid6 box, final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final Cuboid6 cbd = this.getCuboidFromPlayer(playerIn, pos);
        final TileMultipart tmp = Cast.cast(worldIn.func_175625_s(pos), TileMultipart.class);
        final boolean activated = tmp != null && tmp.onBoxActivated(boxID, cbd, worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
        if (!activated) {
            final ItemStack stack = playerIn.func_184586_b(hand);
            if (stack.func_77973_b() instanceof ItemBlockMultipartProvider) {
                final EnumActionResult r = stack.func_77973_b().func_180614_a(playerIn, worldIn, pos, hand, facing, hitX + 1.0f, hitY, hitZ);
                if (r == EnumActionResult.SUCCESS) {
                    playerIn.func_184609_a(hand);
                }
            }
        }
        return activated;
    }
    
    public float func_180647_a(final IBlockState state, final EntityPlayer player, final World worldIn, final BlockPos pos) {
        final Cuboid6 cbd = this.getCuboidFromPlayer(player, pos);
        final TileMultipart tmp = Cast.cast(worldIn.func_175625_s(pos), TileMultipart.class);
        if (tmp != null && cbd != null) {
            final MultipartSignature signature = tmp.getSignature(cbd.center().toVec3d());
            return signature.getHardness(player);
        }
        return 0.0f;
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final TileMultipart tmp = Cast.cast(blockAccess.func_175625_s(pos), TileMultipart.class);
        return (tmp != null) ? tmp.getWeakPower(side) : 0;
    }
    
    public int func_176211_b(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final TileMultipart tmp = Cast.cast(blockAccess.func_175625_s(pos), TileMultipart.class);
        return (tmp != null) ? tmp.getStrongPower(side) : 0;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addHitEffects(final IBlockState state, final World world, final RayTraceResult target, final ParticleManager manager) {
        final TileMultipart tmp = Cast.cast(world.func_175625_s(target.func_178782_a()), TileMultipart.class);
        final Cuboid6 cbd = this.getCuboidFromRTR(world, com.zeitheron.hammercore.raytracer.RayTracer.retrace(HammerCore.renderProxy.getClientPlayer()));
        if (tmp != null && cbd != null) {
            final MultipartSignature signature = tmp.getSignature(cbd.aabb().func_189972_c());
            if (signature != null) {
                signature.addHitEffects(world, target, manager);
            }
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addDestroyEffects(final World world, final BlockPos pos, final ParticleManager manager) {
        final TileMultipart tmp = Cast.cast(world.func_175625_s(pos), TileMultipart.class);
        if (tmp != null) {
            for (final MultipartSignature s : tmp.signatures()) {
                s.addDestroyEffects(world, pos, manager);
            }
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addLandingEffects(final IBlockState state, final WorldServer worldObj, final BlockPos blockPosition, final IBlockState iblockstate, final EntityLivingBase entity, final int numberOfParticles) {
        return true;
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileMultipart tmp = Cast.cast(world.func_175625_s(pos), TileMultipart.class);
        if (tmp != null) {
            for (final MultipartSignature s : tmp.signatures()) {
                if (s != null && s.canConnectRedstone(side)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean canCreatureSpawn(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return false;
    }
    
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        return new ArrayList<ItemStack>();
    }
    
    public void func_180653_a(final World worldIn, final BlockPos pos, final IBlockState state, final float chance, final int fortune) {
        final TileMultipart tmp = Cast.cast(worldIn.func_175625_s(pos), TileMultipart.class);
        if (!worldIn.field_72995_K && tmp != null) {
            for (final MultipartSignature s : tmp.signatures()) {
                tmp.removeMultipart(s, true);
            }
        }
    }
    
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        final TileMultipart tmp = Cast.cast(worldIn.func_175625_s(pos), TileMultipart.class);
        if (tmp != null) {
            tmp.randomDisplayTick(rand);
        }
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
        final TileMultipart tmp = Cast.cast(world.func_175625_s(pos), TileMultipart.class);
        if (tmp != null) {
            for (final MultipartSignature sign : tmp.signatures()) {
                sign.onNeighborChange(world, pos, neighbor);
            }
        }
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
        worldIn.func_175713_t(pos);
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void tryBreakBlock(final BlockEvent.BreakEvent evt) {
        if (evt.getState().func_177230_c() == this) {
            final TileMultipart tmp = Cast.cast(evt.getWorld().func_175625_s(evt.getPos()), TileMultipart.class);
            if (tmp != null) {
                if (evt.getWorld().field_72995_K) {
                    evt.setCanceled(true);
                }
                final Cuboid6 cbd = this.getCuboidFromPlayer(evt.getPlayer(), evt.getPos());
                if (cbd != null) {
                    final MultipartSignature signature = tmp.getSignature(cbd.center().toVec3d());
                    if (signature != null) {
                        tmp.removeMultipart(signature, !evt.getPlayer().field_71075_bZ.field_75098_d);
                        evt.setCanceled(true);
                    }
                }
            }
        }
    }
    
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int id, final int param) {
        super.func_189539_a(state, worldIn, pos, id, param);
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(id, param);
    }
    
    static {
        EMPTY_CUBOID_ARRAY = new Cuboid6[0];
    }
}
