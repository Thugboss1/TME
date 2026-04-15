// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.effect;

import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.entity.Entity;
import codechicken.lib.vec.Matrix4;
import net.minecraft.client.renderer.BufferBuilder;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.CCModelLibrary;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Rotation;
import codechicken.lib.vec.Vector3;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.render.CCRenderState;
import net.minecraft.client.renderer.Tessellator;
import com.brandon3055.brandonscore.client.particle.BCParticle;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.lib.Vec3D;
import java.util.Random;

public class EffectTrackerCelestialManipulator
{
    public static double interpPosX;
    public static double interpPosY;
    public static double interpPosZ;
    private Random rand;
    public Vec3D effectFocus;
    public Vec3D linkPos;
    private int renderBolt;
    private float rotation;
    private float rotationSpeed;
    private float aRandomFloat;
    public boolean positionLocked;
    public Vec3D startPos;
    public Vec3D pos;
    public Vec3D prevPos;
    public Vec3D circlePosition;
    private World world;
    private long boltSeed;
    public boolean renderBolts;
    public float alpha;
    public float scale;
    public float red;
    public float green;
    public float blue;
    
    public EffectTrackerCelestialManipulator(final World world, final Vec3D pos, final Vec3D effectFocus) {
        this.rand = new Random();
        this.linkPos = null;
        this.renderBolt = 0;
        this.rotationSpeed = 2.0f;
        this.aRandomFloat = 0.0f;
        this.positionLocked = false;
        this.prevPos = new Vec3D();
        this.circlePosition = new Vec3D();
        this.boltSeed = 0L;
        this.renderBolts = true;
        this.alpha = 0.0f;
        this.scale = 1.0f;
        this.red = 0.0f;
        this.green = 1.0f;
        this.blue = 1.0f;
        this.world = world;
        this.effectFocus = effectFocus;
        this.rotation = (float)this.rand.nextInt(1000);
        this.aRandomFloat = this.rand.nextFloat();
        this.pos = pos.copy();
        this.startPos = pos.copy();
        this.prevPos.set(pos);
        this.red = 0.1f;
        this.green = 0.1f;
        this.alpha = 1.0f;
    }
    
    public void onUpdate() {
        this.prevPos.set(this.pos);
        if (this.renderBolt > 0) {
            --this.renderBolt;
        }
        this.renderBolt = 1;
        this.boltSeed = this.rand.nextLong();
        BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)new SubParticle(this.world, this.effectFocus), 128.0, true);
        this.rotationSpeed = -1.0f;
        this.rotation += this.rotationSpeed;
    }
    
    public void renderEffect(final Tessellator tessellator, final float partialTicks) {
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        final CCRenderState ccrs = CCRenderState.instance();
        final float relativeX = (float)(this.prevPos.x + (this.pos.x - this.prevPos.x) * partialTicks - EffectTrackerCelestialManipulator.interpPosX);
        final float relativeY = (float)(this.prevPos.y + (this.pos.y - this.prevPos.y) * partialTicks - EffectTrackerCelestialManipulator.interpPosY);
        final float relativeZ = (float)(this.prevPos.z + (this.pos.z - this.prevPos.z) * partialTicks - EffectTrackerCelestialManipulator.interpPosZ);
        final float correctX = (float)(this.prevPos.x + (this.pos.x - this.prevPos.x) * partialTicks);
        final float correctY = (float)(this.prevPos.y + (this.pos.y - this.prevPos.y) * partialTicks);
        final float correctZ = (float)(this.prevPos.z + (this.pos.z - this.prevPos.z) * partialTicks);
        GlStateManager.func_179094_E();
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 200.0f, 200.0f);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179131_c(this.red, this.green, this.blue, this.alpha);
        GlStateManager.func_179109_b(relativeX, relativeY, relativeZ);
        GlStateManager.func_179114_b(this.rotation + partialTicks * this.rotationSpeed, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-relativeX, -relativeY, -relativeZ);
        ccrs.reset();
        ccrs.startDrawing(7, DefaultVertexFormats.field_181710_j, vertexbuffer);
        final Matrix4 pearlMat = RenderUtils.getMatrix(new Vector3((double)relativeX, (double)relativeY, (double)relativeZ), new Rotation(0.0, new Vector3(0.0, 0.0, 0.0)), 0.15 * this.scale);
        ccrs.bind(vertexbuffer);
        CCModelLibrary.icosahedron7.render(ccrs, new IVertexOperation[] { (IVertexOperation)pearlMat });
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(relativeX, relativeY, relativeZ);
        final int segments = Math.max(4, (int)(8.0f * this.scale));
        if (this.renderBolt > 0 && this.scale > 0.0f && this.renderBolts) {
            RenderEnergyBolt.renderBoltBetween(new Vec3D(), this.effectFocus.copy().subtract((double)correctX, (double)correctY, (double)correctZ), 0.05 * this.scale, this.scale * 0.5, segments, this.boltSeed, false);
        }
        if (this.linkPos != null && this.scale > 0.0f) {
            RenderEnergyBolt.renderBoltBetween(new Vec3D(), this.linkPos.copy().subtract((double)correctX, (double)correctY, (double)correctZ), 0.05 * this.scale, this.scale * 0.5, segments, this.boltSeed, false);
        }
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179140_f();
        GlStateManager.func_179121_F();
    }
    
    static {
        EffectTrackerCelestialManipulator.interpPosX = 0.0;
        EffectTrackerCelestialManipulator.interpPosY = 0.0;
        EffectTrackerCelestialManipulator.interpPosZ = 0.0;
    }
    
    public static class SubParticle extends BCParticle
    {
        public SubParticle(final World worldIn, final Vec3D pos) {
            super(worldIn, pos);
            final double speed = 0.1;
            this.field_187129_i = (-0.5 + this.field_187136_p.nextDouble()) * speed;
            this.field_187130_j = (-0.5 + this.field_187136_p.nextDouble()) * speed;
            this.field_187131_k = (-0.5 + this.field_187136_p.nextDouble()) * speed;
            this.field_70547_e = 10 + this.field_187136_p.nextInt(10);
            this.field_70544_f = 1.0f;
            this.field_94055_c = 1;
            this.field_70552_h = 0.0f;
        }
        
        public BCParticle setScale(final float scale) {
            super.setScale(scale);
            final double speed = 0.1 * scale;
            this.field_187129_i = (-0.5 + this.field_187136_p.nextDouble()) * speed;
            this.field_187130_j = (-0.5 + this.field_187136_p.nextDouble()) * speed;
            this.field_187131_k = (-0.5 + this.field_187136_p.nextDouble()) * speed;
            return this;
        }
        
        public boolean func_187111_c() {
            return true;
        }
        
        public void func_189213_a() {
            this.field_187123_c = this.field_187126_f;
            this.field_187124_d = this.field_187127_g;
            this.field_187125_e = this.field_187128_h;
            this.field_94054_b = this.field_187136_p.nextInt(5);
            final int ttd = this.field_70547_e - this.field_70546_d;
            if (ttd < 10) {
                this.field_70544_f = ttd / 10.0f;
            }
            this.moveEntityNoClip(this.field_187129_i, this.field_187130_j, this.field_187131_k);
            if (this.field_70546_d++ > this.field_70547_e) {
                this.func_187112_i();
            }
        }
        
        public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
            if (this.field_70546_d == 0) {
                return;
            }
            final float minU = this.field_94054_b / 8.0f;
            final float maxU = minU + 0.125f;
            final float minV = this.field_94055_c / 8.0f;
            final float maxV = minV + 0.125f;
            final float scale = 0.1f * this.field_70544_f;
            final float renderX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - SubParticle.field_70556_an);
            final float renderY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - SubParticle.field_70554_ao);
            final float renderZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - SubParticle.field_70555_ap);
            final int brightnessForRender = this.func_189214_a(partialTicks);
            final int j = brightnessForRender >> 16 & 0xFFFF;
            final int k = brightnessForRender & 0xFFFF;
            vertexbuffer.func_181662_b((double)(renderX - rotationX * scale - rotationXY * scale), (double)(renderY - rotationZ * scale), (double)(renderZ - rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)maxU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
            vertexbuffer.func_181662_b((double)(renderX - rotationX * scale + rotationXY * scale), (double)(renderY + rotationZ * scale), (double)(renderZ - rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)maxU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
            vertexbuffer.func_181662_b((double)(renderX + rotationX * scale + rotationXY * scale), (double)(renderY + rotationZ * scale), (double)(renderZ + rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)minU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
            vertexbuffer.func_181662_b((double)(renderX + rotationX * scale - rotationXY * scale), (double)(renderY - rotationZ * scale), (double)(renderZ + rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)minU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        }
    }
    
    public static class SubParticle2 extends BCParticle
    {
        private final EffectTrackerCelestialManipulator target;
        public boolean targetMode;
        
        public SubParticle2(final World worldIn, final Vec3D pos, final EffectTrackerCelestialManipulator target) {
            super(worldIn, pos);
            this.targetMode = false;
            this.target = target;
            final double speed = 1.0;
            this.field_187129_i = (-0.5 + this.field_187136_p.nextDouble()) * speed;
            this.field_187130_j = (-0.5 + this.field_187136_p.nextDouble()) * speed;
            this.field_187131_k = (-0.5 + this.field_187136_p.nextDouble()) * speed;
            this.field_70547_e = 150 + this.field_187136_p.nextInt(10);
            this.field_70544_f = 1.0f;
            this.field_94055_c = 1;
            this.field_70552_h = 0.0f;
        }
        
        public BCParticle setScale(final float scale) {
            super.setScale(scale);
            final double speed = 1.0;
            this.field_187129_i = (-0.5 + this.field_187136_p.nextDouble()) * speed;
            this.field_187130_j = (-0.5 + this.field_187136_p.nextDouble()) * speed;
            this.field_187131_k = (-0.5 + this.field_187136_p.nextDouble()) * speed;
            return this;
        }
        
        public boolean func_187111_c() {
            return true;
        }
        
        public void func_189213_a() {
            this.field_187123_c = this.field_187126_f;
            this.field_187124_d = this.field_187127_g;
            this.field_187125_e = this.field_187128_h;
            final Vec3D thisPos = new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h);
            final Vec3D dir = Vec3D.getDirectionVec(thisPos, this.target.pos);
            final double distance = Utils.getDistanceAtoB(thisPos, this.target.pos) * 0.8;
            final double speed = 0.01 * distance;
            if (distance > 2.0 && this.field_187136_p.nextInt(90) == 0) {
                this.targetMode = true;
            }
            final double dragModifier = 0.95 / distance;
            this.field_187129_i *= dragModifier;
            this.field_187130_j *= dragModifier;
            this.field_187131_k *= dragModifier;
            this.field_187129_i += dir.x * speed;
            this.field_187130_j += dir.y * speed;
            this.field_187131_k += dir.z * speed;
            if (this.targetMode) {
                this.field_187129_i = dir.x * 0.1;
                this.field_187130_j = dir.y * 0.1;
                this.field_187131_k = dir.z * 0.1;
            }
            this.field_94054_b = this.field_187136_p.nextInt(5);
            final int ttd = this.field_70547_e - this.field_70546_d;
            if (ttd < 10) {
                this.field_70544_f = ttd / 10.0f;
            }
            this.moveEntityNoClip(this.field_187129_i, this.field_187130_j, this.field_187131_k);
            if (distance < 0.5) {
                this.field_70546_d += 4;
            }
            if (this.field_70546_d++ > this.field_70547_e) {
                this.func_187112_i();
            }
        }
        
        public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
            if (this.field_70546_d == 0) {
                return;
            }
            final float minU = this.field_94054_b / 8.0f;
            final float maxU = minU + 0.125f;
            final float minV = this.field_94055_c / 8.0f;
            final float maxV = minV + 0.125f;
            final float scale = 0.1f * this.field_70544_f;
            final float renderX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - SubParticle2.field_70556_an);
            final float renderY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - SubParticle2.field_70554_ao);
            final float renderZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - SubParticle2.field_70555_ap);
            final int brightnessForRender = this.func_189214_a(partialTicks);
            final int j = brightnessForRender >> 16 & 0xFFFF;
            final int k = brightnessForRender & 0xFFFF;
            vertexbuffer.func_181662_b((double)(renderX - rotationX * scale - rotationXY * scale), (double)(renderY - rotationZ * scale), (double)(renderZ - rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)maxU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
            vertexbuffer.func_181662_b((double)(renderX - rotationX * scale + rotationXY * scale), (double)(renderY + rotationZ * scale), (double)(renderZ - rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)maxU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
            vertexbuffer.func_181662_b((double)(renderX + rotationX * scale + rotationXY * scale), (double)(renderY + rotationZ * scale), (double)(renderZ + rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)minU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
            vertexbuffer.func_181662_b((double)(renderX + rotationX * scale - rotationXY * scale), (double)(renderY - rotationZ * scale), (double)(renderZ + rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)minU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        }
    }
}
