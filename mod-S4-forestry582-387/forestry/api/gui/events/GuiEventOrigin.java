// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui.events;

import java.util.Collection;
import forestry.api.gui.IElementGroup;
import javax.annotation.Nullable;
import forestry.api.gui.IGuiElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public enum GuiEventOrigin
{
    ANY {
        @Override
        public boolean isOrigin(final IGuiElement origin, @Nullable final IGuiElement element) {
            return true;
        }
    }, 
    SELF {
        @Override
        public boolean isOrigin(final IGuiElement origin, @Nullable final IGuiElement element) {
            return element == origin;
        }
    }, 
    PARENT {
        @Override
        public boolean isOrigin(final IGuiElement origin, @Nullable final IGuiElement element) {
            return element != null && element.getParent() == origin;
        }
    }, 
    DIRECT_CHILD {
        @Override
        public boolean isOrigin(final IGuiElement origin, @Nullable final IGuiElement element) {
            if (element == null || !(element instanceof IElementGroup)) {
                return false;
            }
            final Collection<IGuiElement> elements = ((IElementGroup)element).getElements();
            return elements.contains(origin);
        }
    };
    
    public abstract boolean isOrigin(final IGuiElement p0, @Nullable final IGuiElement p1);
}
