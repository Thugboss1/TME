// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.util;

import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import java.util.Iterator;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;

public class BookHelper
{
    public static CategoryAbstract getCategoryFromName(final Book book, final String unlocName) {
        for (final CategoryAbstract category : book.getCategoryList()) {
            if (category.name.equals(unlocName)) {
                return category;
            }
        }
        return null;
    }
    
    public static EntryAbstract getEntryFromName(final CategoryAbstract category, final String unlocName) {
        for (final EntryAbstract entry : category.entries.values()) {
            if (entry.name.equals(unlocName)) {
                return entry;
            }
        }
        return null;
    }
}
