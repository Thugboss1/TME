// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.fx;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class ParticleSoul extends Particle
{
    private final float soulScale;
    private static final ResourceLocation PARTICLES_TEXTURE;
    
    public ParticleSoul(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final float scale) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, 0.0, 0.0, 0.0);
        this.field_187129_i *= 0.009999999776482582;
        this.field_187130_j *= 0.009999999776482582;
        this.field_187131_k *= 0.009999999776482582;
        this.field_187126_f += (this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.05f;
        this.field_187127_g += (this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.05f;
        this.field_187128_h += (this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.05f;
        this.soulScale = scale;
        this.field_70552_h = 1.0f;
        this.field_70553_i = 1.0f;
        this.field_70551_j = 1.0f;
        this.field_70547_e = (int)(8.0 / (Math.random() * 0.8 + 0.2)) + 4;
    }
    
    public void func_187110_a(final double x, final double y, final double z) {
        this.func_187108_a(this.func_187116_l().func_72317_d(x, y, z));
        this.func_187118_j();
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final float a = (this.field_70546_d + partialTicks) / this.field_70547_e;
        this.field_70544_f = this.soulScale * (1.0f - a * a * 0.5f);
        final float f = 0.0f;
        final float f2 = 1.0f;
        final float f3 = 0.0f;
        final float f4 = 1.0f;
        final float f5 = 0.1f * this.field_70544_f;
        final float f6 = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleSoul.field_70556_an);
        final float f7 = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleSoul.field_70554_ao);
        final float f8 = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleSoul.field_70555_ap);
        final int i = this.func_189214_a(partialTicks);
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        final Vec3d[] avec3d = { new Vec3d((double)(-rotationX * f5 - rotationXY * f5), (double)(-rotationZ * f5), (double)(-rotationYZ * f5 - rotationXZ * f5)), new Vec3d((double)(-rotationX * f5 + rotationXY * f5), (double)(rotationZ * f5), (double)(-rotationYZ * f5 + rotationXZ * f5)), new Vec3d((double)(rotationX * f5 + rotationXY * f5), (double)(rotationZ * f5), (double)(rotationYZ * f5 + rotationXZ * f5)), new Vec3d((double)(rotationX * f5 - rotationXY * f5), (double)(-rotationZ * f5), (double)(rotationYZ * f5 - rotationXZ * f5)) };
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179092_a(516, 0.003921569f);
        GlStateManager.func_179097_i();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ParticleSoul.PARTICLES_TEXTURE);
        buffer.func_181662_b(f6 + avec3d[0].field_72450_a, f7 + avec3d[0].field_72448_b, f8 + avec3d[0].field_72449_c).func_187315_a((double)f2, (double)f4).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        buffer.func_181662_b(f6 + avec3d[1].field_72450_a, f7 + avec3d[1].field_72448_b, f8 + avec3d[1].field_72449_c).func_187315_a((double)f2, (double)f3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        buffer.func_181662_b(f6 + avec3d[2].field_72450_a, f7 + avec3d[2].field_72448_b, f8 + avec3d[2].field_72449_c).func_187315_a((double)f, (double)f3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        buffer.func_181662_b(f6 + avec3d[3].field_72450_a, f7 + avec3d[3].field_72448_b, f8 + avec3d[3].field_72449_c).func_187315_a((double)f, (double)f4).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179126_j();
        GlStateManager.func_179084_k();
        GlStateManager.func_179092_a(516, 0.1f);
    }
    
    public int func_189214_a(final float p_189214_1_) {
        float f = (this.field_70546_d + p_189214_1_) / this.field_70547_e;
        f = MathHelper.func_76131_a(f, 0.0f, 1.0f);
        final int i = super.func_189214_a(p_189214_1_);
        int j = i & 0xFF;
        final int k = i >> 16 & 0xFF;
        j += (int)(f * 15.0f * 16.0f);
        if (j > 240) {
            j = 240;
        }
        return j | k << 16;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.9599999785423279;
        this.field_187130_j *= 0.9599999785423279;
        this.field_187131_k *= 0.9599999785423279;
    }
    
    public int func_70537_b() {
        return 3;
    }
    
    static {
        PARTICLES_TEXTURE = new ResourceLocation("conarm:textures/particles/soul.png");
    }
}
