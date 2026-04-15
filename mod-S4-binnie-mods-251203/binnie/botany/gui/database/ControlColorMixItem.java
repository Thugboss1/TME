// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.gui.database;

import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.listbox.ControlList;
import binnie.botany.api.genetics.IColorMix;
import binnie.core.gui.controls.listbox.ControlOption;

public class ControlColorMixItem extends ControlOption<IColorMix>
{
    private final ControlColorDisplay itemWidget1;
    private final ControlColorDisplay itemWidget2;
    private final ControlColorDisplay itemWidget3;
    private final ControlColorMixSymbol addSymbol;
    private final ControlColorMixSymbol arrowSymbol;
    
    public ControlColorMixItem(final ControlList<IColorMix> controlList, final IColorMix option, final int y) {
        super(controlList, option, y);
        final IColorMix value = this.getValue();
        this.itemWidget1 = new ControlColorDisplay(this, 4, 4, value.getColorFirst());
        this.itemWidget2 = new ControlColorDisplay(this, 44, 4, value.getColorSecond());
        this.itemWidget3 = new ControlColorDisplay(this, 104, 4, value.getResult());
        this.addSymbol = new ControlColorMixSymbol(this, 24, 4, 0, value);
        this.arrowSymbol = new ControlColorMixSymbol(this, 64, 4, 1, value);
    }
}
