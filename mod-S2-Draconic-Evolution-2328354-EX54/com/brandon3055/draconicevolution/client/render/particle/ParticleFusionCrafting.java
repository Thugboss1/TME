// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.particle;

import codechicken.lib.vec.Matrix4;
import com.brandon3055.draconicevolution.client.render.effect.RenderEnergyBolt;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.CCModelLibrary;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Rotation;
import codechicken.lib.vec.Vector3;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.render.CCRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionCraftingInventory;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticleFusionCrafting extends BCParticle
{
    private final Vec3D corePos;
    private final IFusionCraftingInventory craftingInventory;
    private boolean renderBolt;
    private float rotation;
    private float rotationSpeed;
    private boolean circleDir;
    private float circlePos;
    private float circleSpeed;
    private float rotYAngle;
    private float aRandomFloat;
    private boolean rotationLock;
    
    public ParticleFusionCrafting(final World worldIn, final Vec3D pos, final Vec3D corePos, final IFusionCraftingInventory craftingInventory) {
        super(worldIn, pos, new Vec3D());
        this.renderBolt = false;
        this.rotationSpeed = 1.0f;
        this.circleDir = false;
        this.circlePos = 0.0f;
        this.circleSpeed = 0.0f;
        this.rotYAngle = 0.0f;
        this.aRandomFloat = 0.0f;
        this.rotationLock = false;
        this.corePos = corePos;
        this.craftingInventory = craftingInventory;
        this.field_82339_as = 0.0f;
        this.rotation = (float)this.field_187136_p.nextInt(1000);
        final double field_187129_i = 0.0;
        this.field_187131_k = field_187129_i;
        this.field_187130_j = field_187129_i;
        this.field_187129_i = field_187129_i;
        this.circlePos = this.field_187136_p.nextFloat() * 1000.0f;
        this.circleDir = this.field_187136_p.nextBoolean();
        this.aRandomFloat = this.field_187136_p.nextFloat();
        this.rotYAngle = this.field_187136_p.nextFloat() * 1000.0f;
        this.field_70544_f = 1.0f;
    }
    
    public void func_189213_a() {
        if (this.field_70546_d++ > 20 && (this.craftingInventory == null || !this.craftingInventory.craftingInProgress() || ((TileEntity)this.craftingInventory).func_145837_r())) {
            for (int i = 0; i < 10; ++i) {
                BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)new SubParticle(this.field_187122_b, new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h)));
            }
            this.func_187112_i();
            return;
        }
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.craftingInventory.getCraftingStage() > 1000) {
            double distFromCore = 1.2;
            if (this.craftingInventory.getCraftingStage() > 1600) {
                distFromCore *= 1.0 - (this.craftingInventory.getCraftingStage() - 1600) / 400.0;
            }
            this.field_70544_f = 0.7f + (float)(distFromCore / 1.2) * 0.3f;
            final float n = (float)(distFromCore - 0.2);
            this.field_70551_j = n;
            this.field_70553_i = n;
            this.field_70552_h = 1.0f - (float)(distFromCore - 0.2);
            final double targetX = this.corePos.x + 0.5 + Math.cos(this.circlePos) * distFromCore;
            final double targetZ = this.corePos.z + 0.5 + Math.sin(this.circlePos) * distFromCore;
            final double targetY = this.corePos.y + 0.5;
            final double distance = Utils.getDistanceAtoB(targetX, targetY, targetZ, this.field_187126_f, this.field_187127_g, this.field_187128_h);
            if (distance > 0.1 && !this.rotationLock) {
                final Vec3D dir = Vec3D.getDirectionVec(new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h), new Vec3D(targetX, targetY, targetZ));
                final double speed = 0.1 + this.aRandomFloat * 0.1;
                dir.multiply(speed, speed, speed);
                this.moveEntityNoClip(dir.x, dir.y, dir.z);
            }
            else {
                final float rotSpeed = 0.6f * ((this.craftingInventory.getCraftingStage() - 1000) / 1000.0f) + (1.2f - (float)distFromCore);
                this.rotationLock = true;
                if (this.circleDir) {
                    this.circleSpeed = rotSpeed;
                }
                else if (!this.circleDir) {
                    this.circleSpeed = -rotSpeed;
                }
                this.func_187109_b(targetX, targetY, targetZ);
                this.circlePos += this.circleSpeed;
            }
        }
        int chance = 22 - (int)(this.craftingInventory.getCraftingStage() / 2000.0 * 22.0);
        if (chance < 1) {
            chance = 1;
        }
        if (this.field_187136_p.nextInt(chance) == 0) {
            BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)new SubParticle(this.field_187122_b, new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h)));
        }
        this.renderBolt = (this.field_187136_p.nextInt(chance * 2) == 0);
        if (this.renderBolt) {
            final Vec3D pos = this.corePos.copy().add(0.5, 0.5, 0.5);
            BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)new SubParticle(this.field_187122_b, pos));
        }
        this.field_82339_as = this.craftingInventory.getCraftingStage() / 1000.0f;
        this.rotationSpeed = 1.0f + this.craftingInventory.getCraftingStage() / 1000.0f * 10.0f;
        if (this.field_82339_as > 1.0f) {
            this.field_82339_as = 1.0f;
        }
        this.rotation += this.rotationSpeed;
    }
    
    public boolean func_187111_c() {
        return true;
    }
    
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final CCRenderState ccrs = CCRenderState.instance();
        ccrs.draw();
        final float x = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleFusionCrafting.field_70556_an);
        final float y = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleFusionCrafting.field_70554_ao);
        final float z = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleFusionCrafting.field_70555_ap);
        final float correctX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks);
        final float correctY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks);
        final float correctZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks);
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179131_c(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as);
        GlStateManager.func_179109_b(x, y, z);
        GlStateManager.func_179114_b(this.rotation + partialTicks * this.rotationSpeed, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-x, -y, -z);
        ccrs.reset();
        ccrs.startDrawing(7, DefaultVertexFormats.field_181710_j, vertexbuffer);
        final Matrix4 pearlMat = RenderUtils.getMatrix(new Vector3((double)x, (double)y, (double)z), new Rotation(0.0, new Vector3(0.0, 0.0, 0.0)), 0.15 * this.field_70544_f);
        ccrs.bind(vertexbuffer);
        CCModelLibrary.icosahedron7.render(ccrs, new IVertexOperation[] { (IVertexOperation)pearlMat });
        ccrs.draw();
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(x, y, z);
        if (this.renderBolt) {
            this.renderBolt = false;
            RenderEnergyBolt.renderBoltBetween(new Vec3D(), this.corePos.copy().subtract(correctX - 0.5, correctY - 0.5, correctZ - 0.5), 0.05, 1.0, 10, this.field_187136_p.nextLong(), true);
        }
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179140_f();
        GlStateManager.func_179121_F();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
    }
    
    public class SubParticle extends BCParticle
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
}
