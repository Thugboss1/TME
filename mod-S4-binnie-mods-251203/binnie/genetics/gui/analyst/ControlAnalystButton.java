// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import net.minecraft.client.renderer.GlStateManager;
import binnie.core.gui.renderer.RenderUtil;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import java.util.List;
import binnie.core.api.gui.events.Event;
import binnie.core.gui.events.EventMouse;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

public class ControlAnalystButton extends Control
{
    private final ITitledWidget value;
    private final WindowAnalyst window;
    
    public ControlAnalystButton(final IWidget parent, final int x, final int y, final int width, final int height, final WindowAnalyst window, final ITitledWidget page) {
        super(parent, x, y, width, height);
        this.window = window;
        this.addAttribute(Attribute.MOUSE_OVER);
        this.value = page;
        this.addSelfEventHandler((Class<? super Event>)EventMouse.Down.class, event -> {
            final List<ITitledWidget> pages = window.getAnalystPages();
            final int currentIndex = pages.indexOf(window.getRightPage().getContent());
            int clickedIndex = pages.indexOf(this.value);
            if (window.isDatabase()) {
                if (clickedIndex != 0 && clickedIndex != currentIndex) {
                    window.setPage(window.getRightPage(), this.value);
                }
            }
            else {
                if (clickedIndex < 0) {
                    clickedIndex = 0;
                }
                if (clickedIndex < currentIndex) {
                    ++clickedIndex;
                }
                window.setPage(window.getRightPage(), null);
                window.setPage(window.getLeftPage(), null);
                window.setPage(window.getRightPage(), (IWidget)pages.get(clickedIndex));
                window.setPage(window.getLeftPage(), (IWidget)pages.get(clickedIndex - 1));
            }
        });
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(this.value.getTitle());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        final boolean active = this.value == this.window.getLeftPage().getContent() || this.value == this.window.getRightPage().getContent();
        RenderUtil.setColour((active ? -16777216 : 1140850688) + this.value.getColor());
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        CraftGUI.RENDER.texture(CraftGUITexture.TAB_SOLID, this.getArea().inset(1));
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
        RenderUtil.setColour(this.value.getColor());
        CraftGUI.RENDER.texture(CraftGUITexture.TAB_OUTLINE, this.getArea().inset(1));
        super.onRenderBackground(guiWidth, guiHeight);
    }
}
