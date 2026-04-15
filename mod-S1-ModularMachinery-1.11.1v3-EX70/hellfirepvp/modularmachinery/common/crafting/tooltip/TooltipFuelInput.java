// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.tooltip;

import java.util.Iterator;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementItem;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;

public class TooltipFuelInput extends RequirementTip
{
    @Nonnull
    @Override
    public Collection<ComponentRequirement<?, ?>> filterRequirements(final MachineRecipe recipe, final Collection<ComponentRequirement<?, ?>> requirements) {
        return requirements.stream().filter(c -> c instanceof RequirementItem).filter(c -> c.getActionType() == IOType.INPUT).filter(c -> ((RequirementItem)c).requirementType == RequirementItem.ItemRequirementType.FUEL).collect((Collector<? super ComponentRequirement<?, ?>, ?, Collection<ComponentRequirement<?, ?>>>)Collectors.toList());
    }
    
    @Nonnull
    @Override
    public List<String> buildTooltip(final MachineRecipe recipe, final Collection<ComponentRequirement<?, ?>> filteredComponents) {
        int totalFuelIn = 0;
        for (final ComponentRequirement<?, ?> fuel : filteredComponents) {
            totalFuelIn += ((RequirementItem)fuel).fuelBurntime;
        }
        final List<String> tooltip = new ArrayList<String>();
        if (totalFuelIn > 0) {
            tooltip.add(I18n.func_135052_a("tooltip.machinery.fuel.in", new Object[0]));
            tooltip.add(I18n.func_135052_a("tooltip.machinery.fuel.in.total", new Object[] { totalFuelIn }));
        }
        return tooltip;
    }
}
