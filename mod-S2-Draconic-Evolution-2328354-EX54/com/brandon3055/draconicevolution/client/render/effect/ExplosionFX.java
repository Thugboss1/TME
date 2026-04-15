// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.effect;

import java.util.Map;
import net.minecraft.client.renderer.Tessellator;
import com.brandon3055.draconicevolution.client.render.shaders.DEShaders;
import java.util.Collection;
import codechicken.lib.render.OBJParser;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import codechicken.lib.vec.Matrix4;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.vec.Transformation;
import codechicken.lib.vec.Scale;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Rotation;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.render.CCRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.Iterator;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.client.particle.IGLFXHandler;
import codechicken.lib.render.shader.ShaderProgram;
import java.util.Random;
import java.util.LinkedList;
import codechicken.lib.render.CCModel;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ExplosionFX extends BCParticle
{
    public static CCModel model;
    public static CCModel model_inv;
    public CoreEffect coreEffect;
    private LinkedList<EffectPart> effectParts;
    private static final Random rand;
    private static ShaderProgram leadingWaveProgram;
    private static ShaderProgram blastWaveProgram;
    private static ShaderProgram coreEffectProgram;
    public final int radius;
    public static final IGLFXHandler FX_HANDLER;
    
    public ExplosionFX(final World worldIn, final Vec3D pos, final int radius) {
        super(worldIn, pos);
        this.effectParts = new LinkedList<EffectPart>();
        this.radius = radius;
        this.field_70547_e = 240;
        this.coreEffect = new CoreEffect(0.0);
    }
    
    public boolean isRawGLParticle() {
        return true;
    }
    
    public void func_189213_a() {
        if (this.effectParts.size() > 0) {
            final Iterator<EffectPart> i = this.effectParts.iterator();
            while (i.hasNext()) {
                final EffectPart part = i.next();
                if (part.isDead()) {
                    i.remove();
                }
                else {
                    part.update();
                }
            }
        }
        this.coreEffect.update();
        if (this.field_70546_d > this.field_70547_e) {
            this.func_187112_i();
        }
        final int age = this.field_70546_d;
        if (age == 0) {
            this.coreEffect = new CoreEffect(0.0);
            ClientEventHandler.triggerExplosionEffect(this.getPos().getPos());
        }
        else if (age == 3 || age == 8 || age == 13) {
            this.effectParts.addFirst(new LeadingWave(age));
        }
        else if (age > 30 && age <= 35) {
            this.effectParts.addFirst(new BlastWave(age - 30));
        }
        if (age == 10) {
            this.field_187122_b.func_184134_a(this.field_187126_f, this.field_187127_g, this.field_187128_h, DESoundHandler.fusionExplosion, SoundCategory.PLAYERS, 100.0f, 0.9f, false);
        }
        ++this.field_70546_d;
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final Vec3D pos = new Vec3D(this.field_187126_f - ExplosionFX.field_70556_an, this.field_187127_g - ExplosionFX.field_70554_ao, this.field_187128_h - ExplosionFX.field_70555_ap);
        final CCRenderState ccrs = CCRenderState.instance();
        float ttl = 1.0f - (this.field_70546_d + partialTicks) / this.field_70547_e;
        ttl = Math.min(1.0f, ttl * 5.0f);
        double od = 1200.0;
        final double id = this.radius / 100.0;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.15f * ttl * Math.min(1.0f, this.field_70547_e / 25.0f));
        ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
        for (int i = 0; i < 8; ++i) {
            final Matrix4 mat = RenderUtils.getMatrix(pos.toVector3(), new Rotation(0.0, 0.0, 1.0, 0.0), 1.0).apply((Transformation)new Scale(od, id * i, od));
            ExplosionFX.model_inv.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ExplosionFX.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            od += id * i;
        }
        ccrs.draw();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (!this.coreEffect.isDead()) {
            this.coreEffect.render(pos, ccrs, partialTicks);
        }
        for (final EffectPart part : this.effectParts) {
            part.render(pos, ccrs, partialTicks);
        }
    }
    
    public IGLFXHandler getFXHandler() {
        return ExplosionFX.FX_HANDLER;
    }
    
    static {
        rand = new Random();
        final Map<String, CCModel> map = OBJParser.parseModels(ResourceHelperDE.getResource("models/block/obj_models/reactor_core.obj"));
        ExplosionFX.model = CCModel.combine((Collection)map.values());
        ExplosionFX.model_inv = ExplosionFX.model.backfacedCopy();
        FX_HANDLER = (IGLFXHandler)new IGLFXHandler() {
            public void preDraw(final int layer, final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179132_a(false);
                GlStateManager.func_179092_a(516, 0.0f);
                GlStateManager.func_179090_x();
                if (!DEShaders.useShaders()) {
                    GlStateManager.func_187403_b(3553, 10242, 10497.0f);
                    GlStateManager.func_187403_b(3553, 10243, 10497.0f);
                    GlStateManager.func_179147_l();
                    GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
                }
            }
            
            public void postDraw(final int layer, final BufferBuilder vertexbuffer, final Tessellator tessellator) {
                GlStateManager.func_179092_a(516, 0.1f);
                GlStateManager.func_179098_w();
                GlStateManager.func_179089_o();
                if (!DEShaders.useShaders()) {
                    GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                }
            }
        };
    }
    
    private abstract static class EffectPart
    {
        private boolean isDead;
        protected int age;
        protected int maxAge;
        public double scale;
        public int randOffset;
        
        public EffectPart(final double scale) {
            this.isDead = false;
            this.age = 0;
            this.maxAge = 0;
            this.scale = scale;
            this.randOffset = ExplosionFX.rand.nextInt(3265324);
        }
        
        public abstract void update();
        
        public abstract void render(final Vec3D p0, final CCRenderState p1, final float p2);
        
        public void setDead() {
            this.isDead = true;
        }
        
        public boolean isDead() {
            return this.isDead;
        }
    }
    
    private class LeadingWave extends EffectPart
    {
        public LeadingWave(final double scale) {
            super(scale);
            this.maxAge = 40 + (int)scale;
        }
        
        @Override
        public void update() {
            if (this.age > this.maxAge) {
                this.setDead();
            }
            ++this.age;
        }
        
        @Override
        public void render(final Vec3D pos, final CCRenderState ccrs, final float partialTicks) {
            final float ttl = (this.age + partialTicks) / this.maxAge;
            final double scale = ExplosionFX.this.radius * ttl * 2.0f;
            if (ExplosionFX.leadingWaveProgram == null) {
                ExplosionFX.leadingWaveProgram = new ShaderProgram();
                ExplosionFX.leadingWaveProgram.attachShader(DEShaders.explosionLeadingWave);
            }
            ExplosionFX.leadingWaveProgram.useShader(cache -> {
                cache.glUniform1F("time", (ClientEventHandler.elapsedTicks + partialTicks + this.randOffset) / 10.0f);
                cache.glUniform1F("scale", ttl * 3.0f);
                cache.glUniform1F("alpha", 1.0f - ttl);
            });
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            final Matrix4 mat = RenderUtils.getMatrix(pos.toVector3(), new Rotation(0.0, 0.0, 1.0, 0.0), 1.0).apply((Transformation)new Scale(scale, 1.0, scale));
            ExplosionFX.model_inv.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ExplosionFX.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
            ExplosionFX.leadingWaveProgram.releaseShader();
        }
    }
    
    private class BlastWave extends EffectPart
    {
        public BlastWave(final double scale) {
            super(scale);
            this.maxAge = 150 + (int)(scale * 5.0);
        }
        
        @Override
        public void update() {
            if (this.age > this.maxAge) {
                this.setDead();
            }
            ++this.age;
        }
        
        @Override
        public void render(final Vec3D pos, final CCRenderState ccrs, final float partialTicks) {
            final float ttl = (this.age + partialTicks) / this.maxAge;
            final double scale = ExplosionFX.this.radius * ttl * 2.0f;
            final double vScale = ExplosionFX.this.radius / 5 * ttl * this.scale;
            final float a = this.age + partialTicks;
            if (ExplosionFX.blastWaveProgram == null) {
                ExplosionFX.blastWaveProgram = new ShaderProgram();
                ExplosionFX.blastWaveProgram.attachShader(DEShaders.explosionBlastWave);
            }
            ExplosionFX.blastWaveProgram.useShader(cache -> {
                cache.glUniform1F("time", (ClientEventHandler.elapsedTicks + partialTicks + this.randOffset) / 10.0f);
                cache.glUniform1F("scale", ttl);
                cache.glUniform1F("alpha", (a < 40.0f) ? ((a - 20.0f) / 20.0f) : (1.0f - ttl));
            });
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            final Matrix4 mat = RenderUtils.getMatrix(pos.toVector3(), new Rotation(0.0, 0.0, 1.0, 0.0), 1.0).apply((Transformation)new Scale(scale, vScale, scale));
            ExplosionFX.model_inv.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ExplosionFX.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
            ExplosionFX.blastWaveProgram.releaseShader();
        }
    }
    
    private class CoreEffect extends EffectPart
    {
        public CoreEffect(final double scale) {
            super(scale);
            this.maxAge = 60;
        }
        
        @Override
        public void update() {
            if (this.age > this.maxAge) {
                this.setDead();
            }
            ++this.age;
        }
        
        @Override
        public void render(final Vec3D pos, final CCRenderState ccrs, final float partialTicks) {
            final float ttl = (this.age + partialTicks) / this.maxAge;
            final double scale = ExplosionFX.this.radius / 6 * ttl * 2.0f;
            final float a = this.age + partialTicks;
            if (ExplosionFX.coreEffectProgram == null) {
                ExplosionFX.coreEffectProgram = new ShaderProgram();
                ExplosionFX.coreEffectProgram.attachShader(DEShaders.explosionCoreEffect);
            }
            ExplosionFX.coreEffectProgram.useShader(cache -> {
                cache.glUniform1F("time", (ClientEventHandler.elapsedTicks + partialTicks + this.randOffset) / 10.0f);
                cache.glUniform1F("scale", (a > 35.0f) ? ((a - 35.0f) / 20.0f * 2.0f) : 0.0f);
                cache.glUniform1F("alpha", (a > 50.0f) ? (1.0f - (a - 50.0f) / 10.0f) : 1.0f);
            });
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            final Matrix4 mat = RenderUtils.getMatrix(pos.toVector3(), new Rotation(0.0, 0.0, 1.0, 0.0), 1.0).apply((Transformation)new Scale(scale, scale / 2.0, scale));
            ExplosionFX.model_inv.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ExplosionFX.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
            ExplosionFX.coreEffectProgram.releaseShader();
        }
    }
}
