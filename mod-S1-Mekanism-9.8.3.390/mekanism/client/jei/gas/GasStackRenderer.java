// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.gas;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.text.TextFormatting;
import mekanism.common.util.LangUtils;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.util.ITooltipFlag;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import mekanism.api.gas.Gas;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IDrawable;
import mekanism.api.gas.GasStack;
import mezz.jei.api.ingredients.IIngredientRenderer;

public class GasStackRenderer implements IIngredientRenderer<GasStack>
{
    private static final int TEX_WIDTH = 16;
    private static final int TEX_HEIGHT = 16;
    private static final int MIN_FLUID_HEIGHT = 1;
    private final int capacityMb;
    private final TooltipMode tooltipMode;
    private final int width;
    private final int height;
    @Nullable
    private final IDrawable overlay;
    
    public GasStackRenderer() {
        this(1000, TooltipMode.ITEM_LIST, 16, 16, null);
    }
    
    public GasStackRenderer(final int capacityMb, final boolean showCapacity, final int width, final int height, @Nullable final IDrawable overlay) {
        this(capacityMb, showCapacity ? TooltipMode.SHOW_AMOUNT_AND_CAPACITY : TooltipMode.SHOW_AMOUNT, width, height, overlay);
    }
    
    public GasStackRenderer(final int capacityMb, final TooltipMode tooltipMode, final int width, final int height, @Nullable final IDrawable overlay) {
        this.capacityMb = capacityMb;
        this.tooltipMode = tooltipMode;
        this.width = width;
        this.height = height;
        this.overlay = overlay;
    }
    
    private static TextureAtlasSprite getStillGasSprite(final Minecraft minecraft, final Gas gas) {
        final TextureMap textureMapBlocks = minecraft.func_147117_R();
        final ResourceLocation gasStill = gas.getIcon();
        TextureAtlasSprite gasStillSprite = null;
        if (gasStill != null) {
            gasStillSprite = textureMapBlocks.getTextureExtry(gasStill.toString());
        }
        if (gasStillSprite == null) {
            gasStillSprite = textureMapBlocks.func_174944_f();
        }
        return gasStillSprite;
    }
    
    private static void drawTextureWithMasking(final double xCoord, final double yCoord, final TextureAtlasSprite textureSprite, final int maskTop, final int maskRight, final double zLevel) {
        final double uMin = textureSprite.func_94209_e();
        double uMax = textureSprite.func_94212_f();
        final double vMin = textureSprite.func_94206_g();
        double vMax = textureSprite.func_94210_h();
        uMax -= maskRight / 16.0 * (uMax - uMin);
        vMax -= maskTop / 16.0 * (vMax - vMin);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexBuffer = tessellator.func_178180_c();
        vertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vertexBuffer.func_181662_b(xCoord, yCoord + 16.0, zLevel).func_187315_a(uMin, vMax).func_181675_d();
        vertexBuffer.func_181662_b(xCoord + 16.0 - maskRight, yCoord + 16.0, zLevel).func_187315_a(uMax, vMax).func_181675_d();
        vertexBuffer.func_181662_b(xCoord + 16.0 - maskRight, yCoord + maskTop, zLevel).func_187315_a(uMax, vMin).func_181675_d();
        vertexBuffer.func_181662_b(xCoord, yCoord + maskTop, zLevel).func_187315_a(uMin, vMin).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void render(final Minecraft minecraft, final int xPosition, final int yPosition, @Nullable final GasStack gasStack) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179141_d();
        this.drawGas(minecraft, xPosition, yPosition, gasStack);
        if (this.overlay != null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 200.0f);
            this.overlay.draw(minecraft, xPosition, yPosition);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179118_c();
        GlStateManager.func_179084_k();
    }
    
    private void drawGas(final Minecraft minecraft, final int xPosition, final int yPosition, @Nullable final GasStack gasStack) {
        final Gas gas = (gasStack == null) ? null : gasStack.getGas();
        if (gas == null) {
            return;
        }
        int scaledAmount = gasStack.amount * this.height / this.capacityMb;
        if (gasStack.amount > 0 && scaledAmount < 1) {
            scaledAmount = 1;
        }
        if (scaledAmount > this.height) {
            scaledAmount = this.height;
        }
        this.drawTiledSprite(minecraft, xPosition, yPosition, this.width, this.height, gas, scaledAmount, getStillGasSprite(minecraft, gas));
    }
    
    private void drawTiledSprite(final Minecraft minecraft, final int xPosition, final int yPosition, final int tiledWidth, final int tiledHeight, final Gas gas, final int scaledAmount, final TextureAtlasSprite sprite) {
        minecraft.field_71446_o.func_110577_a(TextureMap.field_110575_b);
        MekanismRenderer.color(gas);
        final int xTileCount = tiledWidth / 16;
        final int xRemainder = tiledWidth - xTileCount * 16;
        final int yTileCount = scaledAmount / 16;
        final int yRemainder = scaledAmount - yTileCount * 16;
        final int yStart = yPosition + tiledHeight;
        for (int xTile = 0; xTile <= xTileCount; ++xTile) {
            final int width = (xTile == xTileCount) ? xRemainder : 16;
            if (width > 0) {
                final int x = xPosition + xTile * 16;
                final int maskRight = 16 - width;
                for (int yTile = 0; yTile <= yTileCount; ++yTile) {
                    final int height = (yTile == yTileCount) ? yRemainder : 16;
                    if (height > 0) {
                        final int y = yStart - (yTile + 1) * 16;
                        final int maskTop = 16 - height;
                        drawTextureWithMasking(x, y, sprite, maskTop, maskRight, 100.0);
                    }
                }
            }
        }
        MekanismRenderer.resetColor();
    }
    
    public List<String> getTooltip(final Minecraft minecraft, final GasStack gasStack, final ITooltipFlag tooltipFlag) {
        final List<String> tooltip = new ArrayList<String>();
        final Gas gasType = gasStack.getGas();
        if (gasType == null) {
            return tooltip;
        }
        final String gasName = gasType.getLocalizedName();
        tooltip.add(gasName);
        if (this.tooltipMode == TooltipMode.SHOW_AMOUNT_AND_CAPACITY) {
            final String amount = LangUtils.localizeWithFormat("jei.tooltip.liquid.amount.with.capacity", gasStack.amount, this.capacityMb);
            tooltip.add(TextFormatting.GRAY + amount);
        }
        else if (this.tooltipMode == TooltipMode.SHOW_AMOUNT) {
            final String amount = LangUtils.localizeWithFormat("jei.tooltip.liquid.amount", gasStack.amount);
            tooltip.add(TextFormatting.GRAY + amount);
        }
        return tooltip;
    }
    
    public FontRenderer getFontRenderer(final Minecraft minecraft, final GasStack gasStack) {
        return minecraft.field_71466_p;
    }
    
    enum TooltipMode
    {
        SHOW_AMOUNT, 
        SHOW_AMOUNT_AND_CAPACITY, 
        ITEM_LIST;
    }
}
