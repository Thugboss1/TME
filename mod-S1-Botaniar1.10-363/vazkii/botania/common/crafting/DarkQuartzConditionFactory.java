// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting;

import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;

public class DarkQuartzConditionFactory implements IConditionFactory
{
    public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
        final boolean value = JsonUtils.func_151209_a(json, "value", true);
        return () -> ConfigHandler.darkQuartzEnabled == value;
    }
}
