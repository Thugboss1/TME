// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data.content;

import slimeknights.mantle.client.gui.book.element.ElementText;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.book.data.element.TextData;
import slimeknights.mantle.client.gui.book.element.BookElement;
import java.util.ArrayList;
import slimeknights.mantle.client.book.data.BookData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ContentError extends PageContent
{
    private String errorStage;
    private Exception exception;
    
    public ContentError(final String errorStage) {
        this.errorStage = errorStage;
    }
    
    public ContentError(final String errorStage, final Exception e) {
        this(errorStage);
        this.exception = e;
    }
    
    @Override
    public void build(final BookData book, final ArrayList<BookElement> list, final boolean rightSide) {
        this.addTitle(list, "Error");
        StackTraceElement[] stackTrace = null;
        if (this.exception != null) {
            stackTrace = this.exception.getStackTrace();
        }
        final TextData[] text = new TextData[1 + ((this.exception != null) ? 2 : 0) + ((stackTrace != null) ? (1 + Math.min(stackTrace.length * 2, 8)) : 0)];
        text[0] = new TextData(this.errorStage);
        text[0].color = "dark_red";
        text[0].underlined = true;
        text[0].paragraph = true;
        if (this.exception != null) {
            text[1] = new TextData("The following error has occured:");
            text[1].color = "dark_red";
            text[1].paragraph = true;
            text[2] = new TextData((this.exception.getMessage() != null) ? this.exception.getMessage() : this.exception.getClass().getSimpleName());
            text[2].color = "dark_red";
            text[2].paragraph = true;
        }
        text[3] = TextData.LINEBREAK;
        if (stackTrace != null) {
            for (int i = 0; i < stackTrace.length && 5 + i * 2 < text.length; ++i) {
                text[4 + i * 2] = new TextData(stackTrace[i].toString());
                final StringBuilder sb = new StringBuilder();
                final TextData textData = text[4 + i * 2];
                textData.text = sb.append(textData.text).append("\n").toString();
                text[4 + i * 2].color = "dark_red";
                text[5 + i * 2] = TextData.LINEBREAK;
            }
        }
        list.add(new ElementText(0, 16, GuiBook.PAGE_WIDTH, GuiBook.PAGE_HEIGHT - 16, text));
    }
}
