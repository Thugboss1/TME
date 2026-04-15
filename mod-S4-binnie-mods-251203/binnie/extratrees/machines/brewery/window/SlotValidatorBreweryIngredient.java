// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.brewery.window;

import binnie.core.util.I18N;
import binnie.extratrees.machines.brewery.recipes.BreweryRecipeManager;
import net.minecraft.item.ItemStack;
import binnie.core.machines.ManagerMachine;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorBreweryIngredient extends SlotValidator
{
    public SlotValidatorBreweryIngredient() {
        super(ManagerMachine.getSpriteBlock());
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack) {
        return BreweryRecipeManager.isValidIngredient(itemStack);
    }
    
    @Override
    public String getTooltip() {
        return I18N.localise("extratrees.machine.brewery.tooltips.slot.ingredient");
    }
}
