// 
// Decompiled by Procyon v0.6.0
// 

package appeng.recipes.factories.conditions;

import appeng.core.Api;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;

public class MaterialExists implements IConditionFactory
{
    private static final String JSON_MATERIAL_KEY = "material";
    
    public BooleanSupplier parse(final JsonContext jsonContext, final JsonObject jsonObject) {
        boolean result;
        if (JsonUtils.func_151205_a(jsonObject, "material")) {
            final String material = JsonUtils.func_151200_h(jsonObject, "material");
            final Object item = Api.INSTANCE.registries().recipes().resolveItem("appliedenergistics2", material);
            result = (item != null);
        }
        else {
            result = false;
        }
        return () -> result;
    }
}
