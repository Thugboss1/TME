// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database;

import java.util.LinkedList;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.Comparator;

public class DatabaseHelper
{
    public static boolean ascending;
    public static final Comparator<DatabaseItem> SORT_BY_NAME;
    
    public static String getItemName(final ItemStack itemStack) {
        try {
            String name = itemStack.func_82833_r();
            if (name == null || name.isEmpty()) {
                name = itemStack.func_77973_b().func_77667_c(itemStack);
            }
            return (name == null) ? "Null" : name;
        }
        catch (final Exception errA) {
            try {
                final String name2 = itemStack.func_77977_a();
                return (name2 == null) ? "Null" : name2;
            }
            catch (final Exception errB) {
                return "Exception";
            }
        }
    }
    
    public static void update(final String searchText, final List<DatabaseItem> items, final ArrayList<DatabaseItem> sorted) {
        sorted.clear();
        sorted.ensureCapacity(items.size());
        Pattern pattern;
        try {
            pattern = Pattern.compile(searchText.toLowerCase(Locale.ENGLISH), 2);
        }
        catch (final Throwable ignore) {
            try {
                pattern = Pattern.compile(Pattern.quote(searchText.toLowerCase(Locale.ENGLISH)), 2);
            }
            catch (final Throwable e) {
                return;
            }
        }
        final List<Predicate<ItemStack>> filters = getFilters(pattern, searchText);
        for (final DatabaseItem databaseItem : items) {
            final ItemStack item = databaseItem.itemStack;
            final String name = getItemName(item);
            for (final Predicate<ItemStack> filter : filters) {
                if (filter.test(item)) {
                    sorted.add(databaseItem);
                    break;
                }
            }
        }
        sorted.sort(DatabaseHelper.SORT_BY_NAME);
    }
    
    private static List<Predicate<ItemStack>> getFilters(final Pattern pattern, final String searchText) {
        final List<Predicate<ItemStack>> filters = new LinkedList<Predicate<ItemStack>>();
        filters.add(new DatabaseFilterName(pattern));
        filters.add(new DatabaseFilterToolTip(pattern));
        return filters;
    }
    
    static {
        SORT_BY_NAME = ((firstStack, secondStack) -> {
            if (firstStack.itemStack.func_190926_b() && !secondStack.itemStack.func_190926_b()) {
                return 1;
            }
            else if (!firstStack.itemStack.func_190926_b() && secondStack.itemStack.func_190926_b()) {
                return -1;
            }
            else if (DatabaseHelper.ascending) {
                return getItemName(firstStack.itemStack).compareToIgnoreCase(getItemName(secondStack.itemStack));
            }
            else {
                return getItemName(secondStack.itemStack).compareToIgnoreCase(getItemName(firstStack.itemStack));
            }
        });
    }
}
