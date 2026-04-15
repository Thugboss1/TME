// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.particle;

import net.minecraft.client.particle.Particle;
import com.brandon3055.brandonscore.client.particle.IBCParticleFactory;
import codechicken.lib.vec.Matrix4;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Rotation;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import codechicken.lib.vec.Vector3;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.CCRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import java.util.Map;
import codechicken.lib.vec.Transformation;
import codechicken.lib.vec.Scale;
import java.util.Collection;
import codechicken.lib.render.OBJParser;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.lib.Vec3D;
import codechicken.lib.render.CCModel;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticleChaosImplosion extends BCParticle
{
    private static CCModel model;
    private final Vec3D target;
    public double size;
    public boolean isOrigin;
    public boolean isTracer;
    public boolean contract;
    public boolean explosion;
    
    public ParticleChaosImplosion(final World worldIn, final Vec3D pos, final Vec3D target) {
        super(worldIn, pos, new Vec3D(0.0, 0.0, 0.0));
        this.size = 0.0;
        this.isOrigin = false;
        this.isTracer = true;
        this.contract = false;
        this.explosion = false;
        this.texturesPerRow = 8.0f;
        this.target = target;
        final double field_187129_i = 0.0;
        this.field_187131_k = field_187129_i;
        this.field_187130_j = field_187129_i;
        this.field_187129_i = field_187129_i;
        if (ParticleChaosImplosion.model == null) {
            final Map<String, CCModel> map = OBJParser.parseModels(ResourceHelperDE.getResource("models/reactor_core_model.obj"));
            (ParticleChaosImplosion.model = CCModel.combine((Collection)map.values())).apply((Transformation)new Scale(1.0, 0.5, 1.0));
        }
    }
    
    public boolean isRawGLParticle() {
        return true;
    }
    
    public boolean func_187111_c() {
        return true;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        ++this.field_70546_d;
        if (this.isOrigin) {
            if (this.field_70546_d % 5 == 0) {
                BCEffectHandler.spawnFX(DEParticles.CHAOS_IMPLOSION, this.field_187122_b, new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h), this.target, 512.0, new int[] { this.contract ? 4 : 3 });
            }
            if (this.field_70546_d > 20) {
                this.func_187112_i();
            }
        }
        else if (this.isTracer) {
            final double dist = Utils.getDistanceAtoB(this.target, new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h));
            if (this.field_70546_d > 200 || dist < 0.1) {
                this.func_187112_i();
            }
            final Vec3D dir = Vec3D.getDirectionVec(new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h), this.target);
            final double speed = 0.5;
            this.field_187129_i = dir.x * speed;
            this.field_187130_j = dir.y * speed;
            this.field_187131_k = dir.z * speed;
            this.moveEntityNoClip(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        }
        else if (this.explosion) {
            final int max = 1000;
            if (this.field_70546_d > max) {
                this.func_187112_i();
            }
            this.field_82339_as = 0.4f;
            final float fadeOut = 400.0f;
            if (this.field_70546_d > max - fadeOut) {
                this.field_82339_as *= 1.0f - (this.field_70546_d - fadeOut) / fadeOut;
            }
            ++this.size;
        }
        else {
            if (this.size > 50.0) {
                this.func_187112_i();
            }
            this.field_82339_as = (this.contract ? ((float)this.size / 50.0f * 0.5f) : (0.5f - (float)this.size / 50.0f * 0.5f));
            ++this.size;
        }
    }
    
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final CCRenderState ccrs = CCRenderState.instance();
        if (this.isTracer) {
            ResourceHelperDE.bindTexture(DEParticles.DE_SHEET);
            vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
            super.func_180434_a(vertexbuffer, entity, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
            ccrs.draw();
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179129_p();
        GlStateManager.func_179092_a(516, 0.0f);
        GlStateManager.func_179131_c(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as);
        GlStateManager.func_179090_x();
        GlStateManager.func_179132_a(false);
        final float xx = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleChaosImplosion.field_70556_an);
        final float yy = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleChaosImplosion.field_70554_ao);
        final float zz = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleChaosImplosion.field_70555_ap);
        if (!this.explosion && !this.isOrigin) {
            final double scale = (this.contract ? (50.0 - (this.size + partialTicks)) : (this.size + partialTicks)) * 8.0;
            GlStateManager.func_179137_b(xx + 0.5, yy + 0.5, zz + 0.5);
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            final Matrix4 mat = RenderUtils.getMatrix(new Vector3(0.0, 0.0, 0.0), new Rotation((double)((ClientEventHandler.elapsedTicks + partialTicks) / 40.0f), 0.0, 1.0, 0.0), -1.0 * scale);
            ParticleChaosImplosion.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
        }
        else if (this.explosion) {
            final double baseScale = this.size + partialTicks;
            GlStateManager.func_179137_b(xx + 0.5, yy + 0.5, zz + 0.5);
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            for (int i = 40; i > 0; --i) {
                final double scale2 = baseScale / i * 4.0;
                final Matrix4 mat2 = RenderUtils.getMatrix(new Vector3(0.0, 0.0, 0.0), new Rotation((double)((ClientEventHandler.elapsedTicks + partialTicks) / 40.0f), 0.0, 1.0, 0.0), -1.0 * scale2);
                ParticleChaosImplosion.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat2 });
            }
            ccrs.draw();
        }
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179098_w();
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
    }
    
    static {
        ParticleChaosImplosion.model = null;
    }
    
    public static class Factory implements IBCParticleFactory
    {
        public Particle getEntityFX(final int particleID, final World world, final Vec3D pos, final Vec3D speed, final int... args) {
            final ParticleChaosImplosion particle = new ParticleChaosImplosion(world, pos, speed);
            if (args.length > 0) {
                if (args[0] == 0) {
                    particle.isTracer = true;
                }
                else if (args[0] == 1) {
                    particle.isOrigin = true;
                    particle.isTracer = false;
                }
                else if (args[0] == 2) {
                    particle.isOrigin = true;
                    particle.contract = true;
                    particle.isTracer = false;
                }
                else if (args[0] == 3) {
                    particle.isTracer = false;
                }
                else if (args[0] == 4) {
                    particle.contract = true;
                    particle.isTracer = false;
                }
                else if (args[0] == 5) {
                    particle.isTracer = false;
                    particle.explosion = true;
                }
            }
            return (Particle)particle;
        }
    }
}
