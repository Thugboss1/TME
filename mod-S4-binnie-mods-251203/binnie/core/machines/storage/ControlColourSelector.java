// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.storage;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.renderer.RenderUtil;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.EnumColor;
import binnie.core.gui.controls.core.IControlValue;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

class ControlColourSelector extends Control implements ITooltip, IControlValue<EnumColor>
{
    private EnumColor value;
    
    public ControlColourSelector(final IWidget parent, final int x, final int y, final int w, final int h, final EnumColor value) {
        super(parent, x, y, w, h);
        this.setValue(value);
        this.addAttribute(Attribute.MOUSE_OVER);
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(this.value.toString());
    }
    
    @Override
    public EnumColor getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final EnumColor value) {
        this.value = value;
        this.setColor(this.getValue().getColor());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        super.onRenderBackground(guiWidth, guiHeight);
        RenderUtil.drawGradientRect(this.getArea(), -16777216 + this.value.getColor(), -16777216 + this.value.getColor());
    }
}
