// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database;

import java.util.regex.Pattern;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;

public abstract class DatabaseFilter implements Predicate<ItemStack>
{
    protected final Pattern pattern;
    
    protected DatabaseFilter(final Pattern pattern) {
        this.pattern = pattern;
    }
}
