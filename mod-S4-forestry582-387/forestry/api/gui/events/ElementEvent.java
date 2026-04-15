// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui.events;

import forestry.api.gui.IGuiElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ElementEvent extends GuiElementEvent
{
    private ElementEvent(final IGuiElement origin) {
        super(origin);
    }
    
    public static class Deletion extends ElementEvent
    {
        public Deletion(final IGuiElement origin) {
            super(origin, null);
        }
    }
    
    public static class StartMouseOver extends ElementEvent
    {
        public StartMouseOver(final IGuiElement origin) {
            super(origin, null);
        }
    }
    
    public static class EndMouseOver extends ElementEvent
    {
        public EndMouseOver(final IGuiElement origin) {
            super(origin, null);
        }
    }
    
    public static class StartDrag extends ElementEvent
    {
        private final int button;
        
        public StartDrag(final IGuiElement origin, final int button) {
            super(origin, null);
            this.button = button;
        }
        
        public int getButton() {
            return this.button;
        }
    }
    
    public static class EndDrag extends ElementEvent
    {
        public EndDrag(final IGuiElement origin) {
            super(origin, null);
        }
    }
    
    public static class GainFocus extends ElementEvent
    {
        public GainFocus(final IGuiElement origin) {
            super(origin, null);
        }
    }
    
    public static class LoseFocus extends ElementEvent
    {
        public LoseFocus(final IGuiElement origin) {
            super(origin, null);
        }
    }
}
