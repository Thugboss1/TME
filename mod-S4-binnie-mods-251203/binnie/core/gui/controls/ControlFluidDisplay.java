// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.controls;

import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.geometry.Point;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.client.FMLClientHandler;
import binnie.core.gui.minecraft.Window;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlFluidDisplay extends Control implements ITooltip
{
    @Nullable
    private FluidStack fluidStack;
    private boolean hastooltip;
    
    public ControlFluidDisplay(final IWidget parent, final int x, final int y) {
        this(parent, x, y, 16);
    }
    
    public ControlFluidDisplay(final IWidget parent, final int x, final int y, final FluidStack stack, final boolean tooltip) {
        this(parent, x, y, 16);
        this.setFluidStack(stack);
        if (tooltip) {
            this.setTooltip();
        }
    }
    
    public ControlFluidDisplay(final IWidget parent, final int x, final int y, final int size) {
        super(parent, x, y, size, size);
        this.fluidStack = null;
        this.hastooltip = false;
    }
    
    public void setTooltip() {
        this.hastooltip = true;
        this.addAttribute(Attribute.MOUSE_OVER);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderForeground(final int guiWidth, final int guiHeight) {
        if (this.fluidStack == null) {
            return;
        }
        final IPoint relativeToWindow = this.getAbsolutePosition().sub(this.getTopParent().getPosition());
        if (relativeToWindow.xPos() > Window.get(this).getSize().xPos() + 100 || relativeToWindow.yPos() > Window.get(this).getSize().yPos() + 100) {
            return;
        }
        if (this.fluidStack != null) {
            final Fluid fluid = this.fluidStack.getFluid();
            final int hex = fluid.getColor(this.fluidStack);
            final int r = (hex & 0xFF0000) >> 16;
            final int g = (hex & 0xFF00) >> 8;
            final int b = hex & 0xFF;
            final ResourceLocation iconRL = this.fluidStack.getFluid().getStill();
            final TextureAtlasSprite icon = FMLClientHandler.instance().getClient().func_147117_R().func_110572_b(iconRL.toString());
            GlStateManager.func_179131_c(r / 255.0f, g / 255.0f, b / 255.0f, 1.0f);
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            if (this.getSize().xPos() != 16) {
                GlStateManager.func_179094_E();
                final float scale = this.getSize().xPos() / 16.0f;
                GlStateManager.func_179152_a(scale, scale, 1.0f);
                RenderUtil.drawSprite(Point.ZERO, icon);
                GlStateManager.func_179121_F();
            }
            else {
                RenderUtil.drawSprite(Point.ZERO, icon);
            }
            GlStateManager.func_179084_k();
        }
    }
    
    public void setFluidStack(@Nullable final FluidStack fluidStack) {
        this.fluidStack = fluidStack;
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        if (this.hastooltip && this.fluidStack != null) {
            tooltip.add(this.fluidStack.getLocalizedName());
        }
    }
}
