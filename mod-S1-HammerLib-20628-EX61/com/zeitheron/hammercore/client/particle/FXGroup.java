// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import java.util.List;

public class FXGroup
{
    public final List<ParticleGrouped> groupedParticles;
    public final ResourceLocation texture;
    public final FXGroupRenderer renderer;
    
    public FXGroup(final FXGroupRenderer renderer, final ResourceLocation texture) {
        this.groupedParticles = new ArrayList<ParticleGrouped>();
        this.texture = texture;
        this.renderer = renderer;
    }
    
    public void update() {
        for (int i = 0; i < this.groupedParticles.size(); ++i) {
            final ParticleGrouped p = this.groupedParticles.get(i);
            if (!p.func_187113_k()) {
                this.groupedParticles.remove(i);
            }
            else {
                p.func_189213_a();
            }
        }
    }
    
    public void render(final RenderWorldLastEvent evt) {
        final EntityPlayer entityIn = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
        for (int i = 0; i < this.groupedParticles.size(); ++i) {
            final ParticleGrouped p = this.groupedParticles.get(i);
            if (!p.func_187113_k()) {
                this.groupedParticles.remove(i);
            }
            else if (!p.getTexture().equals((Object)this.texture)) {
                this.renderer.addParticle(p);
                this.groupedParticles.remove(i);
            }
            else {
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
                p.doRenderParticle(buffer, p.field_187126_f - TileEntityRendererDispatcher.field_147554_b, p.field_187127_g - TileEntityRendererDispatcher.field_147555_c, p.field_187128_h - TileEntityRendererDispatcher.field_147552_d, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
            }
        }
        Tessellator.func_178181_a().func_78381_a();
    }
    
    public boolean isAlive() {
        return !this.groupedParticles.isEmpty();
    }
}
