// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft.control;

import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.machines.power.PowerSystem;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlPowerSystem extends Control implements ITooltip
{
    private final PowerSystem system;
    
    public ControlPowerSystem(final IWidget parent, final int x, final int y, final PowerSystem system) {
        super(parent, x, y, 16, 16);
        this.addAttribute(Attribute.MOUSE_OVER);
        this.system = system;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        CraftGUI.RENDER.texture(CraftGUITexture.POWER_BUTTON, this.getArea());
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.setType(Tooltip.Type.POWER);
        tooltip.add("Power Supply");
        tooltip.add("Powered by " + this.system.getUnitName());
        tooltip.setMaxWidth(200);
    }
}
