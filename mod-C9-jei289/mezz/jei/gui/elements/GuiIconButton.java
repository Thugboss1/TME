// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.elements;

import mezz.jei.gui.TooltipRenderer;
import java.util.ArrayList;
import mezz.jei.gui.GuiHelper;
import mezz.jei.Internal;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.awt.Rectangle;
import mezz.jei.api.gui.IDrawable;
import java.util.function.Supplier;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.gui.GuiButton;

public class GuiIconButton extends GuiButton
{
    private final Consumer<List<String>> tooltipCallback;
    private final Supplier<IDrawable> iconSupplier;
    private final IMouseClickedButtonCallback mouseClickCallback;
    
    public GuiIconButton(final int buttonId, final IDrawable icon, final IMouseClickedButtonCallback mouseClickCallback) {
        this(buttonId, tooltip -> {}, () -> icon, mouseClickCallback);
    }
    
    public GuiIconButton(final int buttonId, final Consumer<List<String>> tooltipCallback, final Supplier<IDrawable> iconSupplier, final IMouseClickedButtonCallback mouseClickCallback) {
        super(buttonId, 0, 0, 0, 0, "");
        this.tooltipCallback = tooltipCallback;
        this.iconSupplier = iconSupplier;
        this.mouseClickCallback = mouseClickCallback;
    }
    
    public void updateBounds(final Rectangle area) {
        this.field_146128_h = area.x;
        this.field_146129_i = area.y;
        this.field_146120_f = area.width;
        this.field_146121_g = area.height;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final int i = this.func_146114_a(this.field_146123_n);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            final GuiHelper guiHelper = Internal.getHelpers().getGuiHelper();
            final DrawableNineSliceTexture texture = guiHelper.getButtonForState(i);
            texture.draw(mc, this.field_146128_h, this.field_146129_i, this.field_146120_f, this.field_146121_g);
            this.func_146119_b(mc, mouseX, mouseY);
            int color = 14737632;
            if (!this.field_146124_l) {
                color = 10526880;
            }
            else if (this.field_146123_n) {
                color = 16777120;
            }
            color |= 0xFF000000;
            final float red = (color >> 16 & 0xFF) / 255.0f;
            final float blue = (color >> 8 & 0xFF) / 255.0f;
            final float green = (color & 0xFF) / 255.0f;
            final float alpha = (color >> 24 & 0xFF) / 255.0f;
            GlStateManager.func_179131_c(red, blue, green, alpha);
            final IDrawable icon = this.iconSupplier.get();
            final double xOffset = this.field_146128_h + (this.field_146120_f - icon.getWidth()) / 2.0;
            final double yOffset = this.field_146129_i + (this.field_146121_g - icon.getHeight()) / 2.0;
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(xOffset, yOffset, 0.0);
            icon.draw(mc);
            GlStateManager.func_179121_F();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    public void drawTooltips(final Minecraft minecraft, final int mouseX, final int mouseY) {
        if (this.func_146115_a()) {
            final List<String> tooltip = new ArrayList<String>();
            this.tooltipCallback.accept(tooltip);
            TooltipRenderer.drawHoveringText(minecraft, tooltip, mouseX, mouseY, 150);
        }
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        if (super.func_146116_c(mc, mouseX, mouseY) && this.mouseClickCallback.mousePressed(mc, mouseX, mouseY)) {
            this.func_146113_a(mc.func_147118_V());
            return true;
        }
        return false;
    }
}
