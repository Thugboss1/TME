// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.fluids;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import java.util.List;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import net.minecraftforge.fluids.capability.templates.EmptyFluidHandler;

public class FakeTankManager extends EmptyFluidHandler implements ITankManager
{
    public static final FakeTankManager instance;
    
    private FakeTankManager() {
    }
    
    public void containerAdded(final Container container, final IContainerListener player) {
    }
    
    public void sendTankUpdate(final Container container, final List<IContainerListener> crafters) {
    }
    
    public void containerRemoved(final Container container) {
    }
    
    public IFluidTank getTank(final int tankIndex) {
        return (IFluidTank)EmptyFluidHandler.INSTANCE;
    }
    
    public boolean canFillFluidType(final FluidStack fluidStack) {
        return false;
    }
    
    public boolean canDrainFluidType(final FluidStack fluidStack) {
        return false;
    }
    
    public void processTankUpdate(final int tankIndex, @Nullable final FluidStack contents) {
    }
    
    static {
        instance = new FakeTankManager();
    }
}
