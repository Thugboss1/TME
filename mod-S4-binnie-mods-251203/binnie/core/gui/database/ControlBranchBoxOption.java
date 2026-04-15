// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.database;

import binnie.core.gui.controls.listbox.ControlList;
import forestry.api.genetics.IClassification;
import binnie.core.gui.controls.listbox.ControlTextOption;

class ControlBranchBoxOption extends ControlTextOption<IClassification>
{
    public ControlBranchBoxOption(final ControlList<IClassification> controlList, final IClassification option, final int y) {
        super(controlList, option, option.getName().contains(".") ? option.getScientific() : option.getName(), y);
    }
}
