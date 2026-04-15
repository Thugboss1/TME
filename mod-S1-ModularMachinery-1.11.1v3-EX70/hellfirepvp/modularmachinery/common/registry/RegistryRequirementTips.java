// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.registry;

import hellfirepvp.modularmachinery.common.CommonProxy;
import hellfirepvp.modularmachinery.common.crafting.tooltip.RequirementTip;
import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.crafting.tooltip.TooltipFuelInput;
import hellfirepvp.modularmachinery.common.crafting.tooltip.TooltipEnergyOutput;
import hellfirepvp.modularmachinery.common.lib.RequirementTipsMM;
import hellfirepvp.modularmachinery.common.crafting.tooltip.TooltipEnergyInput;

public class RegistryRequirementTips
{
    private RegistryRequirementTips() {
    }
    
    public static void initialize() {
        RequirementTipsMM.TIP_ENERGY_INPUT = register(new TooltipEnergyInput(), RequirementTipsMM.TIP_ENERGY_INPUT_NAME);
        RequirementTipsMM.TIP_ENERGY_OUTPUT = register(new TooltipEnergyOutput(), RequirementTipsMM.TIP_ENERGY_OUTPUT_NAME);
        RequirementTipsMM.TIP_FUEL_INPUT = register(new TooltipFuelInput(), RequirementTipsMM.TIP_FUEL_INPUT_NAME);
    }
    
    private static <T extends RequirementTip> T register(final T requirementTip, final ResourceLocation name) {
        requirementTip.setRegistryName(name);
        CommonProxy.registryPrimer.register(requirementTip);
        return requirementTip;
    }
}
