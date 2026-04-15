// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.requirement.type;

import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonObject;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementEnergy;

public class RequirementTypeEnergy extends RequirementType<Long, RequirementEnergy>
{
    @Override
    public RequirementEnergy createRequirement(final IOType type, final JsonObject requirement) {
        if (!requirement.has("energyPerTick") || !requirement.get("energyPerTick").isJsonPrimitive() || !requirement.get("energyPerTick").getAsJsonPrimitive().isNumber()) {
            throw new JsonParseException("The ComponentType 'energy' expects an 'energyPerTick'-entry that defines the amount of energy per tick!");
        }
        final long energyPerTick = requirement.getAsJsonPrimitive("energyPerTick").getAsLong();
        return new RequirementEnergy(type, energyPerTick);
    }
}
