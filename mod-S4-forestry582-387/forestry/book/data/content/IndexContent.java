// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.content;

import forestry.book.gui.elements.IndexElement;
import forestry.api.gui.IGuiElement;
import forestry.api.gui.IGuiElementFactory;
import forestry.api.gui.IElementGroup;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.book.data.IndexData;
import forestry.api.book.BookContent;

@SideOnly(Side.CLIENT)
public class IndexContent extends BookContent<IndexData>
{
    @Nullable
    @Override
    public Class<? extends IndexData> getDataClass() {
        return IndexData.class;
    }
    
    @Override
    public boolean addElements(final IElementGroup page, final IGuiElementFactory factory, @Nullable final BookContent previous, @Nullable final IGuiElement previousElement, final int pageHeight) {
        if (this.data == null || ((IndexData)this.data).entries.length <= 0) {
            return false;
        }
        page.add(new IndexElement(0, 0, ((IndexData)this.data).entries));
        return true;
    }
}
