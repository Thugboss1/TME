// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.recipe;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;

public class OreExistsConditionalFactory implements IConditionFactory
{
    public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
        final String ore = JsonUtils.func_151200_h(json, "ore");
        return () -> OreDictionary.doesOreNameExist(ore);
    }
}
