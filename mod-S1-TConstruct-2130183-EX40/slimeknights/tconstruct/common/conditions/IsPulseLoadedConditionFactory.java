// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.common.conditions;

import slimeknights.tconstruct.TConstruct;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;

public class IsPulseLoadedConditionFactory implements IConditionFactory
{
    public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
        final String pulseName = JsonUtils.func_151200_h(json, "pulse_name");
        final Boolean invert = JsonUtils.func_151209_a(json, "invert", false);
        return () -> invert ? (!TConstruct.pulseManager.isPulseLoaded(pulseName)) : TConstruct.pulseManager.isPulseLoaded(pulseName);
    }
}
