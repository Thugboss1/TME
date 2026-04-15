// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle.def.thunder;

import java.util.Iterator;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.particle.Particle;
import com.zeitheron.hammercore.proxy.ParticleProxy_Client;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import com.zeitheron.hammercore.net.internal.thunder.Thunder;
import com.zeitheron.hammercore.client.particle.api.SimpleParticle;

public class ThunderBoltParticle extends SimpleParticle
{
    private ThunderCore main;
    public Thunder.Layer core;
    public Thunder.Layer aura;
    
    public ThunderBoltParticle(final World world, final double x1, final double y1, final double z1, final double x, final double y, final double z, final long seed, final int duration, final float multi) {
        super(world, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        this.core = new Thunder.Layer();
        this.aura = new Thunder.Layer();
        this.main = new ThunderCore(world, x1, y1, z1, x, y, z, seed, duration, multi, 1);
        this.setupFromMain();
    }
    
    public ThunderBoltParticle(final World world, final double x1, final double y1, final double z1, final double x, final double y, final double z, final long seed, final int duration, final float multi, final int speed) {
        super(world, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        this.core = new Thunder.Layer();
        this.aura = new Thunder.Layer();
        this.main = new ThunderCore(world, x1, y1, z1, x, y, z, seed, duration, multi, speed);
        this.setupFromMain();
    }
    
    public ThunderBoltParticle(final World world, final Entity detonator, final Entity target, final long seed) {
        super(world, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        this.core = new Thunder.Layer();
        this.aura = new Thunder.Layer();
        this.main = new ThunderCore(world, detonator, target, seed);
        this.setupFromMain();
    }
    
    public ThunderBoltParticle(final World world, final Entity detonator, final Entity target, final long seed, final int speed) {
        super(world, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        this.core = new Thunder.Layer();
        this.aura = new Thunder.Layer();
        this.main = new ThunderCore(world, detonator, target, seed, speed);
        this.setupFromMain();
    }
    
    public ThunderBoltParticle(final World world, final ThVector3 jammervec, final ThVector3 targetvec, final long seed) {
        super(world, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        this.core = new Thunder.Layer();
        this.aura = new Thunder.Layer();
        this.main = new ThunderCore(world, jammervec, targetvec, seed);
        this.setupFromMain();
    }
    
    public void defaultFractal() {
        this.main.defaultFractal();
    }
    
    public void defaultFractal(final int splits, final float baseAngle) {
        this.main.defaultFractal(splits, baseAngle);
    }
    
    @Override
    public void doRenderParticle(final double x, final double y, final double z, final float partialframe, final float cosyaw, final float cospitch, final float sinyaw, final float sinsinpitch, final float cossinpitch) {
        final Entity renderentity = Minecraft.func_71410_x().func_175606_aa();
        int visibleDistance = 100;
        if (!Minecraft.func_71410_x().field_71474_y.field_74347_j) {
            visibleDistance = 50;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        GL11.glPushMatrix();
        GL11.glDepthMask(false);
        GL11.glEnable(3042);
        if (this.aura.active) {
            GL11.glBlendFunc(770, this.aura.blendFunc);
            final int rgb = this.aura.color;
            this.field_70552_h = ColorHelper.getRed(rgb);
            this.field_70553_i = ColorHelper.getGreen(rgb);
            this.field_70551_j = ColorHelper.getBlue(rgb);
            UtilsFX.bindTexture("hammercore", "textures/misc/p_large.png");
            tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181709_i);
            this.renderBolt(tessellator, partialframe, cosyaw, cospitch, sinyaw, cossinpitch, 0);
            tessellator.func_78381_a();
        }
        if (this.core.active) {
            GL11.glBlendFunc(770, this.core.blendFunc);
            final int rgb = this.core.color;
            this.field_70552_h = ColorHelper.getRed(rgb);
            this.field_70553_i = ColorHelper.getGreen(rgb);
            this.field_70551_j = ColorHelper.getBlue(rgb);
            UtilsFX.bindTexture("hammercore", "textures/misc/p_small.png");
            tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181709_i);
            this.renderBolt(tessellator, partialframe, cosyaw, cospitch, sinyaw, cossinpitch, 1);
            tessellator.func_78381_a();
        }
        GL11.glDepthMask(true);
        GL11.glPopMatrix();
    }
    
    public void finalizeBolt() {
        this.main.finalizeBolt();
        this.setupFromMain();
        ParticleProxy_Client.queueParticleSpawn(this);
    }
    
    public void fractal(final int splits, final float amount, final float splitchance, final float splitlength, final float splitangle) {
        this.main.fractal(splits, amount, splitchance, splitlength, splitangle);
    }
    
    public int getRenderPass() {
        return 2;
    }
    
    public void func_189213_a() {
        this.main.onUpdate();
        if (this.main.particleAge >= this.main.particleMaxAge) {
            this.func_187112_i();
        }
    }
    
    private void renderBolt(final Tessellator tessellator, final float partialframe, final float cosyaw, final float cospitch, final float sinyaw, final float cossinpitch, final int pass) {
        final BufferBuilder b = tessellator.func_178180_c();
        final ThVector3 playervec = new ThVector3(sinyaw * -cospitch, -cossinpitch / cosyaw, cosyaw * cospitch);
        final float boltage = (this.main.particleAge >= 0) ? ((float)(this.main.particleAge / this.main.particleMaxAge)) : 0.0f;
        float mainalpha = 1.0f;
        if (pass == 0) {
            mainalpha = (1.0f - boltage) * 0.4f;
        }
        else {
            mainalpha = 1.0f - boltage * 0.5f;
        }
        final int renderlength = (int)((this.main.particleAge + partialframe + (int)(this.main.length * 3.0f)) / (int)(this.main.length * 3.0f) * this.main.numsegments0);
        if (renderlength >= this.main.numsegments0) {
            float progress = 1.0f - (this.main.particleAge + partialframe) / this.main.particleMaxAge;
            progress *= 0.75f;
            mainalpha *= progress;
        }
        for (final ThunderCore.Segment rendersegment : this.main.segments) {
            if (rendersegment.segmentno > renderlength) {
                break;
            }
            final float width = 0.03f * (getRelativeViewVector(rendersegment.startpoint.point).length() / 5.0f + 1.0f) * (1.0f + rendersegment.light) * 0.5f;
            final ThVector3 diff1 = ThVector3.crossProduct(playervec, rendersegment.prevdiff).scale(width / rendersegment.sinprev);
            final ThVector3 diff2 = ThVector3.crossProduct(playervec, rendersegment.nextdiff).scale(width / rendersegment.sinnext);
            final ThVector3 startvec = rendersegment.startpoint.point;
            final ThVector3 endvec = rendersegment.endpoint.point;
            final float rx1 = (float)(startvec.x - Particle.field_70556_an);
            final float ry1 = (float)(startvec.y - Particle.field_70554_ao);
            final float rz1 = (float)(startvec.z - Particle.field_70555_ap);
            final float rx2 = (float)(endvec.x - Particle.field_70556_an);
            final float ry2 = (float)(endvec.y - Particle.field_70554_ao);
            final float rz2 = (float)(endvec.z - Particle.field_70555_ap);
            b.func_181662_b((double)(rx2 - diff2.x), (double)(ry2 - diff2.y), (double)(rz2 - diff2.z)).func_187315_a(0.5, 0.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, mainalpha * rendersegment.light).func_181675_d();
            b.func_181662_b((double)(rx1 - diff1.x), (double)(ry1 - diff1.y), (double)(rz1 - diff1.z)).func_187315_a(0.5, 0.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, mainalpha * rendersegment.light).func_181675_d();
            b.func_181662_b((double)(rx1 + diff1.x), (double)(ry1 + diff1.y), (double)(rz1 + diff1.z)).func_187315_a(0.5, 1.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, mainalpha * rendersegment.light).func_181675_d();
            b.func_181662_b((double)(rx2 + diff2.x), (double)(ry2 + diff2.y), (double)(rz2 + diff2.z)).func_187315_a(0.5, 1.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, mainalpha * rendersegment.light).func_181675_d();
        }
    }
    
    public void setMultiplier(final float m) {
        this.main.multiplier = m;
    }
    
    private void setupFromMain() {
        this.field_70547_e = this.main.particleMaxAge;
        this.func_187109_b((double)this.main.start.x, (double)this.main.start.y, (double)this.main.start.z);
    }
    
    private static ThVector3 getRelativeViewVector(final ThVector3 pos) {
        final Entity r = Minecraft.func_71410_x().func_175606_aa();
        return new ThVector3(r.field_70165_t - pos.x, r.field_70163_u - pos.y, r.field_70161_v - pos.z);
    }
}
