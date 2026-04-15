// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Iterator;
import cofh.core.util.helpers.StringHelper;
import java.util.ArrayList;
import mezz.jei.api.IModRegistry;
import net.minecraft.item.ItemStack;
import java.util.Map;

public class Descriptions
{
    public static Map<ItemStack, String> descMap;
    
    private Descriptions() {
    }
    
    public static void register(final IModRegistry registry) {
        final ArrayList<String> description = new ArrayList<String>();
        for (final Map.Entry<ItemStack, String> entry : Descriptions.descMap.entrySet()) {
            final ItemStack stack = entry.getKey();
            final String loc = entry.getValue();
            description.clear();
            int i = 0;
            for (String line = "desc.thermalexpansion.jei." + loc + "." + i; StringHelper.canLocalize(line); line = "desc.thermalexpansion.jei." + loc + "." + i) {
                description.add(line);
                ++i;
            }
            registry.addDescription(stack, (String[])description.toArray(new String[description.size()]));
        }
        Descriptions.descMap.clear();
    }
    
    public static void addDescription(final ItemStack stack, final String loc) {
        if (stack.func_190926_b() || loc == null) {
            return;
        }
        Descriptions.descMap.put(stack, loc);
    }
    
    static {
        Descriptions.descMap = (Map<ItemStack, String>)new Object2ObjectOpenHashMap();
    }
}
