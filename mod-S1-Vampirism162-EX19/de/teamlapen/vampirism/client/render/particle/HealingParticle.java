// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.particle;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.particle.Particle;

public class HealingParticle extends Particle
{
    private final TextureManager textureManager;
    private static final ResourceLocation HEART_TEXTURE;
    private static final VertexFormat VERTEX_FORMAT;
    
    public HealingParticle(final World worldIn, final double posX, final double posY, final double posZ) {
        super(worldIn, posX, posY, posZ, 0.0, 0.0, 0.0);
        this.textureManager = Minecraft.func_71410_x().func_110434_K();
        this.field_70547_e = 14;
    }
    
    public int func_70537_b() {
        return 3;
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        this.textureManager.func_110577_a(HealingParticle.HEART_TEXTURE);
        final float f = 0.0f;
        final float f2 = 0.03018868f;
        final float f3 = 0.0f;
        final float f4 = 0.03018868f;
        final float f5 = 0.1f;
        final float f6 = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - HealingParticle.field_70556_an);
        final float f7 = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - HealingParticle.field_70554_ao);
        final float f8 = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - HealingParticle.field_70555_ap);
        final Vec3d[] avec3d = { new Vec3d((double)(-rotationX * f5 - rotationXY * f5), (double)(-rotationZ * f5), (double)(-rotationYZ * f5 - rotationXZ * f5)), new Vec3d((double)(-rotationX * f5 + rotationXY * f5), (double)(rotationZ * f5), (double)(-rotationYZ * f5 + rotationXZ * f5)), new Vec3d((double)(rotationX * f5 + rotationXY * f5), (double)(rotationZ * f5), (double)(rotationYZ * f5 + rotationXZ * f5)), new Vec3d((double)(rotationX * f5 - rotationXY * f5), (double)(-rotationZ * f5), (double)(rotationYZ * f5 - rotationXZ * f5)) };
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179140_f();
        RenderHelper.func_74518_a();
        buffer.func_181668_a(7, HealingParticle.VERTEX_FORMAT);
        buffer.func_181662_b(f6 + avec3d[0].field_72450_a, f7 + avec3d[0].field_72448_b, f8 + avec3d[0].field_72449_c).func_187315_a((double)f2, (double)f4).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(0, 240).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b(f6 + avec3d[1].field_72450_a, f7 + avec3d[1].field_72448_b, f8 + avec3d[1].field_72449_c).func_187315_a((double)f2, (double)f3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(0, 240).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b(f6 + avec3d[2].field_72450_a, f7 + avec3d[2].field_72448_b, f8 + avec3d[2].field_72449_c).func_187315_a((double)f, (double)f3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(0, 240).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b(f6 + avec3d[3].field_72450_a, f7 + avec3d[3].field_72448_b, f8 + avec3d[3].field_72449_c).func_187315_a((double)f, (double)f4).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(0, 240).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179145_e();
    }
    
    static {
        HEART_TEXTURE = new ResourceLocation("vampirism", "textures/particle/particles.png");
        VERTEX_FORMAT = new VertexFormat().func_181721_a(DefaultVertexFormats.field_181713_m).func_181721_a(DefaultVertexFormats.field_181715_o).func_181721_a(DefaultVertexFormats.field_181714_n).func_181721_a(DefaultVertexFormats.field_181716_p).func_181721_a(DefaultVertexFormats.field_181717_q).func_181721_a(DefaultVertexFormats.field_181718_r);
    }
}
