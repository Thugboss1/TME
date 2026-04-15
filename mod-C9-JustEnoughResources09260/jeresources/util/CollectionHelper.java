// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.item.ItemStack;

public class CollectionHelper
{
    public static List<ItemStack> create(final ItemStack... itemStacks) {
        return new ArrayList<ItemStack>(Arrays.asList(itemStacks));
    }
    
    public static List<String> create(final String... strings) {
        return new ArrayList<String>(Arrays.asList(strings));
    }
}
