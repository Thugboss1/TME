// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.power;

import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import binnie.core.machines.inventory.TankSlot;
import net.minecraftforge.fluids.IFluidTank;
import binnie.core.machines.inventory.IValidatedTankContainer;

public interface ITankMachine extends IValidatedTankContainer
{
    TankInfo[] getTankInfos();
    
    IFluidTank[] getTanks();
    
    @Deprecated
    TankSlot addTank(final int p0, final String p1, final int p2);
    
    TankSlot addTank(final int p0, final ResourceLocation p1, final int p2);
    
    IFluidTank getTank(final int p0);
    
    @Nullable
    TankSlot getTankSlot(final int p0);
    
    @Nullable
    IFluidHandler getHandler(@Nullable final EnumFacing p0);
    
    @Nullable
    IFluidHandler getHandler(final int[] p0);
}
