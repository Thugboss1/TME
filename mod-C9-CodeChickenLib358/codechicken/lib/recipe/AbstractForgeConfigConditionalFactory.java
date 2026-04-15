// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.recipe;

import net.minecraftforge.common.config.ConfigCategory;
import com.google.gson.JsonParseException;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.crafting.IConditionFactory;

public abstract class AbstractForgeConfigConditionalFactory implements IConditionFactory
{
    private Configuration config;
    
    protected AbstractForgeConfigConditionalFactory(final Configuration config) {
        this.config = config;
    }
    
    public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
        final String category = JsonUtils.func_151200_h(json, "category");
        final String key = JsonUtils.func_151200_h(json, "key");
        final boolean flip = JsonUtils.func_151209_a(json, "flip", false);
        if (!this.config.hasCategory(category)) {
            throw new JsonParseException(String.format("Category doesn't exist on config file. Category: %s, Config: %s", category, this.config.getConfigFile().getAbsolutePath()));
        }
        final ConfigCategory cat = this.config.getCategory(category);
        if (cat.containsKey(key) && cat.get(key).isBooleanValue()) {
            return () -> flip != cat.get(key).getBoolean();
        }
        throw new JsonParseException(String.format("Key doesn't exist on category or is not of a boolean type. Category: %s, Key: %s", category, key));
    }
}
