// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.gui.database;

import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.ITooltip;
import binnie.botany.api.genetics.IFlowerColor;
import binnie.core.gui.controls.core.IControlValue;
import binnie.core.gui.controls.core.Control;

public class ControlColorDisplay extends Control implements IControlValue<IFlowerColor>, ITooltip
{
    private IFlowerColor value;
    
    public ControlColorDisplay(final IWidget parent, final int x, final int y, final IFlowerColor value) {
        super(parent, x, y, 16, 16);
        this.value = value;
        this.addAttribute(Attribute.MOUSE_OVER);
    }
    
    @Override
    public IFlowerColor getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final IFlowerColor value) {
        this.value = value;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        RenderUtil.drawSolidRect(this.getArea(), -1);
        RenderUtil.drawSolidRect(this.getArea().inset(1), -16777216 + this.getValue().getColor(false));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        super.getTooltip(tooltip, tooltipFlag);
        tooltip.add(this.value.getColorName());
    }
}
