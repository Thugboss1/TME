// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.entry;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.IPage;
import java.util.List;
import net.minecraft.item.ItemStack;
import amerifrance.guideapi.api.impl.Entry;

public class EntryItemStack extends Entry
{
    public ItemStack stack;
    
    public EntryItemStack(final List<IPage> pageList, final String name, final ItemStack stack, final boolean unicode) {
        super(pageList, name, unicode);
        this.stack = stack;
    }
    
    public EntryItemStack(final List<IPage> pageList, final String name, final ItemStack stack) {
        this(pageList, name, stack, false);
    }
    
    public EntryItemStack(final String name, final boolean unicode, final ItemStack stack) {
        super(name, unicode);
        this.stack = stack;
    }
    
    public EntryItemStack(final String name, final ItemStack stack) {
        super(name);
        this.stack = stack;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawExtras(final Book book, final CategoryAbstract category, final int entryX, final int entryY, final int entryWidth, final int entryHeight, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        if (this.stack != null) {
            GuiHelper.drawScaledItemStack(this.stack, entryX + 2, entryY, 0.5f);
        }
        super.drawExtras(book, category, entryX, entryY, entryWidth, entryHeight, mouseX, mouseY, guiBase, fontRendererObj);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EntryItemStack)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final EntryItemStack that = (EntryItemStack)o;
        return (this.stack != null) ? this.stack.equals(that.stack) : (that.stack == null);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + ((this.stack != null) ? this.stack.hashCode() : 0);
        return result;
    }
}
