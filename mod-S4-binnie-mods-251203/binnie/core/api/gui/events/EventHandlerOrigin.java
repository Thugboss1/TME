// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.api.gui.events;

import binnie.core.api.gui.IWidget;

public enum EventHandlerOrigin
{
    ANY, 
    SELF, 
    PARENT, 
    DIRECT_CHILD;
    
    public boolean isOrigin(final IWidget origin, final IWidget test) {
        switch (this) {
            case ANY: {
                return true;
            }
            case DIRECT_CHILD: {
                return test.getChildren().contains(origin);
            }
            case PARENT: {
                return test.getParent() == origin;
            }
            case SELF: {
                return test == origin;
            }
            default: {
                return false;
            }
        }
    }
}
