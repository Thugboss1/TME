// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import java.util.LinkedHashMap;
import com.google.common.collect.HashMultimap;
import net.minecraft.item.ItemStack;
import java.util.Map;
import com.google.common.collect.Multimap;

@Deprecated
public class Farmables
{
    @Deprecated
    public static final Multimap<String, IFarmable> farmables;
    @Deprecated
    public static final Map<ItemStack, Integer> fertilizers;
    
    static {
        farmables = (Multimap)HashMultimap.create();
        fertilizers = new LinkedHashMap<ItemStack, Integer>();
    }
}
