// 
// Decompiled by Procyon v0.6.0
// 

package appeng.recipes.factories.conditions;

import com.google.gson.JsonArray;
import appeng.core.features.AEFeature;
import java.util.Locale;
import appeng.core.AEConfig;
import java.util.stream.Stream;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;

public class Features implements IConditionFactory
{
    private static final String JSON_FEATURES_KEY = "features";
    
    public BooleanSupplier parse(final JsonContext jsonContext, final JsonObject jsonObject) {
        boolean result;
        if (JsonUtils.func_151202_d(jsonObject, "features")) {
            final JsonArray features = JsonUtils.func_151214_t(jsonObject, "features");
            result = Stream.of(features).allMatch(p -> AEConfig.instance().isFeatureEnabled(AEFeature.valueOf(p.getAsString().toUpperCase(Locale.ENGLISH))));
        }
        else if (JsonUtils.func_151205_a(jsonObject, "features")) {
            final String featureName = JsonUtils.func_151200_h(jsonObject, "features").toUpperCase(Locale.ENGLISH);
            final AEFeature feature = AEFeature.valueOf(featureName);
            result = AEConfig.instance().isFeatureEnabled(feature);
        }
        else {
            result = false;
        }
        return () -> result;
    }
}
