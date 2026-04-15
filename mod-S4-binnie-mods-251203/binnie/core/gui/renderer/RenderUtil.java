// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.renderer;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.core.ForestryAPI;
import net.minecraft.client.renderer.texture.TextureMap;
import binnie.core.BinnieCore;
import javax.annotation.Nullable;
import net.minecraftforge.fml.client.config.GuiUtils;
import java.util.Iterator;
import java.util.List;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.geometry.Area;
import binnie.core.api.gui.IPoint;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.Minecraft;
import com.google.common.base.Preconditions;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import binnie.core.gui.geometry.Point;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderUtil
{
    private RenderUtil() {
    }
    
    public static void drawItem(final Point pos, final ItemStack itemStack) {
        drawItem(pos, itemStack, false);
    }
    
    public static void drawItem(final Point pos, final ItemStack itemStack, final boolean rotating) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179126_j();
        GlStateManager.func_179123_a();
        Preconditions.checkNotNull((Object)itemStack);
        final Minecraft minecraft = Minecraft.func_71410_x();
        RenderHelper.func_74520_c();
        final RenderItem renderItem = minecraft.func_175599_af();
        final FontRenderer font = getFontRenderer(minecraft, itemStack);
        if (rotating) {
            GlStateManager.func_179094_E();
            final float phase = (float)(Minecraft.func_71386_F() / 20L);
            GlStateManager.func_179109_b(8.0f, 8.0f, 150.0f);
            GlStateManager.func_179114_b(phase, 0.0f, -0.866f, 0.5f);
            GlStateManager.func_179109_b(-8.0f, -8.0f, -150.0f);
        }
        renderItem.func_184391_a((EntityLivingBase)null, itemStack, pos.xPos(), pos.yPos());
        if (rotating) {
            GlStateManager.func_179121_F();
        }
        renderItem.func_180453_a(font, itemStack, pos.xPos(), pos.yPos(), (String)null);
        RenderHelper.func_74518_a();
        GlStateManager.func_179099_b();
        GlStateManager.func_179084_k();
        GlStateManager.func_179097_i();
    }
    
    private static FontRenderer getFontRenderer(final Minecraft minecraft, final ItemStack ingredient) {
        FontRenderer fontRenderer = ingredient.func_77973_b().getFontRenderer(ingredient);
        if (fontRenderer == null) {
            fontRenderer = minecraft.field_71466_p;
        }
        return fontRenderer;
    }
    
    public static void drawTexture(final double xCoord, final double yCoord, final TextureAtlasSprite textureSprite, final int maskTop, final int maskRight, final double zLevel) {
        final double uMin = textureSprite.func_94209_e();
        double uMax = textureSprite.func_94212_f();
        final double vMin = textureSprite.func_94206_g();
        double vMax = textureSprite.func_94210_h();
        uMax -= maskRight / 16.0 * (uMax - uMin);
        vMax -= maskTop / 16.0 * (vMax - vMin);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferBuilder = tessellator.func_178180_c();
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferBuilder.func_181662_b(xCoord, yCoord + 16.0, zLevel).func_187315_a(uMin, vMax).func_181675_d();
        bufferBuilder.func_181662_b(xCoord + 16.0 - maskRight, yCoord + 16.0, zLevel).func_187315_a(uMax, vMax).func_181675_d();
        bufferBuilder.func_181662_b(xCoord + 16.0 - maskRight, yCoord + maskTop, zLevel).func_187315_a(uMax, vMin).func_181675_d();
        bufferBuilder.func_181662_b(xCoord, yCoord + maskTop, zLevel).func_187315_a(uMin, vMin).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static void setColour(final int hexColour) {
        int a = (hexColour & 0xFF000000) >> 24;
        final int r = (hexColour & 0xFF0000) >> 16;
        final int g = (hexColour & 0xFF00) >> 8;
        final int b = hexColour & 0xFF;
        if (a < 0) {
            a += 256;
        }
        if (a > 0 && a != 255) {
            GlStateManager.func_179131_c(r / 255.0f, g / 255.0f, b / 255.0f, a / 255.0f);
        }
        else {
            GlStateManager.func_179124_c(r / 255.0f, g / 255.0f, b / 255.0f);
        }
    }
    
    public static int getTextWidth(final String text) {
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        return fontRenderer.func_78256_a(text);
    }
    
    public static int getTextHeight() {
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        return (fontRenderer == null) ? 0 : fontRenderer.field_78288_b;
    }
    
    public static void drawText(final IPoint pos, final String text, final int colour) {
        drawText(new Area(pos, new Point(500, 500)), TextJustification.TOP_LEFT, text, colour);
    }
    
    public static void drawText(final IArea area, final TextJustification justification, final String text, final int colour) {
        final IPoint pos = area.pos();
        if (area.size().xPos() <= 0.0f) {
            return;
        }
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        final List<String> wrappedStrings = fontRenderer.func_78271_c(text, area.size().xPos());
        final float totalHeight = (float)(wrappedStrings.size() * getTextHeight());
        float posY = (float)pos.yPos();
        if (area.size().yPos() > totalHeight) {
            posY += (area.size().yPos() - totalHeight) * justification.getYOffset();
        }
        for (final String string : wrappedStrings) {
            final float stringWidth = (float)getTextWidth(string);
            float posX = area.size().xPos() - stringWidth;
            posX *= justification.getXOffset();
            GlStateManager.func_179097_i();
            fontRenderer.func_78276_b(string, (int)(pos.xPos() + posX), (int)posY, colour);
            posY += getTextHeight();
        }
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
    }
    
    public static void drawSolidRect(final float left, final float top, final float right, final float bottom, final int color) {
        GuiUtils.drawGradientRect(0, (int)left, (int)top, (int)right, (int)bottom, color, color);
    }
    
    public static void drawSolidRect(final IArea area, final int colour) {
        drawSolidRect((float)area.pos().xPos(), (float)area.pos().yPos(), (float)(area.pos().xPos() + area.size().xPos()), (float)(area.pos().yPos() + area.size().yPos()), 0xFF000000 | colour);
    }
    
    public static void drawSolidRectWithAlpha(final IArea area, final int color) {
        drawSolidRect((float)area.pos().xPos(), (float)area.pos().yPos(), (float)(area.pos().xPos() + area.size().xPos()), (float)(area.pos().yPos() + area.size().yPos()), color);
    }
    
    public static void drawGradientRect(final IArea area, final int startColor, final int endColor) {
        GuiUtils.drawGradientRect(0, area.pos().xPos(), area.pos().yPos(), area.pos().xPos() + area.size().xPos(), area.pos().yPos() + area.size().yPos(), startColor, endColor);
    }
    
    public static void drawSprite(final Point pos, @Nullable final TextureAtlasSprite icon) {
        if (icon != null) {
            BinnieCore.getBinnieProxy().bindTexture(TextureMap.field_110575_b);
            drawTexture(pos.xPos(), pos.yPos(), icon, 0, 0, 0.0);
        }
    }
    
    public static void drawGuiSprite(final Point pos, @Nullable final TextureAtlasSprite icon) {
        if (icon != null) {
            BinnieCore.getBinnieProxy().bindTexture(ForestryAPI.textureManager.getGuiTextureMap());
            drawTexture(pos.xPos(), pos.yPos(), icon, 0, 0, 0.0);
        }
    }
    
    public static void drawFluid(final Point pos, @Nullable final FluidStack fluidStack) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179141_d();
        final Minecraft minecraft = Minecraft.func_71410_x();
        if (fluidStack != null) {
            final Fluid fluid = fluidStack.getFluid();
            if (fluid != null) {
                final TextureAtlasSprite stillSprite = getStillFluidSprite(minecraft, fluid);
                final int fluidColor = fluid.getColor(fluidStack);
                minecraft.field_71446_o.func_110577_a(TextureMap.field_110575_b);
                setColour(fluidColor);
                drawTexture(pos.xPos(), pos.yPos(), stillSprite, 0, 0, 100.0);
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    private static TextureAtlasSprite getStillFluidSprite(final Minecraft minecraft, final Fluid fluid) {
        final TextureMap textureMapBlocks = minecraft.func_147117_R();
        final ResourceLocation fluidStill = fluid.getStill();
        TextureAtlasSprite fluidStillSprite = null;
        if (fluidStill != null) {
            fluidStillSprite = textureMapBlocks.getTextureExtry(fluidStill.toString());
        }
        if (fluidStillSprite == null) {
            fluidStillSprite = textureMapBlocks.func_174944_f();
        }
        return fluidStillSprite;
    }
}
