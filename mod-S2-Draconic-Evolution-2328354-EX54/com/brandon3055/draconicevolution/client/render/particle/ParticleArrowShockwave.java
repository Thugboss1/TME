// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.particle;

import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.particle.Particle;
import com.brandon3055.brandonscore.client.particle.IBCParticleFactory;
import codechicken.lib.vec.Matrix4;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Rotation;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import codechicken.lib.vec.Vector3;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.render.CCRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.EnumParticleTypes;
import java.util.Map;
import codechicken.lib.vec.Transformation;
import codechicken.lib.vec.Scale;
import java.util.Collection;
import codechicken.lib.render.OBJParser;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.world.World;
import codechicken.lib.render.CCModel;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticleArrowShockwave extends BCParticle
{
    private static CCModel model;
    public double size;
    public double maxSize;
    
    public ParticleArrowShockwave(final World worldIn, final Vec3D pos) {
        super(worldIn, pos);
        this.size = 0.0;
        if (ParticleArrowShockwave.model == null) {
            final Map<String, CCModel> map = OBJParser.parseModels(ResourceHelperDE.getResource("models/reactor_core_model.obj"));
            (ParticleArrowShockwave.model = CCModel.combine((Collection)map.values())).apply((Transformation)new Scale(1.0, 0.5, 1.0));
        }
    }
    
    public ParticleArrowShockwave(final World worldIn, final Vec3D pos, final Vec3D speed) {
        this(worldIn, pos);
    }
    
    public void func_189213_a() {
        if (this.size == 0.0) {
            for (int i = 0; i < 100; ++i) {
                final double rotation = this.field_187136_p.nextFloat() * 3.141592653589793 * 2.0;
                final float renderRadius = this.field_187136_p.nextFloat() * 7.0f;
                final double ox = Math.sin(rotation) * renderRadius;
                final double oy = (this.field_187136_p.nextGaussian() - 0.3) * 2.0;
                final double oz = Math.cos(rotation) * renderRadius;
                this.field_187122_b.func_175688_a(EnumParticleTypes.EXPLOSION_NORMAL, this.field_187126_f + ox, this.field_187127_g + oy, this.field_187128_h + oz, ox * 0.05, oy * 0.05, oz * 0.05, new int[0]);
            }
        }
        ++this.field_70546_d;
        this.size += 0.8;
        if (this.size > this.maxSize * 1.2) {
            this.func_187112_i();
        }
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
    }
    
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final CCRenderState ccrs = CCRenderState.instance();
        ccrs.draw();
        GlStateManager.func_179094_E();
        GlStateManager.func_179129_p();
        GlStateManager.func_179092_a(516, 0.0f);
        final float a = (float)Math.max(0.0, 0.5 - (this.size + partialTicks) / this.maxSize * 0.5);
        GlStateManager.func_179131_c(1.0f, 0.1f, 0.0f, a);
        GlStateManager.func_179090_x();
        GlStateManager.func_179132_a(false);
        final float xx = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleArrowShockwave.field_70556_an);
        final float yy = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleArrowShockwave.field_70554_ao);
        final float zz = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleArrowShockwave.field_70555_ap);
        final double baseScale = this.size + partialTicks;
        GlStateManager.func_179137_b(xx + 0.5, yy + 0.5, zz + 0.5);
        for (int i = 10; i > 0; --i) {
            final double scale = baseScale / i * 2.0;
            GlStateManager.func_179131_c(1.0f - i / 5.0f, 0.1f, i / 8.0f, a);
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            final Matrix4 mat = RenderUtils.getMatrix(new Vector3(0.0, 0.0, 0.0), new Rotation((double)((ClientEventHandler.elapsedTicks + partialTicks) / 40.0f), 0.0, 1.0, 0.0), -1.0 * scale);
            ParticleArrowShockwave.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
        }
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179098_w();
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
    }
    
    static {
        ParticleArrowShockwave.model = null;
    }
    
    public static class Factory implements IBCParticleFactory
    {
        public Particle getEntityFX(final int particleID, final World world, final Vec3D pos, final Vec3D speed, final int... args) {
            final ParticleArrowShockwave arrowShockwave = new ParticleArrowShockwave(world, pos, speed);
            world.func_184134_a(pos.x, pos.y, pos.z, SoundEvents.field_187539_bB, SoundCategory.PLAYERS, 10.0f, 0.9f + world.field_73012_v.nextFloat() * 0.2f, false);
            if (args.length >= 1) {
                arrowShockwave.maxSize = args[0] / 100.0;
            }
            else {
                arrowShockwave.maxSize = 10.0;
            }
            return (Particle)arrowShockwave;
        }
    }
}
