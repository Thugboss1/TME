// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.requirement.type;

import com.google.gson.JsonObject;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;

public class RequirementDuration extends RequirementType<Object, ComponentRequirement<Object, RequirementDuration>>
{
    @Override
    public ComponentRequirement<Object, ? extends RequirementType<Object, ComponentRequirement<Object, RequirementDuration>>> createRequirement(final IOType type, final JsonObject jsonObject) {
        throw new UnsupportedOperationException("Cannot instantiate requirement for duration!");
    }
}
