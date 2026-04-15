// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book;

import forestry.core.utils.Translator;
import javax.annotation.Nullable;
import java.util.Collection;
import forestry.api.book.IBookEntryBuilder;
import java.util.LinkedHashMap;
import net.minecraft.item.ItemStack;
import forestry.api.book.IBookEntry;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.book.IBookCategory;

@SideOnly(Side.CLIENT)
public class BookCategory implements IBookCategory
{
    private final String name;
    private final Map<String, IBookEntry> entries;
    private ItemStack stack;
    
    public BookCategory(final String name) {
        this.entries = new LinkedHashMap<String, IBookEntry>();
        this.stack = ItemStack.field_190927_a;
        this.name = name;
    }
    
    @Override
    public ItemStack getStack() {
        return this.stack;
    }
    
    @Override
    public IBookCategory setStack(final ItemStack stack) {
        this.stack = stack;
        return this;
    }
    
    @Override
    public IBookCategory addEntry(final IBookEntry entry) {
        this.entries.put(entry.getName(), entry);
        return this;
    }
    
    @Override
    public IBookCategory addEntry(final String name, final ItemStack stack) {
        final BookEntryBuilder builder = new BookEntryBuilder(this, name);
        builder.setStack(stack);
        builder.addToCategory();
        return this;
    }
    
    @Override
    public IBookEntryBuilder createEntry(final String name) {
        return new BookEntryBuilder(this, name);
    }
    
    @Override
    public IBookEntryBuilder createEntry(final String name, final ItemStack stack) {
        return new BookEntryBuilder(this, name).setStack(stack);
    }
    
    @Override
    public Collection<IBookEntry> getEntries() {
        return this.entries.values();
    }
    
    @Nullable
    @Override
    public IBookEntry getEntry(final String name) {
        return this.entries.get(name);
    }
    
    @Override
    public String getLocalizedName() {
        return Translator.translateToLocal("for.gui.book.category." + this.name + ".title");
    }
    
    @Override
    public String getTooltip() {
        return "for.gui.book.category." + this.name + ".tooltip";
    }
    
    @Override
    public String getName() {
        return this.name;
    }
}
