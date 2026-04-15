// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.incubator;

import binnie.core.Mods;
import forestry.api.apiculture.IBee;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.BeeManager;
import binnie.core.machines.MachineUtil;
import net.minecraftforge.fluids.FluidStack;
import binnie.genetics.item.GeneticLiquid;
import net.minecraft.item.ItemStack;

public class IncubatorRecipeLarvae extends IncubatorRecipe
{
    public IncubatorRecipeLarvae(final ItemStack beeLarvaeWildcard) {
        super(beeLarvaeWildcard, GeneticLiquid.GrowthMedium.get(50), null, 1.0f, 0.05f);
    }
    
    public ItemStack getOutputStack(final MachineUtil machine) {
        final ItemStack larvae = machine.getStack(3);
        final IBee bee = BeeManager.beeRoot.getMember(larvae);
        if (bee == null) {
            return ItemStack.field_190927_a;
        }
        return BeeManager.beeRoot.getMemberStack((IIndividual)bee, (ISpeciesType)EnumBeeType.DRONE);
    }
    
    @Override
    public ItemStack getExpectedOutput() {
        return Mods.Forestry.stack("bee_drone_ge", 1, 32767);
    }
}
