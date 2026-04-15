// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.api.EnumColor;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.Minecraft;
import mekanism.client.model.ModelBalloon;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.entity.EntityBalloon;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderBalloon extends Render<EntityBalloon>
{
    public ModelBalloon model;
    private Minecraft mc;
    
    public RenderBalloon(final RenderManager renderManager) {
        super(renderManager);
        this.model = new ModelBalloon();
        this.mc = Minecraft.func_71410_x();
    }
    
    protected ResourceLocation getEntityTexture(@Nonnull final EntityBalloon entity) {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "Balloon.png");
    }
    
    public void doRender(@Nonnull final EntityBalloon balloon, double x, double y, double z, final float f, final float partialTick) {
        final double renderPosX = x - (balloon.field_70142_S + (balloon.field_70165_t - balloon.field_70142_S) * partialTick);
        final double renderPosY = y - (balloon.field_70137_T + (balloon.field_70163_u - balloon.field_70137_T) * partialTick);
        final double renderPosZ = z - (balloon.field_70136_U + (balloon.field_70161_v - balloon.field_70136_U) * partialTick);
        if (balloon.isLatchedToEntity()) {
            x = balloon.latchedEntity.field_70142_S + (balloon.latchedEntity.field_70165_t - balloon.latchedEntity.field_70142_S) * partialTick;
            y = balloon.latchedEntity.field_70137_T + (balloon.latchedEntity.field_70163_u - balloon.latchedEntity.field_70137_T) * partialTick;
            z = balloon.latchedEntity.field_70136_U + (balloon.latchedEntity.field_70161_v - balloon.latchedEntity.field_70136_U) * partialTick;
            x += renderPosX;
            y += renderPosY;
            z += renderPosZ;
            y += balloon.getAddedHeight();
        }
        this.render(balloon.color, x, y, z);
    }
    
    public void render(final EnumColor color, final double x, final double y, final double z) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
        this.mc.field_71446_o.func_110577_a(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "Balloon.png"));
        this.model.render(0.0625f, color);
        GlStateManager.func_179121_F();
    }
}
