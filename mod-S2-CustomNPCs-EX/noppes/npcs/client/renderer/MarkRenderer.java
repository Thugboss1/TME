// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.renderer;

import noppes.npcs.client.model.Model2DRenderer;
import net.minecraft.client.renderer.Tessellator;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import noppes.npcs.controllers.data.MarkData;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

public class MarkRenderer
{
    public static ResourceLocation markExclamation;
    public static ResourceLocation markQuestion;
    public static ResourceLocation markPointer;
    public static ResourceLocation markCross;
    public static ResourceLocation markSkull;
    public static ResourceLocation markStar;
    public static int displayList;
    
    public static void render(final EntityLivingBase entity, final double x, final double y, final double z, final MarkData.Mark mark) {
        final Minecraft mc = Minecraft.func_71410_x();
        GlStateManager.func_179094_E();
        final int color = mark.color;
        final float red = (color >> 16 & 0xFF) / 255.0f;
        final float blue = (color >> 8 & 0xFF) / 255.0f;
        final float green = (color & 0xFF) / 255.0f;
        GlStateManager.func_179124_c(red, blue, green);
        GlStateManager.func_179137_b(x, y + entity.field_70131_O + 0.6, z);
        GlStateManager.func_179114_b(-entity.field_70759_as, 0.0f, 1.0f, 0.0f);
        if (mark.type == 2) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(MarkRenderer.markExclamation);
        }
        else if (mark.type == 1) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(MarkRenderer.markQuestion);
        }
        else if (mark.type == 3) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(MarkRenderer.markPointer);
        }
        else if (mark.type == 5) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(MarkRenderer.markCross);
        }
        else if (mark.type == 4) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(MarkRenderer.markSkull);
        }
        else if (mark.type == 6) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(MarkRenderer.markStar);
        }
        if (MarkRenderer.displayList >= 0) {
            GlStateManager.func_179148_o(MarkRenderer.displayList);
        }
        else {
            GL11.glNewList(MarkRenderer.displayList = GLAllocation.func_74526_a(1), 4864);
            GlStateManager.func_179137_b(-0.5, 0.0, 0.0);
            Model2DRenderer.renderItemIn2D(Tessellator.func_178181_a().func_178180_c(), 0.0f, 0.0f, 1.0f, 1.0f, 32, 32, 0.0625f);
            GL11.glEndList();
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        MarkRenderer.markExclamation = new ResourceLocation("customnpcs", "textures/marks/exclamation.png");
        MarkRenderer.markQuestion = new ResourceLocation("customnpcs", "textures/marks/question.png");
        MarkRenderer.markPointer = new ResourceLocation("customnpcs", "textures/marks/pointer.png");
        MarkRenderer.markCross = new ResourceLocation("customnpcs", "textures/marks/cross.png");
        MarkRenderer.markSkull = new ResourceLocation("customnpcs", "textures/marks/skull.png");
        MarkRenderer.markStar = new ResourceLocation("customnpcs", "textures/marks/star.png");
        MarkRenderer.displayList = -1;
    }
}
