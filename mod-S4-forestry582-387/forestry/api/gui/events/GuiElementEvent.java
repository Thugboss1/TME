// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui.events;

import forestry.api.gui.IGuiElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class GuiElementEvent
{
    private final IGuiElement origin;
    
    public GuiElementEvent(final IGuiElement origin) {
        this.origin = origin;
    }
    
    public final IGuiElement getOrigin() {
        return this.origin;
    }
    
    public final boolean isOrigin(final IGuiElement element) {
        return this.origin == element;
    }
}
