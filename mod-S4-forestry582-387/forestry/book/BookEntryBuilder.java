// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book;

import javax.annotation.Nullable;
import forestry.api.book.IBookEntry;
import java.util.LinkedList;
import forestry.book.pages.JsonPageFactory;
import forestry.api.book.BookContent;
import java.util.List;
import forestry.api.book.IBookPageFactory;
import net.minecraft.item.ItemStack;
import forestry.api.book.IBookCategory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.book.IBookEntryBuilder;

@SideOnly(Side.CLIENT)
public class BookEntryBuilder implements IBookEntryBuilder
{
    private final String name;
    private final IBookCategory category;
    private ItemStack stack;
    private IBookPageFactory loader;
    private List<IBookEntryBuilder> subEntries;
    private String title;
    private BookContent[][] content;
    
    BookEntryBuilder(final IBookCategory category, final String name) {
        this.stack = ItemStack.field_190927_a;
        this.loader = JsonPageFactory.INSTANCE;
        this.subEntries = new LinkedList<IBookEntryBuilder>();
        this.title = "missing.title";
        this.content = new BookContent[0][0];
        this.category = category;
        this.name = name;
    }
    
    @Override
    public BookEntryBuilder setStack(final ItemStack stack) {
        this.stack = stack;
        return this;
    }
    
    @Override
    public BookEntryBuilder setLoader(final IBookPageFactory loader) {
        this.loader = loader;
        return this;
    }
    
    @Override
    public BookEntryBuilder createSubEntry(final String name, final ItemStack stack) {
        final BookEntryBuilder builder = new BookEntryBuilder(this.category, name).setStack(stack);
        this.subEntries.add(builder);
        return builder;
    }
    
    @Override
    public IBookEntryBuilder setContent(final BookContent[][] content) {
        this.content = content;
        return this;
    }
    
    @Override
    public IBookEntryBuilder setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public IBookEntry build(@Nullable final IBookEntry parent) {
        return new BookEntry(this.name, this.stack, this.loader, entry -> this.subEntries.stream().map(builder -> builder.build(entry)).toArray(IBookEntry[]::new), this.content, this.title, parent);
    }
    
    @Override
    public IBookEntry build() {
        return this.build(null);
    }
    
    @Override
    public IBookCategory addToCategory() {
        this.category.addEntry(this.build());
        return this.category;
    }
}
