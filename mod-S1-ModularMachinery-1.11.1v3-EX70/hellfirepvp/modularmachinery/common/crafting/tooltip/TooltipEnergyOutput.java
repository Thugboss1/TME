// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.tooltip;

import java.util.Iterator;
import net.minecraft.client.resources.I18n;
import hellfirepvp.modularmachinery.client.util.EnergyDisplayUtil;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementEnergy;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;

public class TooltipEnergyOutput extends RequirementTip
{
    @Nonnull
    @Override
    public Collection<ComponentRequirement<?, ?>> filterRequirements(final MachineRecipe recipe, final Collection<ComponentRequirement<?, ?>> requirements) {
        return requirements.stream().filter(r -> r instanceof RequirementEnergy).filter(r -> r.getActionType() == IOType.OUTPUT).collect((Collector<? super ComponentRequirement<?, ?>, ?, Collection<ComponentRequirement<?, ?>>>)Collectors.toList());
    }
    
    @Nonnull
    @Override
    public List<String> buildTooltip(final MachineRecipe recipe, final Collection<ComponentRequirement<?, ?>> filteredComponents) {
        long totalEnergyOut = 0L;
        for (final ComponentRequirement<?, ?> energy : filteredComponents) {
            totalEnergyOut += ((RequirementEnergy)energy).getRequiredEnergyPerTick();
        }
        final List<String> tooltip = new ArrayList<String>();
        if (totalEnergyOut > 0L) {
            final String energyType = I18n.func_135052_a(EnergyDisplayUtil.type.getUnlocalizedFormat(), new Object[0]);
            final long energyIn = EnergyDisplayUtil.type.formatEnergyForDisplay(totalEnergyOut);
            tooltip.add(I18n.func_135052_a("tooltip.machinery.energy.out", new Object[0]));
            tooltip.add(I18n.func_135052_a("tooltip.machinery.energy.out.tick", new Object[] { energyIn, energyType }));
            tooltip.add(I18n.func_135052_a("tooltip.machinery.energy.out.total", new Object[] { energyIn * recipe.getRecipeTotalTickTime(), energyType }));
        }
        return tooltip;
    }
}
