// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.particle;

import com.brandon3055.brandonscore.utils.DataUtils;
import java.util.function.Consumer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.brandon3055.brandonscore.client.ResourceHelperBC;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.profiler.Profiler;
import com.brandon3055.brandonscore.utils.BCProfiler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.entity.Entity;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReport;
import java.util.Iterator;
import java.util.HashMap;
import com.brandon3055.brandonscore.lib.PairKV;
import java.util.Queue;
import net.minecraft.client.particle.Particle;
import java.util.ArrayDeque;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraft.world.World;

public class BCEffectRenderer
{
    public World world;
    private final Map<ResourceLocation, ArrayDeque<Particle>[][]> renderQueue;
    private final Queue<PairKV<ResourceLocation, Particle>> newParticleQueue;
    private final Map<IGLFXHandler, ArrayDeque<Particle>[]> glRenderQueue;
    private final Queue<PairKV<IGLFXHandler, Particle>> newGlParticleQueue;
    public static final IGLFXHandler DEFAULT_IGLFX_HANDLER;
    
    public BCEffectRenderer(final World world) {
        this.renderQueue = new HashMap<ResourceLocation, ArrayDeque<Particle>[][]>();
        this.newParticleQueue = new ArrayDeque<PairKV<ResourceLocation, Particle>>();
        this.glRenderQueue = new HashMap<IGLFXHandler, ArrayDeque<Particle>[]>();
        this.newGlParticleQueue = new ArrayDeque<PairKV<IGLFXHandler, Particle>>();
        this.world = world;
    }
    
    public void addRawGLEffect(final IGLFXHandler handler, final BCParticle particle) {
        if (particle == null) {
            return;
        }
        if (!particle.isRawGLParticle()) {
            throw new RuntimeException("Attempted to spawn a regular particle as a Raw GL particle! This is not allowed!");
        }
        this.newGlParticleQueue.add(new PairKV<IGLFXHandler, Particle>(handler, particle));
    }
    
    public void addEffect(final ResourceLocation resourceLocation, final Particle particle) {
        if (resourceLocation == null || particle == null) {
            return;
        }
        if (particle instanceof BCParticle && ((BCParticle)particle).isRawGLParticle()) {
            throw new RuntimeException("Attempted to spawn a Raw GL particle using the default spawn call! This is not allowed!");
        }
        this.newParticleQueue.add(new PairKV<ResourceLocation, Particle>(resourceLocation, particle));
    }
    
    public void updateEffects() {
        for (int i = 0; i < 4; ++i) {
            this.updateEffectLayer(i);
        }
        if (!this.newGlParticleQueue.isEmpty()) {
            for (PairKV<IGLFXHandler, Particle> handlerParticle = this.newGlParticleQueue.poll(); handlerParticle != null; handlerParticle = this.newGlParticleQueue.poll()) {
                if (!this.glRenderQueue.containsKey(handlerParticle.getKey())) {
                    this.glRenderQueue.put(handlerParticle.getKey(), new ArrayDeque[] { new ArrayDeque(), new ArrayDeque(), new ArrayDeque(), new ArrayDeque() });
                }
                final int layer = handlerParticle.getValue().func_70537_b();
                if (this.glRenderQueue.get(handlerParticle.getKey())[layer].size() > 6000) {
                    this.glRenderQueue.get(handlerParticle.getKey())[layer].removeFirst().func_187112_i();
                }
                this.glRenderQueue.get(handlerParticle.getKey())[layer].add(handlerParticle.getValue());
            }
        }
        if (!this.newParticleQueue.isEmpty()) {
            for (PairKV<ResourceLocation, Particle> entry = this.newParticleQueue.poll(); entry != null; entry = this.newParticleQueue.poll()) {
                if (!this.renderQueue.containsKey(entry.getKey())) {
                    final ArrayDeque[][] array = new ArrayDeque[4][];
                    for (int j = 0; j < 4; ++j) {
                        array[j] = new ArrayDeque[2];
                        for (int k = 0; k < 2; ++k) {
                            array[j][k] = new ArrayDeque();
                        }
                    }
                    this.renderQueue.put(entry.getKey(), array);
                }
                final ArrayDeque<Particle>[][] array2 = this.renderQueue.get(entry.getKey());
                final Particle particle = entry.getValue();
                final int layer2 = particle.func_70537_b();
                final int mask = particle.func_187111_c() ? 0 : 1;
                if (array2[layer2][mask].size() >= 6000) {
                    array2[layer2][mask].removeFirst().func_187112_i();
                }
                array2[layer2][mask].add(particle);
            }
        }
    }
    
    private void updateEffectLayer(final int layer) {
        for (int i = 0; i < 2; ++i) {
            for (final ArrayDeque<Particle>[][] queue : this.renderQueue.values()) {
                this.tickAndRemoveDead(queue[layer][i]);
            }
        }
        for (final ArrayDeque<Particle>[] array : this.glRenderQueue.values()) {
            this.tickAndRemoveDead(array[layer]);
        }
    }
    
    private void tickAndRemoveDead(final Queue<Particle> queue) {
        if (!queue.isEmpty()) {
            final Iterator<Particle> iterator = queue.iterator();
            while (iterator.hasNext()) {
                final Particle particle = iterator.next();
                this.tickParticle(particle);
                if (!particle.func_187113_k()) {
                    iterator.remove();
                }
            }
        }
    }
    
    public void clearEffects(final World worldIn) {
        this.world = worldIn;
        for (int j = 0; j < 4; ++j) {
            for (int k = 0; k < 2; ++k) {
                for (final ArrayDeque<Particle>[][] list : this.renderQueue.values()) {
                    for (final Particle particle : list[j][k]) {
                        particle.func_187112_i();
                    }
                }
            }
        }
        for (final ArrayDeque[] array2 : this.glRenderQueue.values()) {
            final ArrayDeque<Particle>[] array = array2;
            for (final ArrayDeque<Particle> queue : array2) {
                for (final Particle particle2 : queue) {
                    particle2.func_187112_i();
                }
            }
        }
    }
    
    private void tickParticle(final Particle particle) {
        try {
            particle.func_189213_a();
        }
        catch (final Throwable throwable) {
            final CrashReport crashreport = CrashReport.func_85055_a(throwable, "Ticking Particle");
            final CrashReportCategory crashreportcategory = crashreport.func_85058_a("Particle being ticked");
            final int i = particle.func_70537_b();
            crashreportcategory.func_71507_a("Particle", (Object)new Callable<String>() {
                @Override
                public String call() throws Exception {
                    return particle.toString();
                }
            });
            crashreportcategory.func_71507_a("Particle Type", (Object)new Callable<String>() {
                @Override
                public String call() throws Exception {
                    return (i == 0) ? "MISC_TEXTURE" : ((i == 1) ? "TERRAIN_TEXTURE" : ((i == 3) ? "ENTITY_PARTICLE_TEXTURE" : ("Unknown - " + i)));
                }
            });
            throw new ReportedException(crashreport);
        }
    }
    
    public void renderParticles(final Entity entityIn, final float partialTicks) {
        final float rotationX = ActiveRenderInfo.func_178808_b();
        final float rotationZ = ActiveRenderInfo.func_178803_d();
        final float rotationYZ = ActiveRenderInfo.func_178805_e();
        final float rotationXY = ActiveRenderInfo.func_178807_f();
        final float rotationXZ = ActiveRenderInfo.func_178809_c();
        Particle.field_70556_an = entityIn.field_70142_S + (entityIn.field_70165_t - entityIn.field_70142_S) * partialTicks;
        Particle.field_70554_ao = entityIn.field_70137_T + (entityIn.field_70163_u - entityIn.field_70137_T) * partialTicks;
        Particle.field_70555_ap = entityIn.field_70136_U + (entityIn.field_70161_v - entityIn.field_70136_U) * partialTicks;
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179092_a(516, 0.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final Profiler profiler = Minecraft.func_71410_x().field_71424_I;
        GlStateManager.func_179140_f();
        for (int layer = 0; layer < 4; ++layer) {
            profiler.func_76320_a("GL_Particles");
            BCProfiler.RENDER.start("render_glfx");
            this.renderGlParticlesInLayer(layer, tessellator, entityIn, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
            BCProfiler.RENDER.stop();
            profiler.func_76318_c("Tex_Particles");
            BCProfiler.RENDER.start("render_particles");
            this.renderTexturedParticlesInLayer(layer, tessellator, entityIn, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
            profiler.func_76319_b();
            BCProfiler.RENDER.stop();
        }
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179084_k();
        GlStateManager.func_179092_a(516, 0.1f);
    }
    
    private void renderGlParticlesInLayer(final int layer, final Tessellator tessellator, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        for (final IGLFXHandler handler : this.glRenderQueue.keySet()) {
            final ArrayDeque<Particle> particles = this.glRenderQueue.get(handler)[layer];
            if (particles.isEmpty()) {
                continue;
            }
            handler.preDraw(layer, vertexbuffer, entityIn, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
            for (final Particle particle : particles) {
                try {
                    BCProfiler.RENDER.start("glfx: " + particle.getClass().getSimpleName());
                    particle.func_180434_a(vertexbuffer, entityIn, partialTicks, rotationX, rotationXZ, rotationZ, rotationYZ, rotationXY);
                    BCProfiler.RENDER.stop();
                }
                catch (final Throwable throwable) {
                    final CrashReport crashreport = CrashReport.func_85055_a(throwable, "Rendering Particle");
                    final CrashReportCategory crashreportcategory = crashreport.func_85058_a("Particle being rendered");
                    crashreportcategory.func_71507_a("Particle", (Object)new Callable<String>() {
                        @Override
                        public String call() throws Exception {
                            return particle.toString();
                        }
                    });
                    throw new ReportedException(crashreport);
                }
            }
            handler.postDraw(layer, vertexbuffer, tessellator);
        }
    }
    
    private void renderTexturedParticlesInLayer(final int layer, final Tessellator tessellator, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        for (final ResourceLocation resourceLocation : this.renderQueue.keySet()) {
            ResourceHelperBC.bindTexture(resourceLocation);
            final ArrayDeque<Particle>[][] texRenderQueue = this.renderQueue.get(resourceLocation);
            for (int j = 0; j < 2; ++j) {
                final int i_f = layer;
                if (!texRenderQueue[layer][j].isEmpty()) {
                    switch (j) {
                        case 0: {
                            GlStateManager.func_179132_a(false);
                            GlStateManager.func_179092_a(516, 0.0f);
                            break;
                        }
                        case 1: {
                            GlStateManager.func_179132_a(true);
                            break;
                        }
                    }
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    final BufferBuilder vertexbuffer = tessellator.func_178180_c();
                    vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
                    for (final Particle particle : texRenderQueue[layer][j]) {
                        try {
                            particle.func_180434_a(vertexbuffer, entityIn, partialTicks, rotationX, rotationXZ, rotationZ, rotationYZ, rotationXY);
                        }
                        catch (final Throwable throwable) {
                            final CrashReport crashreport = CrashReport.func_85055_a(throwable, "Rendering Particle");
                            final CrashReportCategory crashreportcategory = crashreport.func_85058_a("Particle being rendered");
                            crashreportcategory.func_71507_a("Particle", (Object)new Callable<String>() {
                                @Override
                                public String call() throws Exception {
                                    return particle.toString();
                                }
                            });
                            crashreportcategory.func_71507_a("Particle Type", (Object)new Callable<String>() {
                                @Override
                                public String call() throws Exception {
                                    return (i_f == 0) ? "MISC_TEXTURE" : ((i_f == 1) ? "TERRAIN_TEXTURE" : ((i_f == 3) ? "ENTITY_PARTICLE_TEXTURE" : ("Unknown - " + i_f)));
                                }
                            });
                            throw new ReportedException(crashreport);
                        }
                    }
                    tessellator.func_78381_a();
                }
            }
        }
    }
    
    public String getStatistics() {
        int i = 0;
        for (int j = 0; j < 4; ++j) {
            for (int k = 0; k < 2; ++k) {
                for (final ArrayDeque<Particle>[][] list : this.renderQueue.values()) {
                    i += list[j][k].size();
                }
            }
        }
        int g = 0;
        for (final ArrayDeque[] array2 : this.glRenderQueue.values()) {
            final ArrayDeque<Particle>[] array = array2;
            for (final ArrayDeque<Particle> queue : array2) {
                g += queue.size();
            }
        }
        return "" + i + " GLFX: " + g;
    }
    
    public void clear() {
        this.renderQueue.forEach((resourceLocation, arrayDeques) -> DataUtils.forEach(arrayDeques, arrayDeques1 -> DataUtils.forEach(arrayDeques1, particles -> particles.forEach(Particle::func_187112_i))));
        this.renderQueue.clear();
        this.newParticleQueue.forEach(pairKV -> pairKV.getValue().func_187112_i());
        this.newParticleQueue.clear();
        this.glRenderQueue.forEach((iglfxHandler, arrayDeques) -> DataUtils.forEach(arrayDeques, particles -> particles.forEach(Particle::func_187112_i)));
        this.glRenderQueue.clear();
        this.newGlParticleQueue.forEach(pairKV -> pairKV.getValue().func_187112_i());
        this.newGlParticleQueue.clear();
    }
    
    static {
        DEFAULT_IGLFX_HANDLER = new IGLFXHandler() {
            @Override
            public void preDraw(final int layer, final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179132_a(false);
                GlStateManager.func_179092_a(516, 0.0f);
            }
            
            @Override
            public void postDraw(final int layer, final BufferBuilder vertexbuffer, final Tessellator tessellator) {
            }
        };
    }
}
