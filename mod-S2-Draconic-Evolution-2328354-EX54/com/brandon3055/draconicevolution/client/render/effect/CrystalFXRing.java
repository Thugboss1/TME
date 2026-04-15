// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.effect;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import com.brandon3055.draconicevolution.client.DEParticles;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import com.brandon3055.draconicevolution.blocks.energynet.EnergyCrystal;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.client.particle.IGLFXHandler;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalBase;

public class CrystalFXRing extends CrystalGLFXBase<TileCrystalBase>
{
    private long rSeed;
    public static final IGLFXHandler FX_HANDLER;
    
    public CrystalFXRing(final World worldIn, final TileCrystalBase tile) {
        super(worldIn, tile);
        this.rSeed = 0L;
        this.field_94054_b = 3 + tile.getTier();
        this.field_70546_d = worldIn.field_73012_v.nextInt(1024);
        this.rSeed = tile.func_174877_v().func_177986_g();
    }
    
    @Override
    public void func_189213_a() {
        if (this.ticksTillDeath-- <= 0) {
            this.func_187112_i();
        }
        final float[] r = { 0.0f, 0.8f, 1.0f };
        final float[] g = { 0.8f, 0.1f, 0.7f };
        final float[] b = { 1.0f, 1.0f, 0.2f };
        this.field_70552_h = r[((TileCrystalBase)this.tile).getTier()];
        this.field_70553_i = g[((TileCrystalBase)this.tile).getTier()];
        this.field_70551_j = b[((TileCrystalBase)this.tile).getTier()];
    }
    
    @Override
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        if (!this.renderEnabled) {
            return;
        }
        final boolean wierless = ((TileCrystalBase)this.tile).getType() == EnergyCrystal.CrystalType.WIRELESS;
        this.field_187136_p.setSeed(this.rSeed);
        final float animTime = ClientEventHandler.elapsedTicks + this.field_70546_d + partialTicks;
        final float renderX = (float)(this.field_187126_f - CrystalFXRing.field_70556_an);
        final float renderY = (float)(this.field_187127_g - CrystalFXRing.field_70554_ao);
        final float renderZ = (float)(this.field_187128_h - CrystalFXRing.field_70555_ap);
        final double mipLevel = Math.max(0.0, Math.min(1.0, (entity.func_70092_e(this.field_187126_f, this.field_187127_g, this.field_187128_h) - 20.0) / 600.0));
        final double pCount = 20.0 + 80.0 * (1.0 - mipLevel);
        for (int i = 0; i < pCount; ++i) {
            double rotation = i / pCount * 6.282 + animTime / 80.0;
            final float rFloat3 = this.field_187136_p.nextFloat();
            final float rFloat4 = this.field_187136_p.nextFloat();
            float scale = 0.01f + rFloat4 * 0.05f + (float)mipLevel * 0.2f;
            final float a = 1.0f;
            float r = this.field_70552_h;
            float g = this.field_70553_i;
            float b = this.field_70551_j;
            rotation -= 0.05000000074505806;
            final double subRotationRadius = 0.1 * rFloat3 + 0.02;
            final double dir = this.field_187136_p.nextBoolean() ? 1.0 : -1.0;
            final double sy = Math.cos(dir * rotation * (rFloat3 * 10.0f) * (1.0f - this.field_187136_p.nextFloat() * 0.2f)) * subRotationRadius;
            final double sx = Math.sin(dir * rotation * (rFloat3 * 10.0f) * (1.0f - this.field_187136_p.nextFloat() * 0.2f)) * subRotationRadius;
            float drawY = renderY + (float)sy;
            double renderRadius = 0.4 + sx;
            double ox = Math.sin(rotation) * renderRadius;
            double oz = Math.cos(rotation) * renderRadius;
            float drawX = renderX + (float)ox;
            float drawZ = renderZ + (float)oz;
            this.field_94054_b = ClientEventHandler.elapsedTicks % 5;
            this.field_94055_c = 1;
            float minU = this.field_94054_b / this.texturesPerRow;
            float maxU = minU + 1.0f / this.texturesPerRow;
            float minV = this.field_94055_c / this.texturesPerRow;
            float maxV = minV + 1.0f / this.texturesPerRow;
            vertexbuffer.func_181662_b((double)(drawX - rotationX * scale - rotationXY * scale), (double)(drawY - rotationZ * scale), (double)(drawZ - rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)maxU, (double)maxV).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b((double)(drawX - rotationX * scale + rotationXY * scale), (double)(drawY + rotationZ * scale), (double)(drawZ - rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)maxU, (double)minV).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b((double)(drawX + rotationX * scale + rotationXY * scale), (double)(drawY + rotationZ * scale), (double)(drawZ + rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)minU, (double)minV).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b((double)(drawX + rotationX * scale - rotationXY * scale), (double)(drawY - rotationZ * scale), (double)(drawZ + rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)minU, (double)maxV).func_181666_a(r, g, b, a).func_181675_d();
            scale = 0.01f + rFloat4 * 0.04f * (float)Math.sin((animTime + i) / 30.0f) + (float)mipLevel * 0.05f;
            rotation = i / pCount * 6.282 + animTime / 200.0;
            rotation -= 0.05000000074505806;
            renderRadius = 0.4;
            ox = Math.sin(rotation) * renderRadius;
            oz = Math.cos(rotation) * renderRadius;
            drawX = renderX + (float)ox;
            drawY = renderY;
            drawZ = renderZ + (float)oz;
            r = (wierless ? 1.0f : 0.0f);
            g = (wierless ? 0.0f : 1.0f);
            b = (wierless ? 0.0f : 1.0f);
            this.field_94054_b = 0;
            this.field_94055_c = 0;
            minU = this.field_94054_b / this.texturesPerRow;
            maxU = minU + 1.0f / this.texturesPerRow;
            minV = this.field_94055_c / this.texturesPerRow;
            maxV = minV + 1.0f / this.texturesPerRow;
            vertexbuffer.func_181662_b((double)(drawX - rotationX * scale - rotationXY * scale), (double)(drawY - rotationZ * scale), (double)(drawZ - rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)maxU, (double)maxV).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b((double)(drawX - rotationX * scale + rotationXY * scale), (double)(drawY + rotationZ * scale), (double)(drawZ - rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)maxU, (double)minV).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b((double)(drawX + rotationX * scale + rotationXY * scale), (double)(drawY + rotationZ * scale), (double)(drawZ + rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)minU, (double)minV).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b((double)(drawX + rotationX * scale - rotationXY * scale), (double)(drawY - rotationZ * scale), (double)(drawZ + rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)minU, (double)maxV).func_181666_a(r, g, b, a).func_181675_d();
        }
    }
    
    public IGLFXHandler getFXHandler() {
        return CrystalFXRing.FX_HANDLER;
    }
    
    static {
        FX_HANDLER = (IGLFXHandler)new IGLFXHandler() {
            public void preDraw(final int layer, final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateTracker.pushState();
                GlStateManager.func_179132_a(false);
                GlStateManager.func_179129_p();
                GlStateManager.func_179092_a(516, 0.0f);
                ResourceHelperDE.bindTexture(DEParticles.DE_SHEET);
                vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            }
            
            public void postDraw(final int layer, final BufferBuilder vertexbuffer, final Tessellator tessellator) {
                tessellator.func_178180_c().func_181674_a(0.0f, 0.0f, 0.0f);
                tessellator.func_78381_a();
                GlStateTracker.popState();
            }
        };
    }
}
