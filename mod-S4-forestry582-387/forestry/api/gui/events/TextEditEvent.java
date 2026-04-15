// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui.events;

import forestry.api.gui.IGuiElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TextEditEvent extends ValueChangedEvent<String>
{
    public TextEditEvent(final IGuiElement origin, final String newValue, final String oldValue) {
        super(origin, newValue, oldValue);
    }
}
