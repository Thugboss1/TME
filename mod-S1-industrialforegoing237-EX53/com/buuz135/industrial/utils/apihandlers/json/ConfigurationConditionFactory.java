// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.json;

import com.buuz135.industrial.config.CustomConfiguration;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;

public class ConfigurationConditionFactory implements IConditionFactory
{
    public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
        if (json.has("value") && CustomConfiguration.configValues.containsKey(json.get("value").getAsString())) {
            return () -> CustomConfiguration.configValues.get(json.get("value").getAsString());
        }
        return () -> false;
    }
}
