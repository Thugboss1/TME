// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle.api;

import java.util.ArrayDeque;
import java.util.HashSet;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.client.particle.FXGroupRenderer;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.hammercore.client.particle.ParticleGrouped;
import java.util.List;
import net.minecraft.client.particle.Particle;
import java.util.Set;

public class ParticleList
{
    private static final Set<IParticleGetter> getters;
    private static final Set<Particle> vanillaParticleSet;
    private static final List<Particle> vanillaParticleList;
    private static final List<IRenderedParticle> renderedParticleList;
    private static final List<ParticleGrouped> groupedParticleList;
    
    public static void addGetter(final IParticleGetter getter) {
        ParticleList.getters.add(getter);
    }
    
    public static List<Particle> getParticlesWithinAABB(final AxisAlignedBB bounds) {
        final List<Particle> particles = new ArrayList<Particle>();
        final List<Particle> ps = getParticlesList();
        for (int i = 0; i < ps.size(); ++i) {
            final Particle p = ps.get(i);
            final AxisAlignedBB pbb = p.func_187116_l();
            if (pbb != null && pbb.func_72326_a(bounds)) {
                particles.add(p);
            }
        }
        return particles;
    }
    
    public static void refreshParticles() {
        ParticleList.vanillaParticleSet.clear();
        ParticleList.vanillaParticleList.clear();
        ParticleList.renderedParticleList.clear();
        if (Minecraft.func_71410_x().field_71439_g == null || Minecraft.func_71410_x().field_71441_e == null) {
            return;
        }
        for (final IParticleGetter getter : ParticleList.getters) {
            getter.addParticles(ParticleList.vanillaParticleSet);
        }
        ParticleList.vanillaParticleList.addAll(ParticleList.vanillaParticleSet);
        for (int i = 0; i < ParticleList.vanillaParticleList.size(); ++i) {
            final Particle p = ParticleList.vanillaParticleList.get(i);
            if (p instanceof IRenderedParticle) {
                ParticleList.renderedParticleList.add((IRenderedParticle)p);
            }
        }
    }
    
    public static void renderExtendedParticles(final RenderWorldLastEvent evt) {
        final EntityPlayer entityIn = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        ActiveRenderInfo.func_74583_a(entityIn, Minecraft.func_71410_x().field_71474_y.field_74320_O == 2);
        FXGroupRenderer.INSTANCE.render(evt);
        for (int i = 0; i < ParticleList.renderedParticleList.size(); ++i) {
            final Particle p = (Particle)ParticleList.renderedParticleList.get(i);
            final IRenderedParticle rp = ParticleList.renderedParticleList.get(i);
            if (rp != null && rp.isRendered()) {
                rp.setRendered();
                final float rotationX = ActiveRenderInfo.func_178808_b();
                final float rotationZ = ActiveRenderInfo.func_178809_c();
                final float rotationYZ = ActiveRenderInfo.func_178803_d();
                final float rotationXY = ActiveRenderInfo.func_178805_e();
                final float rotationXZ = ActiveRenderInfo.func_178807_f();
                final float partialTicks = evt.getPartialTicks();
                Particle.field_70556_an = entityIn.field_70142_S + (entityIn.field_70165_t - entityIn.field_70142_S) * partialTicks;
                Particle.field_70554_ao = entityIn.field_70137_T + (entityIn.field_70163_u - entityIn.field_70137_T) * partialTicks;
                Particle.field_70555_ap = entityIn.field_70136_U + (entityIn.field_70161_v - entityIn.field_70136_U) * partialTicks;
                Particle.field_190016_K = entityIn.func_70676_i(partialTicks);
                GlStateManager.func_179147_l();
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                GlStateManager.func_179092_a(516, 0.003921569f);
                rp.doRenderParticle(p.field_187126_f - TileEntityRendererDispatcher.field_147554_b, p.field_187127_g - TileEntityRendererDispatcher.field_147555_c, p.field_187128_h - TileEntityRendererDispatcher.field_147552_d, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
            }
        }
    }
    
    public static Set<Particle> getParticlesSet() {
        return ParticleList.vanillaParticleSet;
    }
    
    public static List<Particle> getParticlesList() {
        return ParticleList.vanillaParticleList;
    }
    
    public static List<IRenderedParticle> getRenderedParticleList() {
        return ParticleList.renderedParticleList;
    }
    
    static {
        getters = new HashSet<IParticleGetter>();
        vanillaParticleSet = new HashSet<Particle>();
        vanillaParticleList = new ArrayList<Particle>();
        renderedParticleList = new ArrayList<IRenderedParticle>();
        groupedParticleList = new ArrayList<ParticleGrouped>();
        addGetter(new DefaultParticleGetter());
    }
    
    private static class DefaultParticleGetter implements IParticleGetter
    {
        @Override
        public void addParticles(final Set<Particle> particlesSet) {
            try {
                final ArrayDeque[][] field_78876_b;
                final ArrayDeque<Particle>[][] particles = field_78876_b = Minecraft.func_71410_x().field_71452_i.field_78876_b;
                for (final ArrayDeque[] array : field_78876_b) {
                    final ArrayDeque<Particle>[] layer = array;
                    for (final ArrayDeque<Particle> deque : array) {
                        for (final Particle p : deque) {
                            if (p instanceof ParticleGrouped) {
                                FXGroupRenderer.INSTANCE.addParticle((ParticleGrouped)p);
                                deque.remove(p);
                            }
                            else {
                                particlesSet.add(p);
                            }
                        }
                    }
                }
            }
            catch (final Throwable t) {}
        }
    }
}
