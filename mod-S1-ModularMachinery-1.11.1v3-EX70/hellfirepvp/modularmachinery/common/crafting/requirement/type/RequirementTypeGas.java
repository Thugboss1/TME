// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.requirement.type;

import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import net.minecraftforge.fml.common.Optional;
import javax.annotation.Nonnull;
import mekanism.api.gas.Gas;
import hellfirepvp.modularmachinery.common.lib.RequirementTypesMM;
import mekanism.api.gas.GasStack;
import mekanism.api.gas.GasRegistry;
import com.google.gson.JsonParseException;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementFluid;
import com.google.gson.JsonObject;
import hellfirepvp.modularmachinery.common.machine.IOType;
import javax.annotation.Nullable;

public class RequirementTypeGas extends RequirementTypeFluid
{
    @Nullable
    @Override
    public String requiresModid() {
        return "mekanism";
    }
    
    @Override
    public RequirementFluid createRequirement(final IOType type, final JsonObject requirement) {
        return this.provideMekGasComponent(type, requirement);
    }
    
    @Nonnull
    @Optional.Method(modid = "mekanism")
    private RequirementFluid provideMekGasComponent(final IOType machineIoType, final JsonObject requirement) {
        if (!requirement.has("gas") || !requirement.get("gas").isJsonPrimitive() || !requirement.get("gas").getAsJsonPrimitive().isString()) {
            throw new JsonParseException("The ComponentType 'gas' expects an 'gas'-entry that defines the type of gas!");
        }
        if (!requirement.has("amount") || !requirement.get("amount").isJsonPrimitive() || !requirement.get("amount").getAsJsonPrimitive().isNumber()) {
            throw new JsonParseException("The ComponentType 'gas' expects an 'amount'-entry that defines the type of gas!");
        }
        final String gasName = requirement.getAsJsonPrimitive("gas").getAsString();
        int mbAmount = requirement.getAsJsonPrimitive("amount").getAsInt();
        final Gas gas = GasRegistry.getGas(gasName);
        if (gas == null) {
            throw new JsonParseException("The gas specified in the 'gas'-entry (" + gasName + ") doesn't exist!");
        }
        mbAmount = Math.max(0, mbAmount);
        final GasStack gasStack = new GasStack(gas, mbAmount);
        final RequirementFluid req = RequirementFluid.createMekanismGasRequirement(RequirementTypesMM.REQUIREMENT_GAS, machineIoType, gasStack);
        if (requirement.has("chance")) {
            if (!requirement.get("chance").isJsonPrimitive() || !requirement.getAsJsonPrimitive("chance").isNumber()) {
                throw new JsonParseException("'chance', if defined, needs to be a chance-number between 0 and 1!");
            }
            final float chance = requirement.getAsJsonPrimitive("chance").getAsFloat();
            if (chance >= 0.0f && chance <= 1.0f) {
                req.setChance(chance);
            }
        }
        return req;
    }
}
