// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;

public class ConditionFactoryOreExists implements IConditionFactory
{
    public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
        final String key = JsonUtils.func_151200_h(json, "ore");
        final boolean value = JsonUtils.func_151209_a(json, "value", true);
        return () -> ApiUtils.isExistingOreName(key) == value;
    }
}
