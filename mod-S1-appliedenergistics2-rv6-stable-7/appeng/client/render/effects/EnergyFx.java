// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.effects;

import appeng.api.util.AEPartLocation;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.math.MathHelper;
import appeng.client.render.textures.ParticleTextures;
import net.minecraft.item.Item;
import net.minecraft.world.World;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.ParticleBreaking;

@SideOnly(Side.CLIENT)
public class EnergyFx extends ParticleBreaking
{
    private final TextureAtlasSprite particleTextureIndex;
    private final int startBlkX;
    private final int startBlkY;
    private final int startBlkZ;
    
    public EnergyFx(final World par1World, final double par2, final double par4, final double par6, final Item par8Item) {
        super(par1World, par2, par4, par6, par8Item);
        this.field_70545_g = 0.0f;
        this.field_70551_j = 1.0f;
        this.field_70553_i = 1.0f;
        this.field_70552_h = 1.0f;
        this.field_82339_as = 1.4f;
        this.field_70544_f = 3.5f;
        this.particleTextureIndex = ParticleTextures.BlockEnergyParticle;
        this.startBlkX = MathHelper.func_76128_c(this.field_187126_f);
        this.startBlkY = MathHelper.func_76128_c(this.field_187127_g);
        this.startBlkZ = MathHelper.func_76128_c(this.field_187128_h);
    }
    
    public int func_70537_b() {
        return 1;
    }
    
    public void func_180434_a(final BufferBuilder par1Tessellator, final Entity p_180434_2_, final float partialTicks, final float par3, final float par4, final float par5, final float par6, final float par7) {
        final float f6 = this.particleTextureIndex.func_94209_e();
        final float f7 = this.particleTextureIndex.func_94212_f();
        final float f8 = this.particleTextureIndex.func_94206_g();
        final float f9 = this.particleTextureIndex.func_94210_h();
        final float f10 = 0.1f * this.field_70544_f;
        final float f11 = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - EnergyFx.field_70556_an);
        final float f12 = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - EnergyFx.field_70554_ao);
        final float f13 = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - EnergyFx.field_70555_ap);
        final int blkX = MathHelper.func_76128_c(this.field_187126_f);
        final int blkY = MathHelper.func_76128_c(this.field_187127_g);
        final int blkZ = MathHelper.func_76128_c(this.field_187128_h);
        if (blkX == this.startBlkX && blkY == this.startBlkY && blkZ == this.startBlkZ) {
            final int i = this.func_189214_a(partialTicks);
            final int j = i >> 16 & 0xFFFF;
            final int k = i & 0xFFFF;
            final float f14 = 1.0f;
            par1Tessellator.func_181662_b((double)(f11 - par3 * f10 - par6 * f10), (double)(f12 - par4 * f10), (double)(f13 - par5 * f10 - par7 * f10)).func_187315_a((double)f7, (double)f9).func_181666_a(this.field_70552_h * 1.0f, this.field_70553_i * 1.0f, this.field_70551_j * 1.0f, this.field_82339_as).func_187314_a(j, k).func_181675_d();
            par1Tessellator.func_181662_b((double)(f11 - par3 * f10 + par6 * f10), (double)(f12 + par4 * f10), (double)(f13 - par5 * f10 + par7 * f10)).func_187315_a((double)f7, (double)f8).func_181666_a(this.field_70552_h * 1.0f, this.field_70553_i * 1.0f, this.field_70551_j * 1.0f, this.field_82339_as).func_187314_a(j, k).func_181675_d();
            par1Tessellator.func_181662_b((double)(f11 + par3 * f10 + par6 * f10), (double)(f12 + par4 * f10), (double)(f13 + par5 * f10 + par7 * f10)).func_187315_a((double)f6, (double)f8).func_181666_a(this.field_70552_h * 1.0f, this.field_70553_i * 1.0f, this.field_70551_j * 1.0f, this.field_82339_as).func_187314_a(j, k).func_181675_d();
            par1Tessellator.func_181662_b((double)(f11 + par3 * f10 - par6 * f10), (double)(f12 - par4 * f10), (double)(f13 + par5 * f10 - par7 * f10)).func_187315_a((double)f6, (double)f9).func_181666_a(this.field_70552_h * 1.0f, this.field_70553_i * 1.0f, this.field_70551_j * 1.0f, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        }
    }
    
    public void fromItem(final AEPartLocation d) {
        this.field_187126_f += 0.2 * d.xOffset;
        this.field_187127_g += 0.2 * d.yOffset;
        this.field_187128_h += 0.2 * d.zOffset;
        this.field_70544_f *= 0.8f;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
        this.field_187130_j -= 0.04 * this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.9800000190734863;
        this.field_187130_j *= 0.9800000190734863;
        this.field_187131_k *= 0.9800000190734863;
        this.field_70544_f *= 0.89f;
        this.field_82339_as *= 0.89f;
    }
    
    public void setMotionX(final float motionX) {
        this.field_187129_i = motionX;
    }
    
    public void setMotionY(final float motionY) {
        this.field_187130_j = motionY;
    }
    
    public void setMotionZ(final float motionZ) {
        this.field_187131_k = motionZ;
    }
}
