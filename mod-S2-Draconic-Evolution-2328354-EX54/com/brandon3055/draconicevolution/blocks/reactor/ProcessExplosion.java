// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.reactor;

import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import com.brandon3055.brandonscore.lib.DelayedExecutor;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.brandon3055.draconicevolution.DraconicEvolution;
import com.brandon3055.draconicevolution.network.PacketExplosionFX;
import java.util.Collection;
import com.brandon3055.draconicevolution.lib.ExplosionHelper;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import codechicken.lib.math.MathHelper;
import com.brandon3055.brandonscore.utils.SimplexNoise;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.init.Blocks;
import com.brandon3055.draconicevolution.utils.LogHelper;
import java.util.Arrays;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import com.brandon3055.brandonscore.lib.ShortPos;
import java.util.LinkedList;
import java.util.HashSet;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.DamageSource;
import com.brandon3055.brandonscore.handlers.IProcess;

public class ProcessExplosion implements IProcess
{
    public static DamageSource fusionExplosion;
    public final Vec3D origin;
    private final WorldServer world;
    private final MinecraftServer server;
    private final int minimumDelay;
    public double[] angularResistance;
    public boolean isDead;
    public int radius;
    public int maxRadius;
    public double circumference;
    public double meanResistance;
    protected boolean calculationComplete;
    protected boolean detonated;
    protected long startTime;
    protected long calcWait;
    public boolean lava;
    public HashSet<Integer> blocksToUpdate;
    public LinkedList<HashSet<Integer>> destroyedBlocks;
    public HashSet<Integer> lavaPositions;
    public HashSet<Integer> destroyedCache;
    public HashSet<Integer> scannedCache;
    public ShortPos shortPos;
    private IBlockState lavaState;
    
    public ProcessExplosion(final BlockPos origin, final int radius, final WorldServer world, final int minimumDelayTime) {
        this.isDead = false;
        this.radius = 0;
        this.circumference = 0.0;
        this.meanResistance = 0.0;
        this.calculationComplete = false;
        this.detonated = false;
        this.startTime = -1L;
        this.calcWait = 0L;
        this.lava = true;
        this.blocksToUpdate = new HashSet<Integer>();
        this.destroyedBlocks = new LinkedList<HashSet<Integer>>();
        this.lavaPositions = new HashSet<Integer>();
        this.destroyedCache = new HashSet<Integer>();
        this.scannedCache = new HashSet<Integer>();
        this.origin = Vec3D.getCenter(origin);
        this.shortPos = new ShortPos(origin);
        this.world = world;
        this.server = world.func_73046_m();
        this.minimumDelay = minimumDelayTime;
        Arrays.fill(this.angularResistance = new double[121], 100.0);
        LogHelper.info((Object)("Explosion Calculation Started for " + radius + " Block radius detonation!"));
        this.maxRadius = radius;
        this.lavaState = Blocks.field_150356_k.func_176223_P();
        LogHelper.dev(FluidRegistry.isFluidRegistered("pyrotheum"));
        if (FluidRegistry.isFluidRegistered("pyrotheum")) {
            final Fluid pyro = FluidRegistry.getFluid("pyrotheum");
            if (pyro.canBePlacedInWorld()) {
                this.lavaState = pyro.getBlock().func_176223_P();
            }
        }
    }
    
    public void updateProcess() {
        this.server.field_175591_ab = MinecraftServer.func_130071_aq();
        if (this.startTime == -1L) {
            this.startTime = System.currentTimeMillis();
        }
        if (this.calcWait > 0L) {
            --this.calcWait;
            return;
        }
        if (!this.calculationComplete) {
            long t = System.currentTimeMillis();
            this.updateCalculation();
            t = System.currentTimeMillis() - t;
            this.calcWait = t / 40L;
            LogHelper.dev((Object)("Calculation Progress: " + Utils.round(this.radius / (double)this.maxRadius * 100.0, 100.0) + "% " + Runtime.getRuntime().freeMemory() / 1000000L));
            if (this.calcWait > 0L) {
                LogHelper.dev((Object)("Explosion Calc loop took " + t + "ms! Waiting " + this.calcWait + " ticks before continuing"));
            }
        }
        else if (this.minimumDelay == -1) {
            this.isDead = true;
        }
        else if ((System.currentTimeMillis() - this.startTime) / 1000L >= this.minimumDelay) {
            this.detonate();
        }
    }
    
    public void updateCalculation() {
        final BlockPos originPos = this.origin.getPos();
        final double maxCoreHeight = 20.0 * (this.maxRadius / 150.0);
        final Vec3D posVecUp = new Vec3D();
        final Vec3D posVecDown = new Vec3D();
        for (int x = originPos.func_177958_n() - this.radius; x < originPos.func_177958_n() + this.radius; ++x) {
            for (int z = originPos.func_177952_p() - this.radius; z < originPos.func_177952_p() + this.radius; ++z) {
                final double dist = Utils.getDistanceAtoB((double)x, (double)z, (double)originPos.func_177958_n(), (double)originPos.func_177952_p());
                if (dist < this.radius && dist >= this.radius - 1) {
                    posVecUp.set(x + 0.5, this.origin.y, z + 0.5);
                    final double radialAngle = this.getRadialAngle(posVecUp);
                    final double radialResistance = this.getRadialResistance(radialAngle);
                    final double angularLoad = this.meanResistance / radialResistance * 1.0;
                    final double radialPos = 1.0 - this.radius / (double)this.maxRadius;
                    double coreFalloff = Math.max(0.0, (radialPos - 0.8) * 5.0);
                    coreFalloff = 1.0 - (1.0 - coreFalloff) * (1.0 - coreFalloff) * (1.0 - coreFalloff);
                    final double coreHeight = coreFalloff * maxCoreHeight;
                    double edgeNoise = Math.max(0.0, (-radialPos + 0.2) * 5.0);
                    final double edgeScatter = edgeNoise * this.world.field_73012_v.nextInt(10);
                    final double sim = SimplexNoise.noise(x / 50.0, z / 50.0);
                    edgeNoise = 1.0 + Math.abs(sim) * edgeNoise * 8.0;
                    final double power = 10000.0 * radialPos * radialPos * radialPos * angularLoad * edgeNoise + edgeScatter;
                    double heightUp = 20.0 + (5.0 + this.radius / 10.0) * angularLoad;
                    double heightDown = coreHeight + (5.0 + this.radius / 10.0) * angularLoad * (1.0 - coreFalloff);
                    heightDown += Math.abs(sim) * 4.0 + this.world.field_73012_v.nextDouble();
                    heightUp += Math.abs(sim) * 4.0 + this.world.field_73012_v.nextDouble();
                    posVecDown.set(posVecUp);
                    double resist = this.trace(posVecUp, power, (int)heightUp * 3, 1, 0.0, 0);
                    resist += this.trace(posVecDown.subtract(0.0, 1.0, 0.0), power, (int)heightDown, -1, 0.0, 0);
                    resist *= 1.0 / angularLoad;
                    if (radialPos < 0.8) {
                        this.addRadialResistance(radialAngle, resist);
                    }
                }
            }
        }
        this.recalcResist();
        ++this.radius;
        this.circumference = 6.283185307179586 * this.radius;
        this.destroyedBlocks.add(this.destroyedCache);
        this.destroyedCache = new HashSet<Integer>();
        this.scannedCache = new HashSet<Integer>();
        if (this.radius >= this.maxRadius) {
            LogHelper.dev((Object)"Explosion Calculation Completed!");
            this.calculationComplete = true;
        }
    }
    
    private void recalcResist() {
        double total = 0.0;
        for (final double resist : this.angularResistance) {
            total += resist;
        }
        this.meanResistance = total / this.angularResistance.length;
    }
    
    public double getRadialAngle(final Vec3D pos) {
        double theta = Math.atan2(pos.x - this.origin.x, this.origin.z - pos.z);
        if (theta < 0.0) {
            theta += 6.283185307179586;
        }
        return theta / 6.283185307179586 * this.angularResistance.length;
    }
    
    public double getRadialResistance(final double radialPos) {
        int min = MathHelper.floor(radialPos);
        if (min >= this.angularResistance.length) {
            min -= this.angularResistance.length;
        }
        int max = MathHelper.ceil(radialPos);
        if (max >= this.angularResistance.length) {
            max -= this.angularResistance.length;
        }
        final double delta = radialPos - min;
        return this.angularResistance[min] * (1.0 - delta) + this.angularResistance[max] * delta;
    }
    
    public void addRadialResistance(final double radialPos, final double power) {
        int min = MathHelper.floor(radialPos);
        if (min >= this.angularResistance.length) {
            min -= this.angularResistance.length;
        }
        int max = MathHelper.ceil(radialPos);
        if (max >= this.angularResistance.length) {
            max -= this.angularResistance.length;
        }
        final double delta = radialPos - min;
        final double[] angularResistance = this.angularResistance;
        final int n = min;
        angularResistance[n] += power * (1.0 - delta);
        final double[] angularResistance2 = this.angularResistance;
        final int n2 = max;
        angularResistance2[n2] += power * delta;
    }
    
    private double trace(final Vec3D posVec, double power, int dist, final int traceDir, double totalResist, int travel) {
        if (dist > 100) {
            dist = 100;
        }
        if (dist <= 0 || power <= 0.0 || posVec.y < 0.0 || posVec.y > 255.0) {
            return totalResist;
        }
        --dist;
        ++travel;
        final Integer iPos = this.shortPos.getIntPos(posVec);
        if (this.scannedCache.contains(iPos) || this.destroyedCache.contains(iPos)) {
            posVec.add(0.0, (double)traceDir, 0.0);
            return this.trace(posVec, power, dist, traceDir, totalResist, travel);
        }
        final BlockPos pos = posVec.getPos();
        double r = 1.0;
        final IBlockState state = this.world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (!block.isAir(state, (IBlockAccess)this.world, pos)) {
            final Material mat = state.func_185904_a();
            final double effectivePower = power / 10.0 * (dist / (double)(dist + travel));
            r = block.func_149638_a((Entity)null);
            if (effectivePower >= r) {
                this.destroyedCache.add(iPos);
            }
            else if (mat == Material.field_151586_h || mat == Material.field_151587_i) {
                if (effectivePower > 5.0) {
                    this.destroyedCache.add(iPos);
                }
                else {
                    this.blocksToUpdate.add(iPos);
                }
                r = 10.0;
            }
            else {
                if (mat == Material.field_151587_i || mat == Material.field_151586_h || block instanceof BlockLiquid || block instanceof IFluidBlock || block instanceof BlockFalling) {
                    this.blocksToUpdate.add(iPos);
                }
                this.scannedCache.add(iPos);
            }
            if (r > 1000.0) {
                r = 1000.0;
            }
        }
        else {
            this.scannedCache.add(iPos);
        }
        r = r / this.radius / travel;
        totalResist += r;
        power -= r;
        if (dist == 1 && traceDir == -1 && this.lava && this.world.field_73012_v.nextInt(250) == 0 && !this.world.func_175623_d(pos.func_177977_b())) {
            dist = 0;
            if (this.destroyedCache.contains(iPos)) {
                this.destroyedCache.remove(iPos);
            }
            this.lavaPositions.add(iPos);
            this.blocksToUpdate.add(iPos);
            this.scannedCache.add(iPos);
        }
        posVec.add(0.0, (double)traceDir, 0.0);
        return this.trace(posVec, power, dist, traceDir, totalResist, travel);
    }
    
    public boolean isCalculationComplete() {
        return this.calculationComplete;
    }
    
    public boolean detonate() {
        if (!this.isCalculationComplete() || this.detonated) {
            return false;
        }
        final long l = System.currentTimeMillis();
        LogHelper.dev((Object)"Removing Blocks!");
        LogHelper.startTimer("Adding Blocks For Removal");
        final ExplosionHelper removalHelper = new ExplosionHelper(this.world, this.origin.getPos(), this.shortPos);
        final int i = 0;
        removalHelper.setBlocksForRemoval(this.destroyedBlocks);
        LogHelper.stopTimer();
        LogHelper.startTimer("Adding Lava");
        for (final Integer pos : this.lavaPositions) {
            this.world.func_175656_a(this.shortPos.getActualPos((int)pos), this.lavaState);
        }
        LogHelper.stopTimer();
        LogHelper.startTimer("Adding update Blocks");
        removalHelper.addBlocksForUpdate(this.blocksToUpdate);
        LogHelper.dev((Object)("Blocks Removed: " + i));
        LogHelper.stopTimer();
        removalHelper.finish();
        this.isDead = true;
        this.detonated = true;
        final BlockPos pos2 = this.origin.getPos();
        final PacketExplosionFX packet = new PacketExplosionFX(pos2, this.radius, false);
        DraconicEvolution.network.sendToAllAround((IMessage)packet, new NetworkRegistry.TargetPoint(this.world.field_73011_w.getDimension(), (double)pos2.func_177958_n(), (double)pos2.func_177956_o(), (double)pos2.func_177952_p(), (double)(this.radius * 4)));
        new DelayedExecutor(30, new Object[0]) {
            public void execute(final Object[] args) {
                final List<Entity> list = ProcessExplosion.this.world.func_72872_a((Class)Entity.class, new AxisAlignedBB(pos2, pos2.func_177982_a(1, 1, 1)).func_72314_b(ProcessExplosion.this.radius * 2.5, ProcessExplosion.this.radius * 2.5, ProcessExplosion.this.radius * 2.5));
                for (final Entity e : list) {
                    final double dist = e.func_70011_f(pos2.func_177958_n() + 0.5, pos2.func_177956_o() + 0.5, pos2.func_177952_p() + 0.5);
                    final float dmg = 10000.0f * (1.0f - (float)(dist / (ProcessExplosion.this.radius * 1.2)));
                    e.func_70097_a(ProcessExplosion.fusionExplosion, dmg);
                }
            }
        }.run();
        LogHelper.dev((Object)("Total explosion time: " + (System.currentTimeMillis() - l) / 1000.0 + "s"));
        return true;
    }
    
    public boolean isDead() {
        return this.isDead;
    }
    
    static {
        ProcessExplosion.fusionExplosion = new DamageSource("damage.de.fusionExplode").func_94540_d().func_76348_h().func_151518_m();
    }
}
