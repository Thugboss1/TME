// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.fluids;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import java.util.List;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import net.minecraftforge.fluids.capability.IFluidHandler;

public interface ITankManager extends IFluidHandler
{
    void containerAdded(final Container p0, final IContainerListener p1);
    
    void sendTankUpdate(final Container p0, final List<IContainerListener> p1);
    
    void containerRemoved(final Container p0);
    
    IFluidTank getTank(final int p0);
    
    boolean canFillFluidType(final FluidStack p0);
    
    boolean canDrainFluidType(final FluidStack p0);
    
    @SideOnly(Side.CLIENT)
    void processTankUpdate(final int p0, @Nullable final FluidStack p1);
}
