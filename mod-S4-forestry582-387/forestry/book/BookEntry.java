// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book;

import java.util.function.Function;
import forestry.api.book.BookContent;
import javax.annotation.Nullable;
import forestry.api.book.IBookPageFactory;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.book.IBookEntry;

@SideOnly(Side.CLIENT)
public class BookEntry implements IBookEntry
{
    private final String name;
    private final ItemStack stack;
    private final IBookPageFactory loader;
    @Nullable
    private final IBookEntry parent;
    private final IBookEntry[] subEntries;
    private final BookContent[][] content;
    private final String title;
    
    BookEntry(final String name, final ItemStack stack, final IBookPageFactory loader, final Function<IBookEntry, IBookEntry[]> subEntryFactory, final BookContent[][] content, final String title, @Nullable final IBookEntry parent) {
        this.name = name;
        this.stack = stack;
        this.loader = loader;
        this.subEntries = subEntryFactory.apply(this);
        this.content = content;
        this.title = title;
        this.parent = parent;
    }
    
    @Override
    public BookContent[][] getContent() {
        return this.content;
    }
    
    @Override
    public IBookPageFactory getPageFactory() {
        return this.loader;
    }
    
    @Override
    public ItemStack getStack() {
        return this.stack;
    }
    
    @Override
    public String getTitle() {
        return this.title;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public IBookEntry[] getSubEntries() {
        return this.subEntries;
    }
    
    @Nullable
    @Override
    public IBookEntry getParent() {
        return this.parent;
    }
}
