// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import mekanism.api.gas.GasTank;
import java.util.List;
import net.minecraftforge.fluids.IFluidTank;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidTankInfo;
import mekanism.common.base.ITankManager;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;

public class SideData
{
    public EnumColor color;
    public String name;
    public int[] availableSlots;
    public IOState ioState;
    
    public SideData(final String n, final EnumColor colour, final int[] slots) {
        this.name = n;
        this.color = colour;
        this.availableSlots = slots;
    }
    
    public SideData(final String n, final EnumColor colour, final IOState state) {
        this.name = n;
        this.color = colour;
        this.ioState = state;
    }
    
    public String localize() {
        return LangUtils.localize("sideData." + this.name);
    }
    
    public boolean hasSlot(final int... slots) {
        for (final int i : this.availableSlots) {
            for (final int slot : slots) {
                if (i == slot) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public FluidTankInfo[] getFluidTankInfo(final ITankManager manager) {
        final Object[] tanks = manager.getTanks();
        final List<FluidTankInfo> infos = new ArrayList<FluidTankInfo>();
        if (tanks == null) {
            return infos.toArray(new FluidTankInfo[0]);
        }
        for (final int slot : this.availableSlots) {
            if (slot <= tanks.length - 1 && tanks[slot] instanceof IFluidTank) {
                infos.add(((IFluidTank)tanks[slot]).getInfo());
            }
        }
        return infos.toArray(new FluidTankInfo[0]);
    }
    
    public GasTank getGasTank(final ITankManager manager) {
        final Object[] tanks = manager.getTanks();
        if (tanks == null || tanks.length < 1 || !(tanks[0] instanceof GasTank)) {
            return null;
        }
        return (GasTank)tanks[0];
    }
    
    public enum IOState
    {
        INPUT, 
        OUTPUT, 
        OFF;
    }
}
