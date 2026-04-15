// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.renderer.texture.TextureMap;
import java.util.Collections;
import java.util.Collection;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fluids.FluidTank;
import net.minecraft.client.gui.Gui;

public class GuiFluidTank extends Gui
{
    private static final int TEX_WIDTH = 16;
    private static final int TEX_HEIGHT = 16;
    private static final int MIN_FLUID_HEIGHT = 1;
    public int x;
    public int y;
    public int width;
    public int height;
    public FluidTank tank;
    public int tankColor;
    
    public GuiFluidTank(final int x, final int y, final int width, final int height, final FluidTank tank) {
        this.tankColor = -8454144;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.tank = tank;
    }
    
    public void render(final int mouseX, final int mouseY) {
        final int totalLines = Math.round(this.height / 5.0f);
        final int half = totalLines / 2;
        GlStateManager.func_179147_l();
        GlStateManager.func_179141_d();
        this.drawFluid(Minecraft.func_71410_x(), this.x, this.y);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0f, 0.0f, 200.0f);
        GL11.glDisable(3553);
        for (int l = 0; l < totalLines; ++l) {
            RenderUtil.drawColoredModalRect(this.x, this.y + l * 5, this.width / ((l == half) ? 1 : 2), 1.0, this.tankColor);
        }
        GL11.glEnable(3553);
        GL11.glPopMatrix();
    }
    
    public boolean postRender(final int mouseX, final int mouseY) {
        if (this.isHovered(mouseX, mouseY)) {
            GL11.glDisable(3553);
            RenderUtil.drawColoredModalRect(this.x, this.y, this.width, this.height, -1426063361);
            GL11.glEnable(3553);
            return HCNet.getMouseStack((EntityPlayer)Minecraft.func_71410_x().field_71439_g).func_190926_b();
        }
        return false;
    }
    
    public void addTooltip(final int mouseX, final int mouseY, final List<String> tooltip) {
        tooltip.addAll(this.getTooltip(mouseX, mouseY));
    }
    
    public List<String> getTooltip(final int mouseX, final int mouseY) {
        if (this.isHovered(mouseX, mouseY)) {
            return GuiWidgets.createTooltipForFluidTank(this.tank);
        }
        return Collections.emptyList();
    }
    
    public boolean isHovered(final int mouseX, final int mouseY) {
        return mouseX >= this.x && mouseY >= this.y && mouseX < this.x + this.width && mouseY < this.y + this.height;
    }
    
    private void drawFluid(final Minecraft minecraft, final int xPosition, final int yPosition) {
        final FluidStack fluidStack = this.tank.getFluid();
        if (fluidStack == null) {
            return;
        }
        final Fluid fluid = fluidStack.getFluid();
        if (fluid == null) {
            return;
        }
        final TextureAtlasSprite tas = getStillFluidSprite(minecraft, fluid);
        final int fluidColor = fluid.getColor(fluidStack);
        float scaledAmount = fluidStack.amount * this.height / (float)this.tank.getCapacity();
        if (scaledAmount > this.height) {
            scaledAmount = (float)this.height;
        }
        minecraft.field_71446_o.func_110577_a(TextureMap.field_110575_b);
        setGLColorFromInt(fluidColor);
        int start = 0;
        float BarHeight = scaledAmount;
        float x;
        do {
            x = 0.0f;
            if (BarHeight > 16.0f) {
                x = 16.0f;
                BarHeight -= 16.0f;
            }
            else {
                x = BarHeight;
                BarHeight = 0.0f;
            }
            RenderUtil.drawTexturedModalRect(this.x, this.y + this.height - x - start, tas, this.width, x);
            start += 16;
        } while (x != 0.0f && BarHeight != 0.0f);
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
    
    private void drawTiledSprite(final Minecraft minecraft, final int xPosition, final int yPosition, final int tiledWidth, final int tiledHeight, final int color, final float scaledAmount, final TextureAtlasSprite sprite) {
        final int xTileCount = tiledWidth / 16;
        final int xRemainder = tiledWidth - xTileCount * 16;
        final float yTileCount = scaledAmount / 16.0f;
        final float yRemainder = scaledAmount - yTileCount * 16.0f;
        final int yStart = yPosition + tiledHeight;
        for (int xTile = 0; xTile <= xTileCount; ++xTile) {
            for (int yTile = 0; yTile <= yTileCount; ++yTile) {
                final int width = (xTile == xTileCount) ? xRemainder : 16;
                final float height = (yTile == yTileCount) ? yRemainder : 16.0f;
                final int x = xPosition + xTile * 16;
                final int y = yStart - (yTile + 1) * 16;
                if (width > 0 && height > 0.0f) {
                    drawTextureWithMasking(x, y, sprite, 16.0f - height, 16 - width, 100.0);
                }
            }
        }
    }
    
    private static void setGLColorFromInt(final int color) {
        final float red = (color >> 16 & 0xFF) / 255.0f;
        final float green = (color >> 8 & 0xFF) / 255.0f;
        final float blue = (color & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(red, green, blue, 1.0f);
    }
    
    private static void drawTextureWithMasking(final double xCoord, final double yCoord, final TextureAtlasSprite textureSprite, final float maskTop, final int maskRight, final double zLevel) {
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
}
