// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.brewery.window;

import binnie.core.util.I18N;
import binnie.extratrees.machines.brewery.recipes.BreweryRecipeManager;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.machines.inventory.TankValidator;

public class TankValidatorFermentInput extends TankValidator
{
    @Override
    public boolean isValid(final FluidStack itemStack) {
        return BreweryRecipeManager.isValidInputLiquid(itemStack);
    }
    
    @Override
    public String getTooltip() {
        return I18N.localise("extratrees.machine.brewery.tooltips.tank.fermentable");
    }
}
