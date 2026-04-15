// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import mekanism.api.lasers.ILaserReceptor;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import net.minecraft.util.math.Vec3d;
import mekanism.common.config.MekanismConfig;
import mekanism.api.Pos3D;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;

public class LaserManager
{
    public static LaserInfo fireLaser(final TileEntity from, final EnumFacing direction, final double energy, final World world) {
        return fireLaser(new Pos3D(from).centre().translate(direction, 0.501), direction, energy, world);
    }
    
    public static LaserInfo fireLaser(final Pos3D from, final EnumFacing direction, final double energy, final World world) {
        Pos3D to = from.clone().translate(direction, MekanismConfig.current().general.laserRange.val() - 0.002);
        final RayTraceResult mop = world.func_72933_a((Vec3d)from, (Vec3d)to);
        if (mop != null) {
            to = new Pos3D(mop.field_72307_f);
            final Coord4D toCoord = new Coord4D(mop.func_178782_a(), world);
            final TileEntity tile = toCoord.getTileEntity((IBlockAccess)world);
            if (isReceptor(tile, mop.field_178784_b)) {
                final ILaserReceptor receptor = getReceptor(tile, mop.field_178784_b);
                if (!receptor.canLasersDig()) {
                    receptor.receiveLaserEnergy(energy, mop.field_178784_b);
                }
            }
        }
        from.translateExcludingSide(direction, -0.1);
        to.translateExcludingSide(direction, 0.1);
        boolean foundEntity = false;
        for (final Entity e : world.func_72872_a((Class)Entity.class, Pos3D.getAABB(from, to))) {
            foundEntity = true;
            if (!e.func_70045_F()) {
                e.func_70015_d((int)(energy / 1000.0));
            }
            if (energy > 256.0) {
                e.func_70097_a(DamageSource.field_76377_j, (float)energy / 1000.0f);
            }
        }
        return new LaserInfo(mop, foundEntity);
    }
    
    public static List<ItemStack> breakBlock(final Coord4D blockCoord, final boolean dropAtBlock, final World world, final BlockPos laserPos) {
        if (!MekanismConfig.current().general.aestheticWorldDamage.val()) {
            return null;
        }
        final IBlockState state = blockCoord.getBlockState((IBlockAccess)world);
        final Block blockHit = state.func_177230_c();
        final EntityPlayer dummy = Mekanism.proxy.getDummyPlayer((WorldServer)world, laserPos).get();
        final BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(world, blockCoord.getPos(), state, dummy);
        MinecraftForge.EVENT_BUS.post((Event)event);
        if (event.isCanceled()) {
            return null;
        }
        NonNullList<ItemStack> ret = null;
        if (dropAtBlock) {
            blockHit.func_176226_b(world, blockCoord.getPos(), state, 0);
        }
        else {
            ret = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            blockHit.getDrops((NonNullList)ret, (IBlockAccess)world, blockCoord.getPos(), state, 0);
        }
        blockHit.func_180663_b(world, blockCoord.getPos(), state);
        world.func_175698_g(blockCoord.getPos());
        world.func_175718_b(2001, blockCoord.getPos(), Block.func_176210_f(state));
        return (List<ItemStack>)ret;
    }
    
    public static RayTraceResult fireLaserClient(final TileEntity from, final EnumFacing direction, final double energy, final World world) {
        return fireLaserClient(new Pos3D(from).centre().translate(direction, 0.501), direction, energy, world);
    }
    
    public static RayTraceResult fireLaserClient(final Pos3D from, final EnumFacing direction, final double energy, final World world) {
        Pos3D to = from.clone().translate(direction, MekanismConfig.current().general.laserRange.val() - 0.002);
        final RayTraceResult mop = world.func_72933_a((Vec3d)from, (Vec3d)to);
        if (mop != null) {
            to = new Pos3D(mop.field_72307_f);
        }
        from.translate(direction, -0.501);
        Mekanism.proxy.renderLaser(world, from, to, direction, energy);
        return mop;
    }
    
    public static boolean isReceptor(final TileEntity tile, final EnumFacing side) {
        return CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.LASER_RECEPTOR_CAPABILITY, side);
    }
    
    public static ILaserReceptor getReceptor(final TileEntity tile, final EnumFacing side) {
        return CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.LASER_RECEPTOR_CAPABILITY, side);
    }
    
    public static class LaserInfo
    {
        public RayTraceResult movingPos;
        public boolean foundEntity;
        
        public LaserInfo(final RayTraceResult mop, final boolean b) {
            this.movingPos = mop;
            this.foundEntity = b;
        }
    }
}
