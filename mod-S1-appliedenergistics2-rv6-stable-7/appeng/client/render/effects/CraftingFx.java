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
public class CraftingFx extends ParticleBreaking
{
    private final TextureAtlasSprite particleTextureIndex;
    private final int startBlkX;
    private final int startBlkY;
    private final int startBlkZ;
    
    public CraftingFx(final World par1World, final double par2, final double par4, final double par6, final Item par8Item) {
        super(par1World, par2, par4, par6, par8Item);
        this.field_70545_g = 0.0f;
        this.field_70551_j = 1.0f;
        this.field_70553_i = 0.9f;
        this.field_70552_h = 1.0f;
        this.field_82339_as = 1.3f;
        this.field_70544_f = 1.5f;
        this.particleTextureIndex = ParticleTextures.BlockEnergyParticle;
        this.field_70547_e /= (int)1.2;
        this.startBlkX = MathHelper.func_76128_c(this.field_187126_f);
        this.startBlkY = MathHelper.func_76128_c(this.field_187127_g);
        this.startBlkZ = MathHelper.func_76128_c(this.field_187128_h);
    }
    
    public int func_70537_b() {
        return 1;
    }
    
    public void func_180434_a(final BufferBuilder par1Tessellator, final Entity p_180434_2_, final float partialTick, final float x, final float y, final float z, final float rx, final float rz) {
        if (partialTick < 0.0f || partialTick > 1.0f) {
            return;
        }
        final float f6 = this.particleTextureIndex.func_94209_e();
        final float f7 = this.particleTextureIndex.func_94212_f();
        final float f8 = this.particleTextureIndex.func_94206_g();
        final float f9 = this.particleTextureIndex.func_94210_h();
        final float scale = 0.1f * this.field_70544_f;
        float offX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTick);
        float offY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTick);
        float offZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTick);
        final int blkX = MathHelper.func_76141_d(offX);
        final int blkY = MathHelper.func_76141_d(offY);
        final int blkZ = MathHelper.func_76141_d(offZ);
        if (blkX == this.startBlkX && blkY == this.startBlkY && blkZ == this.startBlkZ) {
            offX -= (float)CraftingFx.field_70556_an;
            offY -= (float)CraftingFx.field_70554_ao;
            offZ -= (float)CraftingFx.field_70555_ap;
            final int i = this.func_189214_a(partialTick);
            final int j = i >> 16 & 0xFFFF;
            final int k = i & 0xFFFF;
            final float f10 = 1.0f;
            par1Tessellator.func_181662_b((double)(offX - x * scale - rx * scale), (double)(offY - y * scale), (double)(offZ - z * scale - rz * scale)).func_187315_a((double)f7, (double)f9).func_181666_a(this.field_70552_h * 1.0f, this.field_70553_i * 1.0f, this.field_70551_j * 1.0f, this.field_82339_as).func_187314_a(j, k).func_181675_d();
            par1Tessellator.func_181662_b((double)(offX - x * scale + rx * scale), (double)(offY + y * scale), (double)(offZ - z * scale + rz * scale)).func_187315_a((double)f7, (double)f8).func_181666_a(this.field_70552_h * 1.0f, this.field_70553_i * 1.0f, this.field_70551_j * 1.0f, this.field_82339_as).func_187314_a(j, k).func_181675_d();
            par1Tessellator.func_181662_b((double)(offX + x * scale + rx * scale), (double)(offY + y * scale), (double)(offZ + z * scale + rz * scale)).func_187315_a((double)f6, (double)f8).func_181666_a(this.field_70552_h * 1.0f, this.field_70553_i * 1.0f, this.field_70551_j * 1.0f, this.field_82339_as).func_187314_a(j, k).func_181675_d();
            par1Tessellator.func_181662_b((double)(offX + x * scale - rx * scale), (double)(offY - y * scale), (double)(offZ + z * scale - rz * scale)).func_187315_a((double)f6, (double)f9).func_181666_a(this.field_70552_h * 1.0f, this.field_70553_i * 1.0f, this.field_70551_j * 1.0f, this.field_82339_as).func_187314_a(j, k).func_181675_d();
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
        this.field_70544_f *= 0.51f;
        this.field_82339_as *= 0.51f;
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
