// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.action.protocol;

import slimeknights.mantle.client.gui.book.GuiBook;

public abstract class ActionProtocol
{
    public final String protocol;
    
    public ActionProtocol(final String protocol) {
        this.protocol = protocol;
    }
    
    public abstract void processCommand(final GuiBook p0, final String p1);
}
