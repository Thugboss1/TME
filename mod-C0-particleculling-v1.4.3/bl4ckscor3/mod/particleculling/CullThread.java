// 
// Decompiled by Procyon v0.6.0
// 

package bl4ckscor3.mod.particleculling;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.util.math.Vec3d;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.ConcurrentModificationException;
import java.util.ArrayDeque;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import net.minecraft.client.particle.Particle;
import java.util.List;

public class CullThread extends Thread
{
    private double sleepOverhead;
    private final List<Particle> temporaryParticleStorage;
    
    public CullThread() {
        this.sleepOverhead = 0.0;
        this.temporaryParticleStorage = new ArrayList<Particle>();
        this.setName("Particle Culling");
        this.setDaemon(true);
    }
    
    @Override
    public void run() {
        final Minecraft mc = Minecraft.func_71410_x();
        while (!Thread.currentThread().isInterrupted()) {
            try {
                final long start = System.nanoTime();
                if (mc.field_71441_e != null) {
                    for (int i = 0; i < 4; ++i) {
                        for (int j = 0; j < 2; ++j) {
                            this.iterateParticles(mc, mc.field_71452_i.field_78876_b[i][j]);
                        }
                    }
                }
                final double d = (System.nanoTime() - start) / 1000000.0 + this.sleepOverhead;
                final long sleepTime = 10L - (long)d;
                this.sleepOverhead = d % 1.0;
                if (sleepTime <= 0L) {
                    continue;
                }
                Thread.sleep(sleepTime);
            }
            catch (final InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    private void iterateParticles(final Minecraft mc, final ArrayDeque<Particle> deque) {
        try {
            final Iterator<Particle> iterator = deque.iterator();
            while (iterator.hasNext()) {
                Particle particle;
                try {
                    particle = iterator.next();
                }
                catch (final ConcurrentModificationException | NoSuchElementException e) {
                    break;
                }
                if (particle != null) {
                    this.temporaryParticleStorage.add(particle);
                }
            }
            for (final Particle particle2 : this.temporaryParticleStorage) {
                ((CullCheck)particle2).setCulled(this.shouldCullParticle(particle2, mc));
            }
        }
        finally {
            this.temporaryParticleStorage.clear();
        }
    }
    
    private boolean shouldCullParticle(final Particle particle, final Minecraft mc) {
        try {
            if (!ParticleCulling.Configuration.cullingEnabled || (!ParticleCulling.Configuration.cullInSpectator && mc.field_71439_g.func_175149_v())) {
                return false;
            }
            final ICamera camera = ((CameraHolder)mc.field_71438_f).getCamera();
            if (camera == null || ParticleCulling.isParticleIgnored(particle.getClass())) {
                return false;
            }
            if (camera.func_78546_a(particle.func_187116_l())) {
                if (ParticleCulling.Configuration.cullBehindBlocks) {
                    final Entity entity = mc.func_175606_aa();
                    if (entity != null) {
                        return this.shouldCull(entity.field_70170_p, new Vec3d(entity.field_70165_t, entity.field_70163_u + entity.func_70047_e(), entity.field_70161_v), new Vec3d(particle.field_187126_f, particle.field_187127_g, particle.field_187128_h));
                    }
                }
                return false;
            }
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    private boolean shouldCull(final World world, final Vec3d from, final Vec3d to) {
        if (!Double.isNaN(from.field_72450_a) && !Double.isNaN(from.field_72448_b) && !Double.isNaN(from.field_72449_c) && !Double.isNaN(to.field_72450_a) && !Double.isNaN(to.field_72448_b) && !Double.isNaN(to.field_72449_c)) {
            boolean opacityCheck = false;
            int blocks = 0;
            final int toX = MathHelper.func_76128_c(to.field_72450_a);
            final int toY = MathHelper.func_76128_c(to.field_72448_b);
            final int toZ = MathHelper.func_76128_c(to.field_72449_c);
            int checkX = MathHelper.func_76128_c(from.field_72450_a);
            int checkY = MathHelper.func_76128_c(from.field_72448_b);
            int checkZ = MathHelper.func_76128_c(from.field_72449_c);
            final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(checkX, checkY, checkZ);
            IBlockState state = world.func_180495_p((BlockPos)pos);
            Block block = state.func_177230_c();
            if (state.func_185890_d((IBlockAccess)world, (BlockPos)pos) != Block.field_185506_k && block.func_176209_a(state, false) && state.func_185910_a(world, (BlockPos)pos, from, to) != null) {
                ++blocks;
                opacityCheck = (opacityCheck || ParticleCulling.Configuration.cullBehindGlass || (state.func_185917_h() && state.func_185914_p()));
            }
            int maxIterations = 50;
            while (maxIterations-- >= 0) {
                if (checkX == toX && checkY == toY && checkZ == toZ) {
                    return opacityCheck && ++blocks > ParticleCulling.Configuration.blockBuffer;
                }
                boolean wasXChanged = true;
                boolean wasYChanged = true;
                boolean wasZChanged = true;
                double d0 = 999.0;
                double d2 = 999.0;
                double d3 = 999.0;
                if (toX > checkX) {
                    d0 = checkX + 1.0;
                }
                else if (toX < checkX) {
                    d0 = checkX + 0.0;
                }
                else {
                    wasXChanged = false;
                }
                if (toY > checkY) {
                    d2 = checkY + 1.0;
                }
                else if (toY < checkY) {
                    d2 = checkY + 0.0;
                }
                else {
                    wasYChanged = false;
                }
                if (toZ > checkZ) {
                    d3 = checkZ + 1.0;
                }
                else if (toZ < checkZ) {
                    d3 = checkZ + 0.0;
                }
                else {
                    wasZChanged = false;
                }
                double d4 = 999.0;
                double d5 = 999.0;
                double d6 = 999.0;
                final double d7 = to.field_72450_a - from.field_72450_a;
                final double d8 = to.field_72448_b - from.field_72448_b;
                final double d9 = to.field_72449_c - from.field_72449_c;
                if (wasXChanged) {
                    d4 = (d0 - from.field_72450_a) / d7;
                }
                if (wasYChanged) {
                    d5 = (d2 - from.field_72448_b) / d8;
                }
                if (wasZChanged) {
                    d6 = (d3 - from.field_72449_c) / d9;
                }
                if (d4 == -0.0) {
                    d4 = -1.0E-4;
                }
                if (d5 == -0.0) {
                    d5 = -1.0E-4;
                }
                if (d6 == -0.0) {
                    d6 = -1.0E-4;
                }
                EnumFacing facing;
                if (d4 < d5 && d4 < d6) {
                    facing = ((toX > checkX) ? EnumFacing.WEST : EnumFacing.EAST);
                    from.field_72450_a = d0;
                    from.field_72448_b += d8 * d4;
                    from.field_72449_c += d9 * d4;
                }
                else if (d5 < d6) {
                    facing = ((toY > checkY) ? EnumFacing.DOWN : EnumFacing.UP);
                    from.field_72450_a += d7 * d5;
                    from.field_72448_b = d2;
                    from.field_72449_c += d9 * d5;
                }
                else {
                    facing = ((toZ > checkZ) ? EnumFacing.NORTH : EnumFacing.SOUTH);
                    from.field_72450_a += d7 * d6;
                    from.field_72448_b += d8 * d6;
                    from.field_72449_c = d3;
                }
                checkX = MathHelper.func_76128_c(from.field_72450_a) - ((facing == EnumFacing.EAST) ? 1 : 0);
                checkY = MathHelper.func_76128_c(from.field_72448_b) - ((facing == EnumFacing.UP) ? 1 : 0);
                checkZ = MathHelper.func_76128_c(from.field_72449_c) - ((facing == EnumFacing.SOUTH) ? 1 : 0);
                pos.func_181079_c(checkX, checkY, checkZ);
                state = world.func_180495_p((BlockPos)pos);
                block = state.func_177230_c();
                if (state.func_185904_a() != Material.field_151567_E && (state.func_185890_d((IBlockAccess)world, (BlockPos)pos) == Block.field_185506_k || !block.func_176209_a(state, false) || state.func_185910_a(world, (BlockPos)pos, from, to) == null)) {
                    continue;
                }
                opacityCheck = (opacityCheck || ParticleCulling.Configuration.cullBehindGlass || (state.func_185917_h() && state.func_185914_p()));
                if (++blocks > ParticleCulling.Configuration.blockBuffer) {
                    return opacityCheck;
                }
            }
            return opacityCheck && blocks > ParticleCulling.Configuration.blockBuffer;
        }
        return false;
    }
}
