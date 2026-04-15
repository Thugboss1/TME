// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.kitchen.craftgui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.minecraft.Window;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.gui.events.EventMouse;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.api.gui.IWidget;

public class ControlTankSlot extends ControlSlotFluid
{
    private final int tankID;
    
    public ControlTankSlot(final IWidget parent, final int x, final int y, final int i) {
        super(parent, x, y, null);
        this.tankID = i;
        this.addSelfEventHandler(EventMouse.Down.class, event -> {
            if (event.getButton() == 0) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74774_a("id", (byte)this.tankID);
                Window.get(this.getWidget()).sendClientAction("tank-click", nbt);
            }
        });
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onUpdateClient() {
        this.fluidStack = Window.get(this).getContainer().getTankInfo(this.tankID).getLiquid();
        final int height = 16 * (((this.fluidStack == null) ? 0 : this.fluidStack.amount) / 1000);
        this.itemDisplay.setCroppedZone(this.itemDisplay, new Area(0, 16 - height, 16, 16));
        super.onUpdateClient();
    }
}
