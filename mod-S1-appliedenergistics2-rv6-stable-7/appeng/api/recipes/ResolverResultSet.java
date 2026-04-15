// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.recipes;

import java.util.Arrays;
import net.minecraft.item.ItemStack;
import java.util.List;

public class ResolverResultSet
{
    public final String name;
    public final List<ItemStack> results;
    
    public ResolverResultSet(final String myName, final ItemStack... set) {
        this.results = Arrays.asList(set);
        this.name = myName;
    }
}
