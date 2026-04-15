// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.lumbermill.window;

import binnie.core.util.I18N;
import binnie.extratrees.machines.lumbermill.recipes.LumbermillRecipeManager;
import net.minecraft.item.ItemStack;
import binnie.core.machines.ManagerMachine;
import net.minecraft.world.World;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorLog extends SlotValidator
{
    private final World world;
    
    public SlotValidatorLog(final World world) {
        super(ManagerMachine.getSpriteBlock());
        this.world = world;
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack) {
        final ItemStack plank = LumbermillRecipeManager.getPlankProduct(itemStack, this.world);
        return !plank.func_190926_b();
    }
    
    @Override
    public String getTooltip() {
        return I18N.localise("extratrees.machine.lumbermill.tooltips.logs");
    }
}
