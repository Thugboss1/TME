// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.action.protocol;

import slimeknights.mantle.client.gui.book.GuiBook;

public class ProtocolGoToPage extends ActionProtocol
{
    public static final String GO_TO = "go-to-page";
    public static final String GO_TO_RTN = "go-to-page-rtn";
    private final boolean returner;
    
    public ProtocolGoToPage() {
        this(false, "go-to-page");
    }
    
    public ProtocolGoToPage(final boolean returner, final String string) {
        super(string);
        this.returner = returner;
    }
    
    @Override
    public void processCommand(final GuiBook book, final String param) {
        final int pageNum = book.book.findPageNumber(param);
        if (pageNum >= 0) {
            book.openPage(pageNum, this.returner);
        }
    }
}
