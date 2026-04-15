// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.controls;

import net.minecraft.item.ItemStack;
import forestry.api.genetics.AlleleManager;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import binnie.core.api.genetics.IBreedingSystem;
import binnie.core.Binnie;
import forestry.api.genetics.IIndividual;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.ITooltip;
import binnie.core.gui.minecraft.control.ControlItemDisplay;

public class ControlIndividualDisplay extends ControlItemDisplay implements ITooltip
{
    public ControlIndividualDisplay(final IWidget parent, final int x, final int y, final IIndividual ind) {
        this(parent, x, y, 16, ind);
    }
    
    public ControlIndividualDisplay(final IWidget parent, final int x, final int y, final int size, final IIndividual ind) {
        super(parent, x, y, size);
        final IBreedingSystem system = Binnie.GENETICS.getSystem(ind.getGenome().getSpeciesRoot());
        this.setItemStack(system.getSpeciesRoot().getMemberStack(ind, system.getDefaultType()));
        this.setTooltip();
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        final ItemStack stack = this.getItemStack();
        if (stack.func_190926_b()) {
            return;
        }
        final IIndividual ind = AlleleManager.alleleRegistry.getIndividual(stack);
        if (ind == null) {
            return;
        }
        tooltip.add(ind.getGenome().getPrimary().getAlleleName());
    }
}
