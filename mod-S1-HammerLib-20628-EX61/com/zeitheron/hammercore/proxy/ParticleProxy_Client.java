// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.proxy;

import java.util.ArrayList;
import com.zeitheron.hammercore.api.lighting.ColoredLight;
import java.util.stream.Stream;
import com.zeitheron.hammercore.client.utils.OpnodeLoader;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.zeitheron.hammercore.client.particle.def.thunder.ThunderHelper;
import com.zeitheron.hammercore.net.internal.thunder.Thunder;
import com.zeitheron.hammercore.client.particle.def.ParticleSlowZap;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.client.particle.def.ParticleZap;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import com.zeitheron.hammercore.api.lighting.ColoredLightManager;
import java.util.function.Predicate;
import com.google.common.base.Predicates;
import com.zeitheron.hammercore.api.lighting.impl.IGlowingEntity;
import com.zeitheron.hammercore.client.particle.api.ParticleList;
import com.zeitheron.hammercore.HammerCore;
import net.minecraftforge.common.MinecraftForge;
import com.zeitheron.hammercore.api.IProcess;
import net.minecraft.client.particle.Particle;
import java.util.List;

public class ParticleProxy_Client extends ParticleProxy_Common
{
    private static final List<Particle> particleQueue;
    public static final List<IProcess> updatables;
    
    public ParticleProxy_Client() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        HammerCore.LOG.info("Added particle lighting supplier");
        ColoredLightManager.addGenerator(partialTime -> ParticleList.getParticlesList().stream().filter((Predicate<? super Object>)Predicates.instanceOf((Class)IGlowingEntity.class)).map(p -> (IGlowingEntity)p).map(e -> e.produceColoredLight(partialTime)));
    }
    
    public static void queueParticleSpawn(final Particle particle) {
        ParticleProxy_Client.particleQueue.add(particle);
    }
    
    @Override
    public void spawnZap(final World w, final Vec3d start, final Vec3d end, final int rgb) {
        if (!w.field_72995_K) {
            super.spawnZap(w, start, end, rgb);
            return;
        }
        final ParticleZap zap = new ParticleZap(w, start.field_72450_a, start.field_72448_b, start.field_72449_c, end.field_72450_a, end.field_72448_b, end.field_72449_c, (rgb >> 16 & 0xFF) / 255.0f, (rgb >> 8 & 0xFF) / 255.0f, (rgb >> 0 & 0xFF) / 255.0f);
        zap.spawn();
    }
    
    @Override
    public void spawnZap(final int w, final Vec3d start, final Vec3d end, final int rgb) {
        ParticleZap zap = null;
        if (Minecraft.func_71410_x().field_71441_e.field_73011_w.getDimension() == w) {
            zap = new ParticleZap((World)Minecraft.func_71410_x().field_71441_e, start.field_72450_a, start.field_72448_b, start.field_72449_c, end.field_72450_a, end.field_72448_b, end.field_72449_c, (rgb >> 16 & 0xFF) / 255.0f, (rgb >> 8 & 0xFF) / 255.0f, (rgb >> 0 & 0xFF) / 255.0f);
            zap.spawn();
        }
    }
    
    @Override
    public void spawnSlowZap(final World w, final Vec3d start, final Vec3d end, final int rgb, final int maxTicks, final float ampl) {
        if (!w.field_72995_K) {
            super.spawnSlowZap(w, start, end, rgb, maxTicks, ampl);
            return;
        }
        final ParticleSlowZap zap = new ParticleSlowZap(w, maxTicks, ampl, start.field_72450_a, start.field_72448_b, start.field_72449_c, end.field_72450_a, end.field_72448_b, end.field_72449_c, (rgb >> 16 & 0xFF) / 255.0f, (rgb >> 8 & 0xFF) / 255.0f, (rgb >> 0 & 0xFF) / 255.0f);
        zap.spawn();
    }
    
    @Override
    public void spawnSlowZap(final int w, final Vec3d start, final Vec3d end, final int rgb, final int maxTicks, final float ampl) {
        ParticleSlowZap zap = null;
        if (Minecraft.func_71410_x().field_71441_e.field_73011_w.getDimension() == w) {
            zap = new ParticleSlowZap((World)Minecraft.func_71410_x().field_71441_e, maxTicks, ampl, start.field_72450_a, start.field_72448_b, start.field_72449_c, end.field_72450_a, end.field_72448_b, end.field_72449_c, (rgb >> 16 & 0xFF) / 255.0f, (rgb >> 8 & 0xFF) / 255.0f, (rgb >> 0 & 0xFF) / 255.0f);
            zap.spawn();
        }
    }
    
    @Override
    public void spawnSimpleThunder(final World world, final Vec3d start, final Vec3d end, final long seed, final int age, final float fractMod, final Thunder.Layer core, final Thunder.Layer aura) {
        if (world.field_72995_K) {
            ThunderHelper.thunder(world, start, end, new Thunder(seed, age, fractMod), core, aura, Thunder.Fractal.DEFAULT_FRACTAL);
        }
        else {
            super.spawnSimpleThunder(world, start, end, seed, age, fractMod, core, aura);
        }
    }
    
    @Override
    public void startProcess(final IProcess proc) {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
            if (proc != null && !ParticleProxy_Client.updatables.contains(proc)) {
                ParticleProxy_Client.updatables.add(proc);
            }
        }
        else {
            super.startProcess(proc);
        }
    }
    
    @SubscribeEvent
    public void clientTick(final TickEvent.ClientTickEvent evt) {
        if (evt.phase != TickEvent.Phase.END) {
            return;
        }
        while (!ParticleProxy_Client.particleQueue.isEmpty()) {
            Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)ParticleProxy_Client.particleQueue.remove(0));
        }
        ParticleList.refreshParticles();
        for (int i = 0; i < ParticleProxy_Client.updatables.size(); ++i) {
            try {
                final IProcess upd = ParticleProxy_Client.updatables.get(i);
                upd.update();
                if (!upd.isAlive()) {
                    upd.onKill();
                    ParticleProxy_Client.updatables.remove(i);
                }
            }
            catch (final Throwable t) {}
        }
    }
    
    public static double getParticleMotionX(final Particle part) {
        return part.field_187129_i;
    }
    
    public static double getParticleMotionY(final Particle part) {
        return part.field_187130_j;
    }
    
    public static double getParticleMotionZ(final Particle part) {
        return part.field_187131_k;
    }
    
    public static double getParticlePosX(final Particle part) {
        return part.field_187126_f;
    }
    
    public static double getParticlePosY(final Particle part) {
        return part.field_187127_g;
    }
    
    public static double getParticlePosZ(final Particle part) {
        return part.field_187128_h;
    }
    
    public static void setParticleMotionX(final Particle part, final double d) {
        part.field_187129_i = d;
    }
    
    public static void setParticleMotionY(final Particle part, final double d) {
        part.field_187130_j = d;
    }
    
    public static void setParticleMotionZ(final Particle part, final double d) {
        part.field_187131_k = d;
    }
    
    public static void setParticlePosX(final Particle part, final double d) {
        part.field_187126_f = d;
    }
    
    public static void setParticlePosY(final Particle part, final double d) {
        part.field_187127_g = d;
    }
    
    public static void setParticlePosZ(final Particle part, final double d) {
        part.field_187128_h = d;
    }
    
    @SubscribeEvent
    public void reloadTextures(final TextureStitchEvent evt) {
        OpnodeLoader.reloadModels();
    }
    
    static {
        particleQueue = new ArrayList<Particle>();
        updatables = new ArrayList<IProcess>(16);
    }
}
