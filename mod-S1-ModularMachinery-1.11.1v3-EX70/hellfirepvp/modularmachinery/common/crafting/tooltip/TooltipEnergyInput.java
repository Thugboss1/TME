// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.tooltip;

import java.util.Iterator;
import net.minecraft.client.resources.I18n;
import hellfirepvp.modularmachinery.client.util.EnergyDisplayUtil;
import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementEnergy;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;

public class TooltipEnergyInput extends RequirementTip
{
    @Nonnull
    @SideOnly(Side.CLIENT)
    @Override
    public Collection<ComponentRequirement<?, ?>> filterRequirements(final MachineRecipe recipe, final Collection<ComponentRequirement<?, ?>> requirements) {
        return requirements.stream().filter(r -> r instanceof RequirementEnergy).filter(r -> r.getActionType() == IOType.INPUT).collect((Collector<? super ComponentRequirement<?, ?>, ?, Collection<ComponentRequirement<?, ?>>>)Collectors.toList());
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    @Override
    public List<String> buildTooltip(final MachineRecipe recipe, final Collection<ComponentRequirement<?, ?>> filteredComponents) {
        long totalEnergyIn = 0L;
        for (final ComponentRequirement<?, ?> energy : filteredComponents) {
            totalEnergyIn += ((RequirementEnergy)energy).getRequiredEnergyPerTick();
        }
        final List<String> tooltip = new ArrayList<String>();
        if (totalEnergyIn > 0L) {
            final String energyType = I18n.func_135052_a(EnergyDisplayUtil.type.getUnlocalizedFormat(), new Object[0]);
            final long energyIn = EnergyDisplayUtil.type.formatEnergyForDisplay(totalEnergyIn);
            tooltip.add(I18n.func_135052_a("tooltip.machinery.energy.in", new Object[0]));
            tooltip.add(I18n.func_135052_a("tooltip.machinery.energy.in.tick", new Object[] { energyIn, energyType }));
            tooltip.add(I18n.func_135052_a("tooltip.machinery.energy.in.total", new Object[] { energyIn * recipe.getRecipeTotalTickTime(), energyType }));
        }
        return tooltip;
    }
}
