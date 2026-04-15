// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IArea;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.controls.listbox.ControlList;
import binnie.core.genetics.Gene;
import binnie.core.gui.controls.listbox.ControlOption;

public class ControlGenesisOption extends ControlOption<Gene>
{
    public ControlGenesisOption(final ControlList<Gene> parent, final Gene gene, final int y) {
        super(parent, gene, y);
    }
    
    String getAlleleName() {
        return this.getValue().getAlleleName();
    }
    
    String getChromosomeName() {
        return this.getValue().getShortChromosomeName();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        super.onRenderBackground(guiWidth, guiHeight);
        RenderUtil.drawText(new Area(0, 0, 70, 22), TextJustification.MIDDLE_CENTER, this.getChromosomeName(), this.getColor());
        RenderUtil.drawText(new Area(75, 0, 80, 22), TextJustification.MIDDLE_CENTER, this.getAlleleName(), this.getColor());
        RenderUtil.drawSolidRect(new Area(70, 2, 1, 16), -16777216 + this.getColor());
    }
}
