// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui.events;

import java.util.Iterator;
import forestry.api.gui.IElementGroup;
import forestry.api.gui.IGuiElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public enum GuiEventDestination
{
    SINGLE {
        @Override
        public void sendEvent(final IGuiElement element, final GuiElementEvent event) {
            element.receiveEvent(event);
        }
    }, 
    ORIGIN {
        @Override
        public void sendEvent(final IGuiElement element, final GuiElementEvent event) {
            event.getOrigin().receiveEvent(event);
        }
    }, 
    CHILDREN {
        @Override
        public void sendEvent(final IGuiElement element, final GuiElementEvent event) {
            if (!(element instanceof IElementGroup)) {
                return;
            }
            for (final IGuiElement child : ((IElementGroup)element).getElements()) {
                child.receiveEvent(event);
            }
        }
    }, 
    PARENT {
        @Override
        public void sendEvent(final IGuiElement element, final GuiElementEvent event) {
            final IGuiElement parent = element.getParent();
            if (parent == null) {
                return;
            }
            parent.receiveEvent(event);
        }
    }, 
    SIBLINGS {
        @Override
        public void sendEvent(final IGuiElement element, final GuiElementEvent event) {
            final IGuiElement parent = element.getParent();
            if (parent == null) {
                return;
            }
            parent.postEvent(event, GuiEventDestination$5.CHILDREN);
        }
    }, 
    ALL {
        @Override
        public void sendEvent(final IGuiElement element, final GuiElementEvent event) {
            element.receiveEvent(event);
            if (!(element instanceof IElementGroup)) {
                return;
            }
            for (final IGuiElement child : ((IElementGroup)element).getElements()) {
                child.postEvent(event, GuiEventDestination$6.ALL);
            }
        }
    };
    
    public abstract void sendEvent(final IGuiElement p0, final GuiElementEvent p1);
}
