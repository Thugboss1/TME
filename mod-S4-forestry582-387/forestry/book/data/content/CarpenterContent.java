// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.content;

import forestry.book.gui.elements.CarpenterElement;
import forestry.api.gui.IGuiElement;
import forestry.api.gui.IGuiElementFactory;
import forestry.api.gui.IElementGroup;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.book.data.CraftingData;
import forestry.api.book.BookContent;

@SideOnly(Side.CLIENT)
public class CarpenterContent extends BookContent<CraftingData>
{
    @Nullable
    @Override
    public Class<? extends CraftingData> getDataClass() {
        return CraftingData.class;
    }
    
    @Override
    public boolean addElements(final IElementGroup page, final IGuiElementFactory factory, @Nullable final BookContent previous, @Nullable final IGuiElement previousElement, final int pageHeight) {
        if (this.data == null || (((CraftingData)this.data).stack.func_190926_b() && ((CraftingData)this.data).stacks.length == 0)) {
            return false;
        }
        if (!((CraftingData)this.data).stack.func_190926_b()) {
            page.add(new CarpenterElement(0, 0, ((CraftingData)this.data).stack));
        }
        else {
            page.add(new CarpenterElement(0, 0, ((CraftingData)this.data).stacks));
        }
        return true;
    }
}
