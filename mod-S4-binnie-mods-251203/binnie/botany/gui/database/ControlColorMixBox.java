// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.gui.database;

import binnie.core.gui.controls.scroll.ControlScrollableContent;
import binnie.core.gui.controls.listbox.ControlList;
import binnie.core.api.gui.IWidget;
import binnie.botany.api.genetics.IColorMix;
import binnie.core.gui.controls.listbox.ControlListBox;

public class ControlColorMixBox extends ControlListBox<IColorMix>
{
    private int index;
    private final Type type;
    
    public ControlColorMixBox(final IWidget parent, final int x, final int y, final int width, final int height, final Type type) {
        super(parent, x, y, width, height, 12);
        this.type = type;
    }
    
    @Override
    public IWidget createOption(final IColorMix value, final int y) {
        return new ControlColorMixItem(((ControlScrollableContent<ControlList<IColorMix>>)this).getContent(), value, y);
    }
    
    enum Type
    {
        RESULTANT, 
        FURTHER;
    }
}
