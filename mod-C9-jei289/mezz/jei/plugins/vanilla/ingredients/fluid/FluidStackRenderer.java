// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.ingredients.fluid;

import net.minecraft.util.text.TextFormatting;
import mezz.jei.util.Translator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IDrawable;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.IIngredientRenderer;

public class FluidStackRenderer implements IIngredientRenderer<FluidStack>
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
    
    public FluidStackRenderer() {
        this(1000, TooltipMode.ITEM_LIST, 16, 16, null);
    }
    
    public FluidStackRenderer(final int capacityMb, final boolean showCapacity, final int width, final int height, @Nullable final IDrawable overlay) {
        this(capacityMb, showCapacity ? TooltipMode.SHOW_AMOUNT_AND_CAPACITY : TooltipMode.SHOW_AMOUNT, width, height, overlay);
    }
    
    public FluidStackRenderer(final int capacityMb, final TooltipMode tooltipMode, final int width, final int height, @Nullable final IDrawable overlay) {
        this.capacityMb = capacityMb;
        this.tooltipMode = tooltipMode;
        this.width = width;
        this.height = height;
        this.overlay = overlay;
    }
    
    @Override
    public void render(final Minecraft minecraft, final int xPosition, final int yPosition, @Nullable final FluidStack fluidStack) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179141_d();
        this.drawFluid(minecraft, xPosition, yPosition, fluidStack);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.overlay != null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 200.0f);
            this.overlay.draw(minecraft, xPosition, yPosition);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179118_c();
        GlStateManager.func_179084_k();
    }
    
    private void drawFluid(final Minecraft minecraft, final int xPosition, final int yPosition, @Nullable final FluidStack fluidStack) {
        if (fluidStack == null) {
            return;
        }
        final Fluid fluid = fluidStack.getFluid();
        if (fluid == null) {
            return;
        }
        final TextureAtlasSprite fluidStillSprite = getStillFluidSprite(minecraft, fluid);
        final int fluidColor = fluid.getColor(fluidStack);
        int scaledAmount = fluidStack.amount * this.height / this.capacityMb;
        if (fluidStack.amount > 0 && scaledAmount < 1) {
            scaledAmount = 1;
        }
        if (scaledAmount > this.height) {
            scaledAmount = this.height;
        }
        this.drawTiledSprite(minecraft, xPosition, yPosition, this.width, this.height, fluidColor, scaledAmount, fluidStillSprite);
    }
    
    private void drawTiledSprite(final Minecraft minecraft, final int xPosition, final int yPosition, final int tiledWidth, final int tiledHeight, final int color, final int scaledAmount, final TextureAtlasSprite sprite) {
        minecraft.field_71446_o.func_110577_a(TextureMap.field_110575_b);
        setGLColorFromInt(color);
        final int xTileCount = tiledWidth / 16;
        final int xRemainder = tiledWidth - xTileCount * 16;
        final int yTileCount = scaledAmount / 16;
        final int yRemainder = scaledAmount - yTileCount * 16;
        final int yStart = yPosition + tiledHeight;
        for (int xTile = 0; xTile <= xTileCount; ++xTile) {
            for (int yTile = 0; yTile <= yTileCount; ++yTile) {
                final int width = (xTile == xTileCount) ? xRemainder : 16;
                final int height = (yTile == yTileCount) ? yRemainder : 16;
                final int x = xPosition + xTile * 16;
                final int y = yStart - (yTile + 1) * 16;
                if (width > 0 && height > 0) {
                    final int maskTop = 16 - height;
                    final int maskRight = 16 - width;
                    drawTextureWithMasking(x, y, sprite, maskTop, maskRight, 100.0);
                }
            }
        }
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
    
    private static void setGLColorFromInt(final int color) {
        final float red = (color >> 16 & 0xFF) / 255.0f;
        final float green = (color >> 8 & 0xFF) / 255.0f;
        final float blue = (color & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(red, green, blue, 1.0f);
    }
    
    private static void drawTextureWithMasking(final double xCoord, final double yCoord, final TextureAtlasSprite textureSprite, final int maskTop, final int maskRight, final double zLevel) {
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
    
    @Override
    public List<String> getTooltip(final Minecraft minecraft, final FluidStack fluidStack, final ITooltipFlag tooltipFlag) {
        final List<String> tooltip = new ArrayList<String>();
        final Fluid fluidType = fluidStack.getFluid();
        if (fluidType == null) {
            return tooltip;
        }
        final String fluidName = fluidType.getLocalizedName(fluidStack);
        tooltip.add(fluidName);
        if (this.tooltipMode == TooltipMode.SHOW_AMOUNT_AND_CAPACITY) {
            final String amount = Translator.translateToLocalFormatted("jei.tooltip.liquid.amount.with.capacity", fluidStack.amount, this.capacityMb);
            tooltip.add(TextFormatting.GRAY + amount);
        }
        else if (this.tooltipMode == TooltipMode.SHOW_AMOUNT) {
            final String amount = Translator.translateToLocalFormatted("jei.tooltip.liquid.amount", fluidStack.amount);
            tooltip.add(TextFormatting.GRAY + amount);
        }
        return tooltip;
    }
    
    enum TooltipMode
    {
        SHOW_AMOUNT, 
        SHOW_AMOUNT_AND_CAPACITY, 
        ITEM_LIST;
    }
}
