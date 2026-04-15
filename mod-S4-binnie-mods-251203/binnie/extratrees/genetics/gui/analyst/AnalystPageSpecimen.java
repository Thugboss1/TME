// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.gui.analyst;

import binnie.core.util.I18N;
import forestry.api.genetics.IIndividual;
import binnie.core.gui.controls.ControlIndividualDisplay;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import forestry.api.lepidopterology.IButterfly;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

public class AnalystPageSpecimen extends Control implements ITitledWidget
{
    public AnalystPageSpecimen(final IWidget parent, final IArea area, final IButterfly ind) {
        super(parent, area);
        this.setColor(3355443);
        int y = 4;
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 12;
        final int w = Math.round((this.getWidth() - 16) * ind.getSize());
        new ControlIndividualDisplay(this, (this.getWidth() - w) / 2, y + (this.getWidth() - w) / 2, w, (IIndividual)ind);
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.specimen.title");
    }
}
