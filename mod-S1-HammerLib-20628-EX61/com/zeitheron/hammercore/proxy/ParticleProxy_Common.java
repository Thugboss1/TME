// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.proxy;

import com.zeitheron.hammercore.net.internal.thunder.PacketCreateThunder;
import com.zeitheron.hammercore.net.internal.thunder.Thunder;
import com.zeitheron.hammercore.net.internal.PacketSpawnSlowZap;
import com.zeitheron.hammercore.net.IPacket;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.hammercore.net.internal.PacketSpawnZap;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.api.IProcess;

public class ParticleProxy_Common
{
    public void startProcess(final IProcess proc) {
        if (proc != null && !HammerCore.updatables.contains(proc)) {
            HammerCore.updatables.add(proc);
        }
    }
    
    public void spawnZap(final World w, final Vec3d start, final Vec3d end, final int rgb) {
        final PacketSpawnZap zap = new PacketSpawnZap();
        zap.color = rgb;
        zap.start = start;
        zap.end = end;
        zap.world = w.field_73011_w.getDimension();
        final double x = start.field_72450_a + (end.field_72450_a - start.field_72450_a) / 2.0;
        final double y = start.field_72448_b + (end.field_72448_b - start.field_72448_b) / 2.0;
        final double z = start.field_72449_c + (end.field_72449_c - start.field_72449_c) / 2.0;
        HCNet.INSTANCE.sendToAllAround(zap, new NetworkRegistry.TargetPoint(w.field_73011_w.getDimension(), x, y, z, 128.0));
    }
    
    public void spawnZap(final int w, final Vec3d start, final Vec3d end, final int rgb) {
        final PacketSpawnZap zap = new PacketSpawnZap();
        zap.color = rgb;
        zap.start = start;
        zap.end = end;
        zap.world = w;
        final double x = start.field_72450_a + (end.field_72450_a - start.field_72450_a) / 2.0;
        final double y = start.field_72448_b + (end.field_72448_b - start.field_72448_b) / 2.0;
        final double z = start.field_72449_c + (end.field_72449_c - start.field_72449_c) / 2.0;
        HCNet.INSTANCE.sendToAllAround(zap, new NetworkRegistry.TargetPoint(w, x, y, z, 128.0));
    }
    
    public void spawnSlowZap(final World w, final Vec3d start, final Vec3d end, final int rgb, final int maxTicks, final float ampl) {
        final PacketSpawnSlowZap zap = new PacketSpawnSlowZap();
        zap.color = rgb;
        zap.start = start;
        zap.end = end;
        zap.world = w.field_73011_w.getDimension();
        zap.maxTicks = maxTicks;
        zap.ampl = ampl;
        final double x = start.field_72450_a + (end.field_72450_a - start.field_72450_a) / 2.0;
        final double y = start.field_72448_b + (end.field_72448_b - start.field_72448_b) / 2.0;
        final double z = start.field_72449_c + (end.field_72449_c - start.field_72449_c) / 2.0;
        HCNet.INSTANCE.sendToAllAround(zap, new NetworkRegistry.TargetPoint(w.field_73011_w.getDimension(), x, y, z, 128.0));
    }
    
    public void spawnSlowZap(final int w, final Vec3d start, final Vec3d end, final int rgb, final int maxTicks, final float ampl) {
        final PacketSpawnSlowZap zap = new PacketSpawnSlowZap();
        zap.color = rgb;
        zap.start = start;
        zap.end = end;
        zap.world = w;
        zap.maxTicks = maxTicks;
        zap.ampl = ampl;
        final double x = start.field_72450_a + (end.field_72450_a - start.field_72450_a) / 2.0;
        final double y = start.field_72448_b + (end.field_72448_b - start.field_72448_b) / 2.0;
        final double z = start.field_72449_c + (end.field_72449_c - start.field_72449_c) / 2.0;
        HCNet.INSTANCE.sendToAllAround(zap, new NetworkRegistry.TargetPoint(w, x, y, z, 128.0));
    }
    
    public void spawnSimpleThunder(final World world, final Vec3d start, final Vec3d end, final long seed, final int age, final float fractMod, final Thunder.Layer core, final Thunder.Layer aura) {
        final PacketCreateThunder p = new PacketCreateThunder();
        p.base = new Thunder(seed, age, fractMod);
        p.core = core;
        p.aura = aura;
        p.start = start;
        p.end = end;
        final double x = start.field_72450_a + (end.field_72450_a - start.field_72450_a) / 2.0;
        final double y = start.field_72448_b + (end.field_72448_b - start.field_72448_b) / 2.0;
        final double z = start.field_72449_c + (end.field_72449_c - start.field_72449_c) / 2.0;
        HCNet.INSTANCE.sendToAllAround(p, new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), x, y, z, 128.0));
    }
}
