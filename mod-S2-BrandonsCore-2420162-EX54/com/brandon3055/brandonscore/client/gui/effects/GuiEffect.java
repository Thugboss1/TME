// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.effects;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import java.util.Random;

public class GuiEffect
{
    protected double prevPosX;
    protected double prevPosY;
    protected double posX;
    protected double posY;
    protected double motionX;
    protected double motionY;
    protected boolean isExpired;
    protected Random rand;
    protected int particleTextureIndexX;
    protected int particleTextureIndexY;
    protected int particleAge;
    protected int particleMaxAge;
    protected float particleScale;
    protected float particleGravity;
    protected float particleRed;
    protected float particleGreen;
    protected float particleBlue;
    protected float particleAlpha;
    public static double interpPosX;
    public static double interpPosY;
    private World world;
    public double zLevel;
    
    protected GuiEffect(final World world, final double posX, final double posY) {
        this.zLevel = 0.0;
        this.world = world;
        this.rand = new Random();
        this.particleAlpha = 1.0f;
        this.setPosition(posX, posY);
        this.prevPosX = posX;
        this.prevPosY = posY;
        final float particleRed = 1.0f;
        this.particleBlue = particleRed;
        this.particleGreen = particleRed;
        this.particleRed = particleRed;
        this.particleScale = (this.rand.nextFloat() * 0.5f + 0.5f) * 2.0f;
        this.particleMaxAge = (int)(4.0f / (this.rand.nextFloat() * 0.9f + 0.1f));
        this.particleAge = 0;
    }
    
    public GuiEffect(final World world, final double xCoord, final double yCoord, final double xSpeed, final double ySpeed) {
        this(world, xCoord, yCoord);
        this.motionX = xSpeed + (Math.random() * 2.0 - 1.0) * 0.4000000059604645;
        this.motionY = ySpeed + (Math.random() * 2.0 - 1.0) * 0.4000000059604645;
        final float f = (float)(Math.random() + Math.random() + 1.0) * 0.15f;
        final float f2 = MathHelper.func_76133_a(this.motionX * this.motionX + this.motionY * this.motionY);
        this.motionX = this.motionX / f2 * f * 0.4000000059604645;
        this.motionY = this.motionY / f2 * f * 0.4000000059604645 + 0.10000000149011612;
    }
    
    public GuiEffect multiplyVelocity(final float multiplier) {
        this.motionX *= multiplier;
        this.motionY = (this.motionY - 0.10000000149011612) * multiplier + 0.10000000149011612;
        return this;
    }
    
    public GuiEffect setScale(final float scale) {
        this.particleScale = scale;
        return this;
    }
    
    public void setRBGColorF(final float particleRedIn, final float particleGreenIn, final float particleBlueIn) {
        this.particleRed = particleRedIn;
        this.particleGreen = particleGreenIn;
        this.particleBlue = particleBlueIn;
    }
    
    public void setAlphaF(final float alpha) {
        this.particleAlpha = alpha;
    }
    
    public boolean isTransparent() {
        return true;
    }
    
    public void setMaxAge(final int p_187114_1_) {
        this.particleMaxAge = p_187114_1_;
    }
    
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        if (this.particleAge++ >= this.particleMaxAge) {
            this.setExpired();
        }
        this.motionY -= 0.04 * this.particleGravity;
        this.moveEntity(this.motionX, this.motionY);
        this.motionX *= 0.9800000190734863;
        this.motionY *= 0.9800000190734863;
    }
    
    public void renderParticle(final float partialTicks) {
        final float minU = this.particleTextureIndexX / 8.0f;
        final float maxU = minU + 0.125f;
        final float minV = this.particleTextureIndexY / 8.0f;
        final float maxV = minV + 0.125f;
        final float scale = 8.0f * this.particleScale;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        final float renderX = (float)(this.prevPosX + (this.posX - this.prevPosX) * partialTicks);
        final float renderY = (float)(this.prevPosY + (this.posY - this.prevPosY) * partialTicks);
        vertexbuffer.func_181662_b((double)(renderX - 1.0f * scale), (double)(renderY - 1.0f * scale), this.zLevel).func_187315_a((double)maxU, (double)maxV).func_181666_a(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX - 1.0f * scale), (double)(renderY + 1.0f * scale), this.zLevel).func_187315_a((double)maxU, (double)minV).func_181666_a(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX + 1.0f * scale), (double)(renderY + 1.0f * scale), this.zLevel).func_187315_a((double)minU, (double)minV).func_181666_a(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX + 1.0f * scale), (double)(renderY - 1.0f * scale), this.zLevel).func_187315_a((double)minU, (double)maxV).func_181666_a(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public int getFXLayer() {
        return 0;
    }
    
    public void setParticleTextureIndex(final int particleTextureIndex) {
        if (this.getFXLayer() != 0) {
            throw new RuntimeException("Invalid call to Particle.setMiscTex");
        }
        this.particleTextureIndexX = particleTextureIndex % 16;
        this.particleTextureIndexY = particleTextureIndex / 16;
    }
    
    public void nextTextureIndexX() {
        ++this.particleTextureIndexX;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ", Pos (" + this.posX + "," + this.posY + "), RGBA (" + this.particleRed + "," + this.particleGreen + "," + this.particleBlue + "," + this.particleAlpha + "), Age " + this.particleAge;
    }
    
    public void setExpired() {
        this.isExpired = true;
    }
    
    public void setPosition(final double x, final double y) {
        this.posX = x;
        this.posY = y;
    }
    
    public void moveEntity(final double x, final double y) {
        this.posX += x;
        this.posY += y;
    }
    
    public boolean isAlive() {
        return !this.isExpired;
    }
}
