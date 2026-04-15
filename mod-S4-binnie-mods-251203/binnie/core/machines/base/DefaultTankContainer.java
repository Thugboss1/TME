// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.base;

import net.minecraftforge.fluids.capability.IFluidHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.ResourceLocation;
import binnie.core.machines.inventory.TankSlot;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.machines.power.TankInfo;
import binnie.core.machines.power.ITankMachine;

class DefaultTankContainer implements ITankMachine
{
    public static final DefaultTankContainer INSTANCE;
    
    @Override
    public TankInfo[] getTankInfos() {
        return new TankInfo[0];
    }
    
    @Override
    public boolean isTankReadOnly(final int index) {
        return false;
    }
    
    @Override
    public boolean isLiquidValidForTank(final FluidStack liquid, final int index) {
        return false;
    }
    
    @Override
    public TankSlot addTank(final int index, final String name, final int capacity) {
        return null;
    }
    
    @Override
    public TankSlot addTank(final int index, final ResourceLocation name, final int capacity) {
        return null;
    }
    
    @Override
    public IFluidTank getTank(final int index) {
        return null;
    }
    
    @Override
    public TankSlot getTankSlot(final int index) {
        return null;
    }
    
    @Nullable
    @Override
    public IFluidHandler getHandler(@Nullable final EnumFacing from) {
        return null;
    }
    
    @Nullable
    @Override
    public IFluidHandler getHandler(final int[] targetTanks) {
        return null;
    }
    
    @Override
    public IFluidTank[] getTanks() {
        return new IFluidTank[0];
    }
    
    static {
        INSTANCE = new DefaultTankContainer();
    }
}
