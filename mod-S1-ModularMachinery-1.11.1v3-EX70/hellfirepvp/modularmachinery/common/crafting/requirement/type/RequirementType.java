// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.requirement.type;

import javax.annotation.Nullable;
import com.google.gson.JsonObject;
import hellfirepvp.modularmachinery.common.machine.IOType;
import net.minecraftforge.registries.IForgeRegistryEntry;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;

public abstract class RequirementType<T, V extends ComponentRequirement<T, ? extends RequirementType<T, V>>> extends IForgeRegistryEntry.Impl<RequirementType<?, ?>>
{
    public abstract ComponentRequirement<T, ? extends RequirementType<T, V>> createRequirement(final IOType p0, final JsonObject p1);
    
    @Nullable
    public String requiresModid() {
        return null;
    }
}
