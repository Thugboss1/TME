// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.effect;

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
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.blocks.tileentity.TileCraftingInjector;
import com.brandon3055.brandonscore.client.particle.BCParticle;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionCraftingInventory;
import com.brandon3055.brandonscore.lib.Vec3D;
import java.util.Random;

public class EffectTrackerFusionCrafting
{
    public static double interpPosX;
    public static double interpPosY;
    public static double interpPosZ;
    private Random rand;
    private final Vec3D corePos;
    public final IFusionCraftingInventory craftingInventory;
    private final int effectCount;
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
    public float alpha;
    public float scale;
    public float red;
    public float green;
    public float blue;
    
    public EffectTrackerFusionCrafting(final World world, final Vec3D pos, final Vec3D corePos, final IFusionCraftingInventory craftingInventory, final int effectCount) {
        this.rand = new Random();
        this.renderBolt = 0;
        this.rotationSpeed = 1.0f;
        this.aRandomFloat = 0.0f;
        this.positionLocked = false;
        this.prevPos = new Vec3D();
        this.circlePosition = new Vec3D();
        this.boltSeed = 0L;
        this.alpha = 0.0f;
        this.scale = 1.0f;
        this.red = 0.0f;
        this.green = 1.0f;
        this.blue = 1.0f;
        this.world = world;
        this.corePos = corePos;
        this.craftingInventory = craftingInventory;
        this.effectCount = effectCount;
        this.rotation = (float)this.rand.nextInt(1000);
        this.aRandomFloat = this.rand.nextFloat();
        this.pos = pos.copy();
        this.startPos = pos.copy();
        this.prevPos.set(pos);
    }
    
    public void onUpdate(final boolean isMoving) {
        this.prevPos.set(this.pos);
        if (isMoving) {
            if (this.pos.equals((Object)this.startPos)) {
                this.world.func_184134_a(this.pos.x, this.pos.y, this.pos.z, DESoundHandler.fusionComplete, SoundCategory.BLOCKS, 0.5f, 0.5f, false);
            }
            final double distance = Utils.getDistanceAtoB(this.circlePosition, this.pos);
            if (distance > 0.1 && !this.positionLocked) {
                if (this.scale > 1.0f) {
                    this.scale -= 0.05f;
                }
                final Vec3D dir = Vec3D.getDirectionVec(this.pos, this.circlePosition);
                final double speed = 0.1 + this.aRandomFloat * 0.1;
                dir.multiply(speed, speed, speed);
                this.pos.add(dir.x, dir.y, dir.z);
            }
            else {
                if (!this.positionLocked) {
                    this.world.func_184134_a(this.pos.x, this.pos.y, this.pos.z, DESoundHandler.fusionComplete, SoundCategory.BLOCKS, 2.0f, 0.5f, false);
                }
                this.positionLocked = true;
                this.pos.set(this.circlePosition);
            }
        }
        else {
            this.scale = 1.5f;
        }
        int chance = 22 - (int)(this.craftingInventory.getCraftingStage() / 2000.0 * 22.0);
        if (chance < 1) {
            chance = 1;
        }
        if (this.rand.nextInt(chance) == 0) {
            BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)new SubParticle(this.world, this.pos));
        }
        if (this.renderBolt > 0) {
            --this.renderBolt;
        }
        if (this.rand.nextInt(chance * 2 + (int)(this.effectCount * 1.5)) == 0) {
            this.renderBolt = 1;
            this.boltSeed = this.rand.nextLong();
            final Vec3D pos = this.corePos.copy().add(0.5, 0.5, 0.5);
            BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)new SubParticle(this.world, pos));
            this.world.func_184134_a(pos.x, pos.y, pos.z, DESoundHandler.energyBolt, SoundCategory.BLOCKS, 1.0f, 0.9f + this.rand.nextFloat() * 0.2f, false);
        }
        if (this.craftingInventory.getCraftingStage() < 1000) {
            final TileEntity tile = this.world.func_175625_s(this.pos.getPos());
            if (tile instanceof TileCraftingInjector && this.craftingInventory.getIngredientEnergyCost() > 0L) {
                this.alpha = (float)(((TileCraftingInjector)tile).getInjectorCharge() / (double)this.craftingInventory.getIngredientEnergyCost());
            }
        }
        else {
            this.alpha = 1.0f;
        }
        this.rotationSpeed = 1.0f + this.craftingInventory.getCraftingStage() / 1000.0f * 10.0f;
        if (this.alpha > 1.0f) {
            this.alpha = 1.0f;
        }
        this.rotation += this.rotationSpeed;
    }
    
    public void renderEffect(final Tessellator tessellator, final float partialTicks) {
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        final CCRenderState ccrs = CCRenderState.instance();
        final float relativeX = (float)(this.prevPos.x + (this.pos.x - this.prevPos.x) * partialTicks - EffectTrackerFusionCrafting.interpPosX);
        final float relativeY = (float)(this.prevPos.y + (this.pos.y - this.prevPos.y) * partialTicks - EffectTrackerFusionCrafting.interpPosY);
        final float relativeZ = (float)(this.prevPos.z + (this.pos.z - this.prevPos.z) * partialTicks - EffectTrackerFusionCrafting.interpPosZ);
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
        if (this.renderBolt > 0) {
            RenderEnergyBolt.renderBoltBetween(new Vec3D(), this.corePos.copy().subtract(correctX - 0.5, correctY - 0.5, correctZ - 0.5), 0.05, 1.0, 10, this.boltSeed, true);
        }
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179140_f();
        GlStateManager.func_179121_F();
    }
    
    static {
        EffectTrackerFusionCrafting.interpPosX = 0.0;
        EffectTrackerFusionCrafting.interpPosY = 0.0;
        EffectTrackerFusionCrafting.interpPosZ = 0.0;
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
