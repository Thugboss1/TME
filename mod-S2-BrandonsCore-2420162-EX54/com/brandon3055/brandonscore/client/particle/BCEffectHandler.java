// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.particle;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.LinkedHashMap;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraft.entity.Entity;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.brandon3055.brandonscore.utils.BCProfiler;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.brandon3055.brandonscore.network.PacketSpawnParticle;
import com.brandon3055.brandonscore.BrandonsCore;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import com.brandon3055.brandonscore.lib.PairKV;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BCEffectHandler
{
    private static BCEffectHandler instance;
    @SideOnly(Side.CLIENT)
    public static BCEffectRenderer effectRenderer;
    public static Map<Integer, PairKV<IBCParticleFactory, ResourceLocation>> particleRegistry;
    private static int lastIndex;
    private static World currentWorld;
    private static final IGLFXHandler RAW_GL_DUMMY_HANDLER;
    
    @SideOnly(Side.CLIENT)
    public static void iniEffectRenderer() {
        BCEffectHandler.effectRenderer = new BCEffectRenderer(null);
        MinecraftForge.EVENT_BUS.register((Object)BCEffectHandler.instance);
    }
    
    @SideOnly(Side.CLIENT)
    public static int registerFX(final ResourceLocation particleSheet, final IBCParticleFactory factory) {
        ++BCEffectHandler.lastIndex;
        BCEffectHandler.particleRegistry.put(BCEffectHandler.lastIndex, new PairKV<IBCParticleFactory, ResourceLocation>(factory, particleSheet));
        return BCEffectHandler.lastIndex;
    }
    
    public static int registerFXServer() {
        return ++BCEffectHandler.lastIndex;
    }
    
    public static void spawnFX(final int particleID, final World world, final double xCoord, final double yCoord, final double zCoord, final double xSpeed, final double ySpeed, final double zSpeed, final double viewRange, final int... args) {
        spawnFX(particleID, world, new Vec3D(xCoord, yCoord, zCoord), new Vec3D(xSpeed, ySpeed, zSpeed), viewRange, args);
    }
    
    public static void spawnFX(final int particleID, final World world, final double xCoord, final double yCoord, final double zCoord, final double xSpeed, final double ySpeed, final double zSpeed, final int... args) {
        spawnFX(particleID, world, new Vec3D(xCoord, yCoord, zCoord), new Vec3D(xSpeed, ySpeed, zSpeed), 32.0, args);
    }
    
    public static void spawnFX(final int particleID, final World world, final Vec3D pos, final Vec3D speed, final int... args) {
        spawnFX(particleID, world, pos, speed, 32.0, args);
    }
    
    public static void spawnFX(final int particleID, final World world, final Vec3D pos, final Vec3D speed, final double viewRange, final int... args) {
        if (!world.field_72995_K) {
            BrandonsCore.network.sendToAllAround((IMessage)new PacketSpawnParticle(particleID, pos.x, pos.y, pos.z, speed.x, speed.y, speed.z, viewRange, args), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), pos.x, pos.y, pos.z, viewRange));
        }
        else if (isInRange(pos.x, pos.y, pos.z, viewRange) && BCEffectHandler.effectRenderer != null) {
            if (!BCEffectHandler.particleRegistry.containsKey(particleID)) {
                LogHelperBC.error("Attempted to spawn an unregistered particle ID (%s)", particleID);
                return;
            }
            final Minecraft mc = Minecraft.func_71410_x();
            final int particleSetting = mc.field_71474_y.field_74362_aa;
            if (particleSetting == 2 || (particleSetting == 1 && world.field_73012_v.nextInt(3) != 0)) {
                return;
            }
            final PairKV<IBCParticleFactory, ResourceLocation> pair = BCEffectHandler.particleRegistry.get(particleID);
            final Particle particle = pair.getKey().getEntityFX(particleID, world, pos, speed, args);
            if (particle instanceof BCParticle && ((BCParticle)particle).isRawGLParticle()) {
                BCEffectHandler.effectRenderer.addRawGLEffect(BCEffectHandler.RAW_GL_DUMMY_HANDLER, (BCParticle)particle);
            }
            else {
                BCEffectHandler.effectRenderer.addEffect(pair.getValue(), particle);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void spawnFXDirect(final ResourceLocation texture, final BCParticle particle) {
        spawnFXDirect(texture, particle, 32.0, true);
    }
    
    @SideOnly(Side.CLIENT)
    public static void spawnFXDirect(final ResourceLocation texture, final BCParticle particle, final double viewRange, final boolean respectParticleSetting) {
        final Vec3D pos = particle.getPos();
        if (isInRange(pos.x, pos.y, pos.z, viewRange) && BCEffectHandler.effectRenderer != null) {
            final Minecraft mc = Minecraft.func_71410_x();
            final int particleSetting = mc.field_71474_y.field_74362_aa;
            if (respectParticleSetting && (particleSetting == 2 || (particleSetting == 1 && particle.getWorld().field_73012_v.nextInt(3) != 0))) {
                return;
            }
            BCEffectHandler.effectRenderer.addEffect(texture, particle);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void spawnGLParticle(final IGLFXHandler handler, final BCParticle particle, final double viewRange, final boolean respectParticleSetting) {
        final Vec3D pos = particle.getPos();
        if (isInRange(pos.x, pos.y, pos.z, viewRange) && BCEffectHandler.effectRenderer != null) {
            final Minecraft mc = Minecraft.func_71410_x();
            final int particleSetting = mc.field_71474_y.field_74362_aa;
            if (respectParticleSetting && (particleSetting == 2 || (particleSetting == 1 && particle.getWorld().field_73012_v.nextInt(3) != 0))) {
                return;
            }
            BCEffectHandler.effectRenderer.addRawGLEffect(handler, particle);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void spawnGLParticle(final IGLFXHandler handler, final BCParticle particle) {
        BCEffectHandler.effectRenderer.addRawGLEffect(handler, particle);
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void clientTick(final TickEvent.ClientTickEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (event.phase != TickEvent.Phase.END || mc.func_147113_T()) {
            return;
        }
        if (BCEffectHandler.currentWorld != mc.field_71441_e && mc.field_71441_e != null) {
            BCEffectHandler.currentWorld = (World)mc.field_71441_e;
            BrandonsCore.proxy.resetEffectRenderer(BCEffectHandler.currentWorld);
        }
        if (BCEffectHandler.effectRenderer.world != null) {
            BCProfiler.TICK.start("update_bc_effect_renderer");
            mc.field_71424_I.func_76320_a("BCParticlesUpdate");
            BCEffectHandler.effectRenderer.updateEffects();
            mc.field_71424_I.func_76319_b();
            BCProfiler.TICK.stop();
        }
    }
    
    @SubscribeEvent
    public void worldLoad(final WorldEvent.Load event) {
        BrandonsCore.proxy.resetEffectRenderer(event.getWorld());
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void renderWorld(final RenderWorldLastEvent event) {
        BCProfiler.RENDER.start("bc_effect_renderer_draw");
        Minecraft.func_71410_x().field_71424_I.func_76320_a("BCParticles");
        BCEffectHandler.effectRenderer.renderParticles((Entity)Minecraft.func_71410_x().field_71439_g, event.getPartialTicks());
        Minecraft.func_71410_x().field_71424_I.func_76319_b();
        BCProfiler.RENDER.stop();
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void debugOverlay(final RenderGameOverlayEvent.Text event) {
        if (event.getLeft().size() >= 5 && BCEffectHandler.effectRenderer != null) {
            String particleTxt = event.getLeft().get(4);
            particleTxt = particleTxt + "." + TextFormatting.GOLD + " BC-P: " + BCEffectHandler.effectRenderer.getStatistics();
            event.getLeft().set(4, particleTxt);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean isInRange(final double x, final double y, final double z, final double vewRange) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc == null || mc.func_175606_aa() == null || mc.field_71452_i == null) {
            return false;
        }
        final double var15 = mc.func_175606_aa().field_70165_t - x;
        final double var16 = mc.func_175606_aa().field_70163_u - y;
        final double var17 = mc.func_175606_aa().field_70161_v - z;
        return var15 * var15 + var16 * var16 + var17 * var17 <= vewRange * vewRange;
    }
    
    static {
        BCEffectHandler.instance = new BCEffectHandler();
        BCEffectHandler.particleRegistry = new LinkedHashMap<Integer, PairKV<IBCParticleFactory, ResourceLocation>>();
        BCEffectHandler.lastIndex = -1;
        BCEffectHandler.currentWorld = null;
        RAW_GL_DUMMY_HANDLER = new IGLFXHandler() {
            @Override
            public void preDraw(final int layer, final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
            }
            
            @Override
            public void postDraw(final int layer, final BufferBuilder buffer, final Tessellator tessellator) {
            }
        };
    }
}
