// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import java.util.HashMap;
import org.apache.commons.lang3.text.WordUtils;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.Locale;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import java.util.Map;

public final class ItemRegistryUtils
{
    private static final Map<String, String> modIDMap;
    
    private static void populateMap() {
        for (final Map.Entry<String, ModContainer> entry : Loader.instance().getIndexedModList().entrySet()) {
            ItemRegistryUtils.modIDMap.put(entry.getKey().toLowerCase(Locale.ROOT), entry.getValue().getName());
        }
    }
    
    public static String getMod(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return "null";
        }
        if (ItemRegistryUtils.modIDMap.isEmpty()) {
            populateMap();
        }
        final ResourceLocation itemResourceLocation = (ResourceLocation)Item.field_150901_e.func_177774_c((Object)stack.func_77973_b());
        if (itemResourceLocation == null) {
            return "null";
        }
        final String modId = itemResourceLocation.func_110624_b();
        final String lowercaseModId = modId.toLowerCase(Locale.ENGLISH);
        return ItemRegistryUtils.modIDMap.computeIfAbsent(lowercaseModId, k -> WordUtils.capitalize(modId));
    }
    
    static {
        modIDMap = new HashMap<String, String>();
    }
}
