// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.fx;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import com.zeitheron.thaumicadditions.client.render.entity.RenderEntityEssentiaShot;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import net.minecraft.world.World;
import com.zeitheron.hammercore.client.particle.api.SimpleParticle;

public class FXColoredDrop extends SimpleParticle
{
    public FXColoredDrop(final World worldIn, final double posXIn, final double posYIn, final double posZIn, final int rgb) {
        super(worldIn, posXIn, posYIn, posZIn);
        this.field_187129_i *= 0.30000001192092896;
        this.field_187130_j = 0.0;
        this.field_187131_k *= 0.30000001192092896;
        this.field_70552_h = ColorHelper.getRed(rgb);
        this.field_70553_i = ColorHelper.getGreen(rgb);
        this.field_70551_j = ColorHelper.getBlue(rgb);
        this.field_82339_as = 1.0f;
        this.func_70536_a(19 + this.field_187136_p.nextInt(4));
        this.func_187115_a(0.01f, 0.01f);
        this.field_70545_g = 0.06f;
        this.field_70547_e = (int)(8.0 / (Math.random() * 0.8 + 0.2));
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.field_187130_j -= this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.9800000190734863;
        this.field_187130_j *= 0.9800000190734863;
        this.field_187131_k *= 0.9800000190734863;
        if (this.field_70547_e-- <= 0) {
            this.func_187112_i();
        }
        if (this.field_187132_l) {
            if (Math.random() < 0.5) {
                this.func_187112_i();
            }
            this.field_187129_i *= 0.699999988079071;
            this.field_187131_k *= 0.699999988079071;
        }
        final BlockPos blockpos = new BlockPos(this.field_187126_f, this.field_187127_g, this.field_187128_h);
        final IBlockState iblockstate = this.field_187122_b.func_180495_p(blockpos);
        final Material material = iblockstate.func_185904_a();
        if (material.func_76224_d() || material.func_76220_a()) {
            double d0;
            if (iblockstate.func_177230_c() instanceof BlockLiquid) {
                d0 = 1.0f - BlockLiquid.func_149801_b((int)iblockstate.func_177229_b((IProperty)BlockLiquid.field_176367_b));
            }
            else {
                d0 = iblockstate.func_185900_c((IBlockAccess)this.field_187122_b, blockpos).field_72337_e;
            }
            final double d2 = MathHelper.func_76128_c(this.field_187127_g) + d0;
            if (this.field_187127_g < d2) {
                this.func_187112_i();
            }
        }
    }
    
    public void doRenderParticle(final double x, final double y, final double z, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        UtilsFX.bindTexture(RenderEntityEssentiaShot.ESSENTIA_DROP);
        float f = this.field_94054_b / 16.0f;
        float f2 = f + 0.0624375f;
        float f3 = this.field_94055_c / 16.0f;
        float f4 = f3 + 0.0624375f;
        final float f5 = 0.1f * this.field_70544_f;
        if (this.field_187119_C != null) {
            f = this.field_187119_C.func_94209_e();
            f2 = this.field_187119_C.func_94212_f();
            f3 = this.field_187119_C.func_94206_g();
            f4 = this.field_187119_C.func_94210_h();
        }
        final float f6 = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - FXColoredDrop.field_70556_an);
        final float f7 = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - FXColoredDrop.field_70554_ao);
        final float f8 = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - FXColoredDrop.field_70555_ap);
        final int i = this.func_189214_a(partialTicks);
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        final Vec3d[] avec3d = { new Vec3d((double)(-rotationX * f5 - rotationXY * f5), (double)(-rotationZ * f5), (double)(-rotationYZ * f5 - rotationXZ * f5)), new Vec3d((double)(-rotationX * f5 + rotationXY * f5), (double)(rotationZ * f5), (double)(-rotationYZ * f5 + rotationXZ * f5)), new Vec3d((double)(rotationX * f5 + rotationXY * f5), (double)(rotationZ * f5), (double)(rotationYZ * f5 + rotationXZ * f5)), new Vec3d((double)(rotationX * f5 - rotationXY * f5), (double)(-rotationZ * f5), (double)(rotationYZ * f5 - rotationXZ * f5)) };
        if (this.field_190014_F != 0.0f) {
            final float f9 = this.field_190014_F + (this.field_190014_F - this.field_190015_G) * partialTicks;
            final float f10 = MathHelper.func_76134_b(f9 * 0.5f);
            final float f11 = MathHelper.func_76126_a(f9 * 0.5f) * (float)FXColoredDrop.field_190016_K.field_72450_a;
            final float f12 = MathHelper.func_76126_a(f9 * 0.5f) * (float)FXColoredDrop.field_190016_K.field_72448_b;
            final float f13 = MathHelper.func_76126_a(f9 * 0.5f) * (float)FXColoredDrop.field_190016_K.field_72449_c;
            final Vec3d vec3d = new Vec3d((double)f11, (double)f12, (double)f13);
            for (int l = 0; l < 4; ++l) {
                avec3d[l] = vec3d.func_186678_a(2.0 * avec3d[l].func_72430_b(vec3d)).func_178787_e(avec3d[l].func_186678_a(f10 * f10 - vec3d.func_72430_b(vec3d))).func_178787_e(vec3d.func_72431_c(avec3d[l]).func_186678_a((double)(2.0f * f10)));
            }
        }
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
        buffer.func_181662_b(f6 + avec3d[0].field_72450_a, f7 + avec3d[0].field_72448_b, f8 + avec3d[0].field_72449_c).func_187315_a((double)f2, (double)f4).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        buffer.func_181662_b(f6 + avec3d[1].field_72450_a, f7 + avec3d[1].field_72448_b, f8 + avec3d[1].field_72449_c).func_187315_a((double)f2, (double)f3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        buffer.func_181662_b(f6 + avec3d[2].field_72450_a, f7 + avec3d[2].field_72448_b, f8 + avec3d[2].field_72449_c).func_187315_a((double)f, (double)f3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        buffer.func_181662_b(f6 + avec3d[3].field_72450_a, f7 + avec3d[3].field_72448_b, f8 + avec3d[3].field_72449_c).func_187315_a((double)f, (double)f4).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
    }
}
