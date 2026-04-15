// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraft.item.Item;
import com.google.gson.JsonSyntaxException;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.ItemStack;
import com.google.gson.JsonObject;

public class JsonUtil
{
    private JsonUtil() {
    }
    
    public static ItemStack deserializeItemStack(final JsonObject object, final ItemStack fallback) {
        return deserializeItemStack(object, fallback, false);
    }
    
    public static ItemStack deserializeItemStack(final JsonObject object, final ItemStack fallback, final boolean logError) {
        if (!object.has("item")) {
            if (logError) {
                Log.error("Unsupported icon type, currently only items are supported (add 'item' key)", new Object[0]);
            }
            return fallback;
        }
        try {
            final Item item = JsonUtils.func_188180_i(object, "item");
            final int meta = JsonUtils.func_151208_a(object, "data", 0);
            final ItemStack stack = new ItemStack(item, 1, meta);
            stack.func_77982_d(net.minecraftforge.common.util.JsonUtils.readNBT(object, "nbt"));
            return stack;
        }
        catch (final JsonSyntaxException e) {
            if (logError) {
                Log.trace("Filed to parse item.", e);
            }
            return fallback;
        }
    }
}
