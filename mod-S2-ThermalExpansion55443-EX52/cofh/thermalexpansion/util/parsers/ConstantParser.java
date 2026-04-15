// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers;

import net.minecraft.item.ItemStack;
import com.google.gson.JsonObject;
import java.util.Iterator;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;

public class ConstantParser extends BaseParser
{
    @Override
    public void parseArray(final JsonArray contentArray) {
        for (final JsonElement recipe : contentArray) {
            final JsonObject content = recipe.getAsJsonObject();
            if (content.has("//")) {
                continue;
            }
            final String name = content.get("name").getAsString();
            final ItemStack entry = BaseParser.parseItemStack(content.get("entry"));
            if (ConstantParser.CONSTANTS.put(name, entry) == null) {
                ++this.parseCount;
            }
            else {
                ++this.errorCount;
            }
        }
    }
}
