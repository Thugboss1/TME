// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.database;

import binnie.core.gui.controls.scroll.ControlScrollableContent;
import binnie.core.gui.controls.listbox.ControlList;
import binnie.core.api.gui.IWidget;
import forestry.api.genetics.IClassification;
import binnie.core.gui.controls.listbox.ControlListBox;

class ControlBranchBox extends ControlListBox<IClassification>
{
    public ControlBranchBox(final IWidget parent, final int x, final int y, final int width, final int height) {
        super(parent, x, y, width, height, 12);
    }
    
    @Override
    public IWidget createOption(final IClassification value, final int y) {
        return new ControlBranchBoxOption(((ControlScrollableContent<ControlList<IClassification>>)this).getContent(), value, y);
    }
}
