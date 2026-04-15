// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book;

import java.util.Iterator;
import java.util.Collections;
import forestry.api.book.IBookEntry;
import javax.annotation.Nullable;
import java.util.Collection;
import java.util.HashMap;
import forestry.api.book.IBookCategory;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.book.IForesterBook;

@SideOnly(Side.CLIENT)
public class ForesterBook implements IForesterBook
{
    private final Map<String, IBookCategory> categoriesByName;
    
    public ForesterBook() {
        this.categoriesByName = new HashMap<String, IBookCategory>();
    }
    
    @Override
    public Collection<String> getCategoryNames() {
        return this.categoriesByName.keySet();
    }
    
    @Override
    public IBookCategory addCategory(final String name) {
        IBookCategory category = this.getCategory(name);
        if (category == null) {
            this.categoriesByName.put(name, category = new BookCategory(name));
        }
        return category;
    }
    
    void addCategories(final IBookCategory[] categories) {
        for (final IBookCategory category : categories) {
            this.categoriesByName.put(category.getName(), category);
        }
    }
    
    @Nullable
    @Override
    public IBookCategory getCategory(final String name) {
        return this.categoriesByName.get(name);
    }
    
    @Override
    public Collection<IBookCategory> getCategories() {
        return this.categoriesByName.values();
    }
    
    @Override
    public Collection<IBookEntry> getEntries(final String category) {
        final IBookCategory c = this.getCategory(category);
        return (Collection<IBookEntry>)((c == null) ? Collections.emptySet() : c.getEntries());
    }
    
    @Nullable
    @Override
    public IBookEntry getEntry(final String name) {
        for (final IBookCategory category : this.categoriesByName.values()) {
            for (final IBookEntry entry : category.getEntries()) {
                if (entry.getName().equalsIgnoreCase(name)) {
                    return entry;
                }
            }
        }
        return null;
    }
}
