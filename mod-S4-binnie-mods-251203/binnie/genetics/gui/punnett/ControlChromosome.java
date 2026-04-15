// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.punnett;

import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.resource.textures.PunnettGUITexture;
import binnie.core.gui.CraftGUI;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.ITooltip;
import forestry.api.genetics.IChromosomeType;
import binnie.core.gui.controls.core.IControlValue;
import binnie.core.gui.controls.core.Control;

public class ControlChromosome extends Control implements IControlValue<IChromosomeType>, ITooltip
{
    private IChromosomeType value;
    
    protected ControlChromosome(final IWidget parent, final int x, final int y, final IChromosomeType type) {
        super(parent, x, y, 16, 16);
        this.value = type;
        this.addAttribute(Attribute.MOUSE_OVER);
    }
    
    @Override
    public IChromosomeType getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final IChromosomeType value) {
        this.value = value;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        CraftGUI.RENDER.texture(PunnettGUITexture.CHROMOSOME, this.getArea());
        RenderUtil.setColour(16711680);
        CraftGUI.RENDER.texture(PunnettGUITexture.CHROMOSOME_OVERLAY, this.getArea());
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(this.value.getName());
    }
}
