// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.gui;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import forestry.core.utils.Translator;
import forestry.core.gui.tooltips.ToolTip;
import forestry.core.gui.widgets.WidgetManager;
import forestry.core.gui.widgets.ReservoirWidget;

public class BiogasSlot extends ReservoirWidget
{
    public BiogasSlot(final WidgetManager manager, final int xPos, final int yPos, final int slot) {
        super(manager, xPos, yPos, slot);
    }
    
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        final ToolTip toolTip = new ToolTip();
        final IFluidTank tank = this.getTank();
        if (tank != null) {
            final FluidStack fluid = tank.getFluid();
            if (fluid == null) {
                toolTip.add(Translator.translateToLocal("for.gui.empty"));
            }
            else {
                toolTip.add(fluid.getLocalizedName());
            }
        }
        return toolTip;
    }
    
    @Override
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
    }
}
