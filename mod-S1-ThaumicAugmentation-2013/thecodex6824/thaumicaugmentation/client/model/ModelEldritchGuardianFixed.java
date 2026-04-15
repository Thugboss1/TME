// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.model;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.Minecraft;
import thaumcraft.common.entities.monster.boss.EntityEldritchWarden;
import net.minecraft.entity.Entity;
import thaumcraft.client.renderers.models.entity.ModelEldritchGuardian;

public class ModelEldritchGuardianFixed extends ModelEldritchGuardian
{
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        if (entity instanceof EntityEldritchWarden) {
            final Render<EntityLiving> renderer = (Render<EntityLiving>)Minecraft.func_71410_x().func_175598_ae().func_78713_a((Entity)entity);
            if (renderer instanceof RenderLiving) {
                ((RenderLiving)renderer).func_177105_a((EntityLiving)entity);
            }
            GL11.glDisable(3042);
            GlStateManager.func_179084_k();
            GL11.glBlendFunc(770, 771);
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        }
    }
}
