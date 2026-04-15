// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.particle;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class ParticleCloudPattern extends Particle
{
    private final Entity entity;
    private ResourceLocation texture;
    
    public ParticleCloudPattern(final Entity entity) {
        super(entity.field_70170_p, entity.field_70165_t + entity.field_70170_p.field_73012_v.nextDouble() - 0.5, entity.field_70163_u + 0.800000011920929 + entity.field_70170_p.field_73012_v.nextDouble() * 0.25, entity.field_70161_v + entity.field_70170_p.field_73012_v.nextDouble() - 0.5);
        this.texture = new ResourceLocation("extrabotany", "textures/particle/cloudpattern.png");
        this.entity = entity;
        this.field_70547_e = 40;
        this.func_70541_f(1.35f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180434_a(final BufferBuilder buffer, final Entity e, final float p_180434_3_, final float p_180434_4_, final float p_180434_5_, final float p_180434_6_, final float p_180434_7_, final float p_180434_8_) {
        if (e instanceof EntityPlayer && Minecraft.func_71410_x().field_71439_g.func_110124_au().equals(this.entity.func_110124_au()) && Minecraft.func_71410_x().field_71474_y.field_74320_O == 0 && this.entity.func_180425_c().func_177982_a(0, 1, 0).func_177954_c(this.field_187126_f, this.field_187127_g, this.field_187128_h) < 3.0) {
            return;
        }
        GlStateManager.func_179094_E();
        final float f10 = 0.1f * this.field_70544_f;
        final float f11 = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * p_180434_3_ - ParticleCloudPattern.field_70556_an);
        final float f12 = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * p_180434_3_ - ParticleCloudPattern.field_70554_ao);
        final float f13 = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * p_180434_3_ - ParticleCloudPattern.field_70555_ap);
        Tessellator.func_178181_a().func_78381_a();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.texture);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)(f11 - p_180434_4_ * f10 - p_180434_7_ * f10), (double)(f12 - p_180434_5_ * f10), (double)(f13 - p_180434_6_ * f10 - p_180434_8_ * f10)).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b((double)(f11 - p_180434_4_ * f10 + p_180434_7_ * f10), (double)(f12 + p_180434_5_ * f10), (double)(f13 - p_180434_6_ * f10 + p_180434_8_ * f10)).func_187315_a(1.0, 0.0).func_181675_d();
        buffer.func_181662_b((double)(f11 + p_180434_4_ * f10 + p_180434_7_ * f10), (double)(f12 + p_180434_5_ * f10), (double)(f13 + p_180434_6_ * f10 + p_180434_8_ * f10)).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b((double)(f11 + p_180434_4_ * f10 - p_180434_7_ * f10), (double)(f12 - p_180434_5_ * f10), (double)(f13 + p_180434_6_ * f10 - p_180434_8_ * f10)).func_187315_a(0.0, 1.0).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.texture);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        GlStateManager.func_179121_F();
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.field_187130_j += 0.004;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.8500000238418579;
        this.field_187130_j *= 0.8500000238418579;
        this.field_187131_k *= 0.8500000238418579;
        final float s = (this.field_70547_e-- > 20) ? 1.03f : 0.95f;
        this.func_70541_f(s);
        if (this.field_70547_e-- <= 0) {
            this.func_187112_i();
        }
    }
}
