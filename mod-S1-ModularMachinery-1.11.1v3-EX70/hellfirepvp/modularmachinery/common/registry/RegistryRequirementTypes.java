// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.registry;

import hellfirepvp.modularmachinery.common.CommonProxy;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementDuration;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementTypeGas;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementTypeEnergy;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementTypeFluid;
import hellfirepvp.modularmachinery.common.lib.RequirementTypesMM;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementTypeItem;

public class RegistryRequirementTypes
{
    private RegistryRequirementTypes() {
    }
    
    public static void initialize() {
        RequirementTypesMM.REQUIREMENT_ITEM = register(new RequirementTypeItem(), RequirementTypesMM.KEY_REQUIREMENT_ITEM);
        RequirementTypesMM.REQUIREMENT_FLUID = register(new RequirementTypeFluid(), RequirementTypesMM.KEY_REQUIREMENT_FLUID);
        RequirementTypesMM.REQUIREMENT_ENERGY = register(new RequirementTypeEnergy(), RequirementTypesMM.KEY_REQUIREMENT_ENERGY);
        RequirementTypesMM.REQUIREMENT_GAS = register(new RequirementTypeGas(), RequirementTypesMM.KEY_REQUIREMENT_GAS);
        RequirementTypesMM.REQUIREMENT_DURATION = register(new RequirementDuration(), RequirementTypesMM.KEY_REQUIREMENT_DURATION);
    }
    
    private static <T extends RequirementType<?, ?>> T register(final T requirementType, final ResourceLocation key) {
        requirementType.setRegistryName(key);
        CommonProxy.registryPrimer.register(requirementType);
        return requirementType;
    }
}
