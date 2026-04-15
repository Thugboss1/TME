// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.crafting.condition;

import cpw.mods.ironchest.common.config.Config;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;

public class IsConfigOptionEnabledConditionFactory implements IConditionFactory
{
    public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
        final String func_151219_a;
        final String configSetting = func_151219_a = JsonUtils.func_151219_a(json, "config_setting", "");
        switch (func_151219_a) {
            case "enableShulkerBoxRecipes": {
                return () -> Config.enableShulkerBoxRecipes;
            }
            default: {
                throw new RuntimeException(String.format("Invalid config setting: %s", configSetting));
            }
        }
    }
}
