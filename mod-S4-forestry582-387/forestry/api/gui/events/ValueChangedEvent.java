// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui.events;

import forestry.api.gui.IGuiElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ValueChangedEvent<V> extends GuiElementEvent
{
    private final V newValue;
    private final V oldValue;
    
    public ValueChangedEvent(final IGuiElement origin, final V newValue, final V oldValue) {
        super(origin);
        this.newValue = newValue;
        this.oldValue = oldValue;
    }
    
    public V getNewValue() {
        return this.newValue;
    }
    
    public V getOldValue() {
        return this.oldValue;
    }
}
