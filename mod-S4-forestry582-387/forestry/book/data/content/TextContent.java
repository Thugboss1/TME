// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.content;

import forestry.book.gui.elements.TextDataElement;
import forestry.api.gui.IGuiElement;
import javax.annotation.Nullable;
import forestry.api.gui.IGuiElementFactory;
import forestry.api.gui.IElementGroup;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.book.data.TextData;
import forestry.api.book.BookContent;

@SideOnly(Side.CLIENT)
public class TextContent extends BookContent<TextData>
{
    @Override
    public Class<? extends TextData> getDataClass() {
        return TextData.class;
    }
    
    @Override
    public boolean addElements(final IElementGroup page, final IGuiElementFactory factory, @Nullable final BookContent previous, @Nullable final IGuiElement previousElement, final int pageHeight) {
        if (this.data == null) {
            return false;
        }
        TextDataElement element;
        if (previousElement instanceof TextDataElement) {
            element = (TextDataElement)previousElement;
        }
        else {
            element = new TextDataElement(0, 0, page.getWidth(), 0);
            page.add(element);
        }
        element.addData((TextData)this.data);
        return true;
    }
}
