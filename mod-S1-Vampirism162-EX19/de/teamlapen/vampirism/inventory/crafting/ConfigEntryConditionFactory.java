// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory.crafting;

import de.teamlapen.vampirism.config.Configs;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;

public class ConfigEntryConditionFactory implements IConditionFactory
{
    public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
        final String func_151200_h;
        final String key = func_151200_h = JsonUtils.func_151200_h(json, "key");
        switch (func_151200_h) {
            case "auto_convert_blood_bottles": {
                return () -> Configs.autoConvertGlasBottles;
            }
            default: {
                return () -> false;
            }
        }
    }
}
