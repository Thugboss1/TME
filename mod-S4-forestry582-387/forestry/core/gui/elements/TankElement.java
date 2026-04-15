// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import forestry.core.utils.Translator;
import net.minecraft.item.EnumRarity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fluids.FluidTankInfo;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import forestry.core.gui.Drawable;

public class TankElement extends GuiElement
{
    @Nullable
    private final Drawable background;
    @Nullable
    private final Drawable overlay;
    private final Supplier<FluidTankInfo> tank;
    
    public TankElement(final int xPos, final int yPos, @Nullable final Drawable background, final Supplier<FluidTankInfo> tank) {
        this(xPos, yPos, background, tank, null);
    }
    
    public TankElement(final int xPos, final int yPos, @Nullable final Drawable background, final Supplier<FluidTankInfo> tank, @Nullable final Drawable overlay) {
        this(xPos, yPos, background, tank, overlay, 16, 58);
    }
    
    public TankElement(final int xPos, final int yPos, @Nullable final Drawable background, final Supplier<FluidTankInfo> tank, @Nullable final Drawable overlay, final int width, final int height) {
        super(xPos, yPos, width, height);
        this.background = background;
        this.tank = tank;
        this.overlay = overlay;
    }
    
    @Nullable
    private FluidTankInfo getTank() {
        return this.tank.get();
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        if (this.background != null) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.background.draw(0, 0);
        }
        final FluidTankInfo tankInfo = this.getTank();
        if (tankInfo == null || tankInfo.capacity <= 0) {
            return;
        }
        final FluidStack contents = tankInfo.fluid;
        final Minecraft minecraft = Minecraft.func_71410_x();
        final TextureManager textureManager = minecraft.func_110434_K();
        if (contents != null && contents.amount > 0 && contents.getFluid() != null) {
            final Fluid fluid = contents.getFluid();
            if (fluid != null) {
                final TextureMap textureMapBlocks = minecraft.func_147117_R();
                final ResourceLocation fluidStill = fluid.getStill();
                TextureAtlasSprite fluidStillSprite = null;
                if (fluidStill != null) {
                    fluidStillSprite = textureMapBlocks.getTextureExtry(fluidStill.toString());
                }
                if (fluidStillSprite == null) {
                    fluidStillSprite = textureMapBlocks.func_174944_f();
                }
                final int fluidColor = fluid.getColor(contents);
                int scaledAmount = contents.amount * this.height / tankInfo.capacity;
                if (contents.amount > 0 && scaledAmount < 1) {
                    scaledAmount = 1;
                }
                if (scaledAmount > this.height) {
                    scaledAmount = this.height;
                }
                textureManager.func_110577_a(TextureMap.field_110575_b);
                setGLColorFromInt(fluidColor);
                final int xTileCount = this.width / 16;
                final int xRemainder = this.width - xTileCount * 16;
                final int yTileCount = scaledAmount / 16;
                final int yRemainder = scaledAmount - yTileCount * 16;
                final int yStart = this.height;
                for (int xTile = 0; xTile <= xTileCount; ++xTile) {
                    for (int yTile = 0; yTile <= yTileCount; ++yTile) {
                        final int width = (xTile == xTileCount) ? xRemainder : 16;
                        final int height = (yTile == yTileCount) ? yRemainder : 16;
                        final int x = xTile * 16;
                        final int y = yStart - (yTile + 1) * 16;
                        if (width > 0 && height > 0) {
                            final int maskTop = 16 - height;
                            final int maskRight = 16 - width;
                            drawFluidTexture(x, y, fluidStillSprite, maskTop, maskRight, 100.0);
                        }
                    }
                }
            }
        }
        if (this.overlay != null) {
            GlStateManager.func_179097_i();
            this.overlay.draw(0, 0);
            GlStateManager.func_179126_j();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179118_c();
    }
    
    @Override
    public List<String> getTooltip(final int mouseX, final int mouseY) {
        final FluidTankInfo tankInfo = this.getTank();
        if (tankInfo == null) {
            return Collections.emptyList();
        }
        final List<String> toolTip = new ArrayList<String>();
        int amount = 0;
        final FluidStack fluidStack = tankInfo.fluid;
        if (fluidStack != null) {
            final Fluid fluidType = fluidStack.getFluid();
            EnumRarity rarity = fluidType.getRarity();
            if (rarity == null) {
                rarity = EnumRarity.COMMON;
            }
            toolTip.add(rarity.field_77937_e + fluidType.getLocalizedName(fluidStack));
            amount = fluidStack.amount;
        }
        final String liquidAmount = Translator.translateToLocalFormatted("for.gui.tooltip.liquid.amount", amount, tankInfo.capacity);
        toolTip.add(liquidAmount);
        return toolTip;
    }
    
    @Override
    public boolean hasTooltip() {
        return true;
    }
    
    private static void setGLColorFromInt(final int color) {
        final float red = (color >> 16 & 0xFF) / 255.0f;
        final float green = (color >> 8 & 0xFF) / 255.0f;
        final float blue = (color & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(red, green, blue, 1.0f);
    }
    
    private static void drawFluidTexture(final double xCoord, final double yCoord, final TextureAtlasSprite textureSprite, final int maskTop, final int maskRight, final double zLevel) {
        final double uMin = textureSprite.func_94209_e();
        double uMax = textureSprite.func_94212_f();
        final double vMin = textureSprite.func_94206_g();
        double vMax = textureSprite.func_94210_h();
        uMax -= maskRight / 16.0 * (uMax - uMin);
        vMax -= maskTop / 16.0 * (vMax - vMin);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(xCoord, yCoord + 16.0, zLevel).func_187315_a(uMin, vMax).func_181675_d();
        buffer.func_181662_b(xCoord + 16.0 - maskRight, yCoord + 16.0, zLevel).func_187315_a(uMax, vMax).func_181675_d();
        buffer.func_181662_b(xCoord + 16.0 - maskRight, yCoord + maskTop, zLevel).func_187315_a(uMax, vMin).func_181675_d();
        buffer.func_181662_b(xCoord, yCoord + maskTop, zLevel).func_187315_a(uMin, vMin).func_181675_d();
        tessellator.func_78381_a();
    }
}
