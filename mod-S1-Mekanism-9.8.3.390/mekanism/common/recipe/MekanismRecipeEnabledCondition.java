// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe;

import mekanism.generators.common.block.states.BlockStateGenerator;
import net.minecraftforge.fml.common.Loader;
import mekanism.common.config.MekanismConfig;
import mekanism.common.block.states.BlockStateMachine;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;

public class MekanismRecipeEnabledCondition implements IConditionFactory
{
    public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
        if (JsonUtils.func_151204_g(json, "machineType")) {
            final String machineType = JsonUtils.func_151200_h(json, "machineType");
            final BlockStateMachine.MachineType type = MekanismConfig.current().general.machinesManager.typeFromName(machineType);
            return () -> MekanismConfig.current().general.machinesManager.isEnabled(type);
        }
        if (Loader.isModLoaded("mekanismgenerators") && JsonUtils.func_151204_g(json, "generatorType")) {
            final String generatorType = JsonUtils.func_151200_h(json, "generatorType");
            final BlockStateGenerator.GeneratorType type2 = MekanismConfig.current().generators.generatorsManager.typeFromName(generatorType);
            return new BooleanSupplier() {
                @Override
                public boolean getAsBoolean() {
                    return MekanismConfig.current().generators.generatorsManager.isEnabled(type2);
                }
            };
        }
        if (JsonUtils.func_151204_g(json, "circuitOredict")) {
            return () -> MekanismConfig.current().general.controlCircuitOreDict.val();
        }
        throw new IllegalStateException("Config defined with recipe_enabled condition without a valid field defined! Valid values: \"machineType\", \"generatorType\" (when Mekanism Generators installed) and \"circuitOredict\"");
    }
}
