// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client.render;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import flaxbeard.immersivepetroleum.client.model.ModelSpeedboat;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import flaxbeard.immersivepetroleum.common.entity.EntitySpeedboat;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderSpeedboat extends Render<EntitySpeedboat>
{
    private static String texture;
    private static String textureArmor;
    protected ModelSpeedboat modelBoat;
    
    public RenderSpeedboat(final RenderManager renderManagerIn) {
        super(renderManagerIn);
        this.modelBoat = new ModelSpeedboat();
        this.field_76989_e = 0.5f;
    }
    
    public void doRender(final EntitySpeedboat entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        this.setupTranslation(x, y, z);
        this.setupRotation(entity, entityYaw, partialTicks);
        ClientUtils.bindTexture(entity.isFireproof ? RenderSpeedboat.textureArmor : RenderSpeedboat.texture);
        if (entity.inLava) {
            GlStateManager.func_179109_b(0.0f, -0.24375f, 0.0f);
        }
        if (this.field_188301_f) {
            GlStateManager.func_179142_g();
            GlStateManager.func_187431_e(this.func_188298_c((Entity)entity));
        }
        this.modelBoat.func_78088_a((Entity)entity, partialTicks, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        if (entity.hasIcebreaker) {
            ClientUtils.bindTexture(RenderSpeedboat.textureArmor);
            this.modelBoat.renderIcebreaker((Entity)entity, partialTicks, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        }
        if (entity.hasRudders) {
            ClientUtils.bindTexture(RenderSpeedboat.textureArmor);
            this.modelBoat.renderRudders((Entity)entity, partialTicks, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        }
        if (entity.hasTank) {
            ClientUtils.bindTexture(RenderSpeedboat.textureArmor);
            this.modelBoat.renderTank((Entity)entity, partialTicks, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        }
        if (entity.hasPaddles) {
            ClientUtils.bindTexture(RenderSpeedboat.texture);
            this.modelBoat.renderPaddles((Entity)entity, partialTicks, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        }
        if (this.field_188301_f) {
            GlStateManager.func_187417_n();
            GlStateManager.func_179119_h();
        }
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    public void setupRotation(final EntitySpeedboat boat, final float p_188311_2_, final float p_188311_3_) {
        GlStateManager.func_179114_b(180.0f - p_188311_2_, 0.0f, 1.0f, 0.0f);
        final float f = boat.func_70268_h() - p_188311_3_;
        float f2 = boat.func_70271_g() - p_188311_3_;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f > 0.0f) {
            GlStateManager.func_179114_b(MathHelper.func_76126_a(f) * f * f2 / 10.0f * boat.func_70267_i(), 1.0f, 0.0f, 0.0f);
        }
        if (boat.isBoosting) {
            GlStateManager.func_179114_b(3.0f, 1.0f, 0.0f, 0.0f);
        }
        GlStateManager.func_179152_a(-1.0f, -1.0f, 1.0f);
    }
    
    public void setupTranslation(final double p_188309_1_, final double p_188309_3_, final double p_188309_5_) {
        GlStateManager.func_179109_b((float)p_188309_1_, (float)p_188309_3_ + 0.375f, (float)p_188309_5_);
    }
    
    public boolean func_188295_H_() {
        return true;
    }
    
    public void renderMultipass(final EntitySpeedboat p_188300_1_, final double p_188300_2_, final double p_188300_4_, final double p_188300_6_, final float p_188300_8_, final float p_188300_9_) {
        GlStateManager.func_179094_E();
        this.setupTranslation(p_188300_2_, p_188300_4_, p_188300_6_);
        this.setupRotation(p_188300_1_, p_188300_8_, p_188300_9_);
        ClientUtils.bindTexture(RenderSpeedboat.texture);
        this.modelBoat.func_187054_b((Entity)p_188300_1_, p_188300_9_, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation getEntityTexture(final EntitySpeedboat entity) {
        return new ResourceLocation(RenderSpeedboat.texture);
    }
    
    static {
        RenderSpeedboat.texture = "immersivepetroleum:textures/models/boat_motor.png";
        RenderSpeedboat.textureArmor = "immersivepetroleum:textures/models/boat_motor_armor.png";
    }
}
