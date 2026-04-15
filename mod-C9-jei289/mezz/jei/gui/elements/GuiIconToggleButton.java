// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.elements;

import java.util.List;
import mezz.jei.gui.TooltipRenderer;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import java.awt.Rectangle;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.client.config.HoverChecker;
import mezz.jei.api.gui.IDrawable;

public abstract class GuiIconToggleButton
{
    private final IDrawable offIcon;
    private final IDrawable onIcon;
    private final GuiIconButton button;
    private final HoverChecker hoverChecker;
    
    public GuiIconToggleButton(final IDrawable offIcon, final IDrawable onIcon) {
        this.offIcon = offIcon;
        this.onIcon = onIcon;
        this.button = new GuiIconButton(2, new DrawableBlank(0, 0), (mc, x, y) -> true);
        this.hoverChecker = new HoverChecker((GuiButton)this.button, 0);
    }
    
    public void updateBounds(final Rectangle area) {
        this.button.field_146120_f = area.width;
        this.button.field_146121_g = area.height;
        this.button.field_146128_h = area.x;
        this.button.field_146129_i = area.y;
    }
    
    public void draw(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.button.func_191745_a(minecraft, mouseX, mouseY, partialTicks);
        final IDrawable icon = this.isIconToggledOn() ? this.onIcon : this.offIcon;
        icon.draw(minecraft, this.button.field_146128_h + 2, this.button.field_146129_i + 2);
    }
    
    public final boolean isMouseOver(final int mouseX, final int mouseY) {
        return this.hoverChecker.checkHover(mouseX, mouseY);
    }
    
    public final boolean handleMouseClick(final int mouseX, final int mouseY) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        return this.button.func_146116_c(minecraft, mouseX, mouseY) && this.onMouseClicked(mouseX, mouseY);
    }
    
    public final void drawTooltips(final Minecraft minecraft, final int mouseX, final int mouseY) {
        if (this.isMouseOver(mouseX, mouseY)) {
            final List<String> tooltip = new ArrayList<String>();
            this.getTooltips(tooltip);
            TooltipRenderer.drawHoveringText(minecraft, tooltip, mouseX, mouseY, 150);
        }
    }
    
    protected abstract void getTooltips(final List<String> p0);
    
    protected abstract boolean isIconToggledOn();
    
    protected abstract boolean onMouseClicked(final int p0, final int p1);
}
