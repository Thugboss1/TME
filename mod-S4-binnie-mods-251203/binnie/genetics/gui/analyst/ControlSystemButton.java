// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import binnie.core.gui.geometry.Point;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import binnie.core.gui.renderer.RenderUtil;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import binnie.core.api.gui.events.Event;
import binnie.core.gui.events.EventMouse;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.api.genetics.IBreedingSystem;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.controls.core.Control;

@SideOnly(Side.CLIENT)
public class ControlSystemButton extends Control
{
    private final IBreedingSystem system;
    private final WindowAnalyst window;
    
    public ControlSystemButton(final int xPos, final int yPos, final WindowAnalyst window, final IBreedingSystem system) {
        super(window, xPos, yPos, 20, 20);
        this.system = system;
        this.window = window;
        this.addAttribute(Attribute.MOUSE_OVER);
        this.addSelfEventHandler((Class<? super Event>)EventMouse.Down.class, event -> window.setSystem(system));
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(this.system.getName());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        RenderUtil.setColour(this.system.getColour());
        final int outset = (this.window.getSystem() == this.system) ? 1 : 0;
        CraftGUI.RENDER.texture(CraftGUITexture.TAB_OUTLINE, this.getArea().outset(outset));
        if (this.window.getSystem() == this.system) {
            RenderUtil.setColour(1140850688 + this.system.getColour());
            CraftGUI.RENDER.texture(CraftGUITexture.TAB_SOLID, this.getArea().outset(outset));
        }
        RenderUtil.drawItem(new Point(2, 2), this.system.getItemStackRepresentitive());
    }
}
