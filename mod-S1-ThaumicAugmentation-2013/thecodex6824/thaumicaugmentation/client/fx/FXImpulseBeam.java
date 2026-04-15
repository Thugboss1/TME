// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.fx;

import net.minecraft.client.particle.ParticleManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import thaumcraft.client.fx.ParticleEngine;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.world.World;
import java.util.function.Function;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.particle.Particle;

public class FXImpulseBeam extends Particle
{
    protected static final ResourceLocation BEAM;
    protected EntityLivingBase source;
    protected double offset;
    protected float length;
    protected float rotYaw;
    protected float rotPitch;
    protected float prevYaw;
    protected float prevPitch;
    protected double tXPrev;
    protected double tYPrev;
    protected double tZPrev;
    protected double tX;
    protected double tY;
    protected double tZ;
    protected float endMod;
    protected boolean reverse;
    protected boolean pulse;
    protected int rotationSpeed;
    protected float size;
    protected float prevSize;
    protected int impact;
    protected boolean follow;
    protected boolean posSet;
    protected Function<FXImpulseBeam, Float> alphaFunc;
    protected boolean endsLoop;
    
    public FXImpulseBeam(final World world, final EntityLivingBase entity, final double tx, final double ty, final double tz, final float r, final float g, final float b, final int maxAge) {
        super(world, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 0.0, 0.0, 0.0);
        this.endMod = 1.0f;
        this.pulse = true;
        this.offset = entity.field_70131_O / 2.0f + 0.25;
        this.field_70552_h = r;
        this.field_70553_i = g;
        this.field_70551_j = b;
        this.source = entity;
        this.size = 1.0f;
        this.func_187115_a(0.02f, 0.02f);
        this.tX = tx;
        this.tY = ty;
        this.tZ = tz;
        this.tXPrev = this.tX;
        this.tYPrev = this.tY;
        this.tZPrev = this.tZ;
        this.alphaFunc = (Function<FXImpulseBeam, Float>)(obj -> 0.4f);
        final Vec3d pos = ThaumicAugmentation.proxy.getRenderHelper().estimateImpulseCannonFiringPoint(this.source, 1.0f);
        this.field_187126_f = pos.field_72450_a;
        this.field_187127_g = pos.field_72448_b;
        this.field_187128_h = pos.field_72449_c;
        final double dx = this.field_187126_f - this.tX;
        final double dy = this.field_187127_g - this.tY;
        final double dz = this.field_187128_h - this.tZ;
        this.length = MathHelper.func_76133_a(dx * dx + dy * dy + dz * dz);
        final double y = MathHelper.func_76133_a(dx * dx + dz * dz);
        this.rotYaw = (float)Math.toDegrees(Math.atan2(dx, dz));
        this.rotPitch = (float)MathHelper.func_76138_g(Math.toDegrees(Math.atan2(dy, y)));
        this.prevYaw = this.rotYaw;
        this.prevPitch = this.rotPitch;
        this.field_70547_e = maxAge;
    }
    
    public void setAlphaFunc(final Function<FXImpulseBeam, Float> func) {
        this.alphaFunc = func;
    }
    
    public Function<FXImpulseBeam, Float> getAlphaFunc() {
        return this.alphaFunc;
    }
    
    public void updateBeamTarget(final double tx, final double ty, final double tz) {
        this.tX = tx;
        this.tY = ty;
        this.tZ = tz;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.tXPrev = this.tX;
        this.tYPrev = this.tY;
        this.tZPrev = this.tZ;
        this.prevYaw = this.rotYaw;
        this.prevPitch = this.rotPitch;
        if (this.impact > 0) {
            --this.impact;
        }
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
    }
    
    public void setEndMod(final float mod) {
        this.endMod = mod;
    }
    
    public void setReverse(final boolean rev) {
        this.reverse = rev;
    }
    
    public void setPulse(final boolean p) {
        this.pulse = p;
    }
    
    public void setRotationspeed(final int speed) {
        this.rotationSpeed = speed;
    }
    
    public void setFollowOwner(final boolean f) {
        this.follow = f;
    }
    
    public void setImpactTicks(final int ticks) {
        this.impact = ticks;
    }
    
    public void setSize(final float newSize) {
        this.size = newSize;
    }
    
    public int getAge() {
        return this.field_70546_d;
    }
    
    public int getMaxAge() {
        return this.field_70547_e;
    }
    
    public void setEndsLoop(final boolean loop) {
        this.endsLoop = loop;
    }
    
    public void renderStartAndEnd(final BufferBuilder buffer, final float partialTicks, final float f1, final float f2, final float f3, final float f4, final float f5) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ParticleEngine.particleTexture);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int maxParticles = TAConfig.reducedEffects.getValue() ? 2 : 3;
        for (int i = 0; i < maxParticles; ++i) {
            final int part = this.endsLoop ? ((this.field_70546_d + i * 2) % 16) : Math.min(this.field_70546_d + i * 2, 16);
            final float var8 = part / 16.0f;
            final float var9 = var8 + 0.0624375f;
            final float var10 = 0.8126875f;
            final float var11 = var10 + 0.0624375f;
            final float var12 = this.endMod / 2.0f;
            final float var13 = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - FXImpulseBeam.field_70556_an);
            final float var14 = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - FXImpulseBeam.field_70554_ao);
            final float var15 = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - FXImpulseBeam.field_70555_ap);
            final int j = 0;
            final int k = 200;
            final float op = this.alphaFunc.apply(this);
            buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
            buffer.func_181662_b((double)(var13 - f1 * var12 - f4 * var12), (double)(var14 - f2 * var12), (double)(var15 - f3 * var12 - f5 * var12)).func_187315_a((double)var9, (double)var11).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, op).func_187314_a(j, k).func_181675_d();
            buffer.func_181662_b((double)(var13 - f1 * var12 + f4 * var12), (double)(var14 + f2 * var12), (double)(var15 - f3 * var12 + f5 * var12)).func_187315_a((double)var9, (double)var10).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, op).func_187314_a(j, k).func_181675_d();
            buffer.func_181662_b((double)(var13 + f1 * var12 + f4 * var12), (double)(var14 + f2 * var12), (double)(var15 + f3 * var12 + f5 * var12)).func_187315_a((double)var8, (double)var10).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, op).func_187314_a(j, k).func_181675_d();
            buffer.func_181662_b((double)(var13 + f1 * var12 - f4 * var12), (double)(var14 - f2 * var12), (double)(var15 + f3 * var12 - f5 * var12)).func_187315_a((double)var8, (double)var11).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, op).func_187314_a(j, k).func_181675_d();
            Tessellator.func_178181_a().func_78381_a();
        }
        if (this.impact > 0) {
            for (int i = 0; i < maxParticles; ++i) {
                final int part = this.endsLoop ? ((this.field_70546_d + i * 2) % 16) : Math.min(this.field_70546_d + i * 2, 16);
                final float var8 = part / 16.0f;
                final float var9 = var8 + 0.0624375f;
                final float var10 = 0.8126875f;
                final float var11 = var10 + 0.0624375f;
                final float var12 = this.endMod / 2.0f;
                final float var13 = (float)(this.tXPrev + (this.tX - this.tXPrev) * partialTicks - FXImpulseBeam.field_70556_an);
                final float var14 = (float)(this.tYPrev + (this.tY - this.tYPrev) * partialTicks - FXImpulseBeam.field_70554_ao);
                final float var15 = (float)(this.tZPrev + (this.tZ - this.tZPrev) * partialTicks - FXImpulseBeam.field_70555_ap);
                final int j = 0;
                final int k = 200;
                final float op = this.alphaFunc.apply(this);
                buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
                buffer.func_181662_b((double)(var13 - f1 * var12 - f4 * var12), (double)(var14 - f2 * var12), (double)(var15 - f3 * var12 - f5 * var12)).func_187315_a((double)var9, (double)var11).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, op).func_187314_a(j, k).func_181675_d();
                buffer.func_181662_b((double)(var13 - f1 * var12 + f4 * var12), (double)(var14 + f2 * var12), (double)(var15 - f3 * var12 + f5 * var12)).func_187315_a((double)var9, (double)var10).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, op).func_187314_a(j, k).func_181675_d();
                buffer.func_181662_b((double)(var13 + f1 * var12 + f4 * var12), (double)(var14 + f2 * var12), (double)(var15 + f3 * var12 + f5 * var12)).func_187315_a((double)var8, (double)var10).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, op).func_187314_a(j, k).func_181675_d();
                buffer.func_181662_b((double)(var13 + f1 * var12 - f4 * var12), (double)(var14 - f2 * var12), (double)(var15 + f3 * var12 - f5 * var12)).func_187315_a((double)var8, (double)var11).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, op).func_187314_a(j, k).func_181675_d();
                Tessellator.func_178181_a().func_78381_a();
            }
        }
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179121_F();
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179094_E();
        final float slide = (float)Minecraft.func_71410_x().field_71439_g.field_70173_aa;
        float rot = 0.0f;
        if (this.rotationSpeed > 0.0f) {
            rot = this.field_187122_b.field_73011_w.getWorldTime() % (360 / this.rotationSpeed) * this.rotationSpeed + this.rotationSpeed * partialTicks;
        }
        float cSize = this.size;
        if (this.pulse) {
            cSize = Math.min(this.field_70546_d / 4.0f, 1.0f);
            cSize = this.prevSize + (cSize - this.prevSize) * partialTicks;
        }
        final float op = this.alphaFunc.apply(this);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(FXImpulseBeam.BEAM);
        GlStateManager.func_187403_b(3553, 10242, 10497.0f);
        GlStateManager.func_187403_b(3553, 10243, 10497.0f);
        GlStateManager.func_179129_p();
        float var11 = slide + partialTicks;
        if (this.reverse) {
            var11 *= -1.0f;
        }
        final float var12 = -var11 * 0.2f - MathHelper.func_76141_d(-var11 * 0.1f);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        GlStateManager.func_179132_a(false);
        if (this.follow || !this.posSet) {
            final Vec3d pos = ThaumicAugmentation.proxy.getRenderHelper().estimateImpulseCannonFiringPoint(this.source, 1.0f);
            this.field_187126_f = pos.field_72450_a;
            this.field_187127_g = pos.field_72448_b;
            this.field_187128_h = pos.field_72449_c;
            this.posSet = true;
        }
        final double dx = this.field_187126_f - this.tX;
        final double dy = this.field_187127_g - this.tY;
        final double dz = this.field_187128_h - this.tZ;
        this.length = MathHelper.func_76133_a(dx * dx + dy * dy + dz * dz);
        final double y = MathHelper.func_76133_a(dx * dx + dz * dz);
        this.rotYaw = (float)Math.toDegrees(Math.atan2(dx, dz));
        this.rotPitch = (float)MathHelper.func_76138_g(Math.toDegrees(Math.atan2(dy, y)));
        GlStateManager.func_179137_b(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - FXImpulseBeam.field_70556_an, this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - FXImpulseBeam.field_70554_ao, this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - FXImpulseBeam.field_70555_ap);
        final float ry = this.prevYaw + (this.rotYaw - this.prevYaw) * partialTicks;
        final float rp = this.prevPitch + (this.rotPitch - this.prevPitch) * partialTicks;
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(180.0f + ry, 0.0f, 0.0f, -1.0f);
        GlStateManager.func_179114_b(rp, 1.0f, 0.0f, 0.0f);
        final double var13 = -0.15 * cSize;
        final double var14 = 0.15 * cSize;
        final double var44b = -0.15 * cSize * this.endMod;
        final double var17b = 0.15 * cSize * this.endMod;
        final int i = 200;
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        GlStateManager.func_179114_b(rot, 0.0f, 1.0f, 0.0f);
        for (int t = 0; t < 3; ++t) {
            final double var15 = this.length * cSize;
            final double var16 = 0.0;
            final double var17 = 1.0;
            final double var18 = -1.0f + var12 + t / 3.0f;
            final double var19 = this.length * cSize + var18;
            GlStateManager.func_179114_b(60.0f, 0.0f, 1.0f, 0.0f);
            buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
            buffer.func_181662_b(var44b, var15, 0.0).func_187315_a(var17, var19).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, op).func_187314_a(j, k).func_181675_d();
            buffer.func_181662_b(var13, 0.0, 0.0).func_187315_a(var17, var18).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, op).func_187314_a(j, k).func_181675_d();
            buffer.func_181662_b(var14, 0.0, 0.0).func_187315_a(var16, var18).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, op).func_187314_a(j, k).func_181675_d();
            buffer.func_181662_b(var17b, var15, 0.0).func_187315_a(var16, var19).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, op).func_187314_a(j, k).func_181675_d();
            Tessellator.func_178181_a().func_78381_a();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179132_a(true);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179084_k();
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
        this.renderStartAndEnd(buffer, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ParticleManager.field_110737_b);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
        this.prevSize = cSize;
    }
    
    static {
        BEAM = new ResourceLocation("thaumcraft", "textures/misc/beam1.png");
    }
}
