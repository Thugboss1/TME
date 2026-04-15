// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database;

import java.util.Locale;
import net.minecraft.item.ItemStack;
import java.util.regex.Pattern;

public class DatabaseFilterName extends DatabaseFilter
{
    public DatabaseFilterName(final Pattern pattern) {
        super(pattern);
    }
    
    @Override
    public boolean test(final ItemStack itemStack) {
        final String name = DatabaseHelper.getItemName(itemStack);
        return this.pattern.matcher(name.toLowerCase(Locale.ENGLISH)).find() || itemStack.func_190926_b();
    }
}
