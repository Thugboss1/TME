// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import net.minecraftforge.fluids.IFluidTank;
import binnie.core.machines.power.TankInfo;
import binnie.core.util.NBTUtil;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.ResourceLocation;
import java.util.LinkedHashMap;
import binnie.core.machines.IMachine;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.EnumFacing;
import java.util.EnumMap;
import java.util.Map;
import binnie.core.machines.power.ITankMachine;
import binnie.core.machines.MachineComponent;

public class ComponentTankContainer extends MachineComponent implements ITankMachine
{
    private static final String TANKS_KEY = "liquidTanks";
    private static final String TANK_INDEX_KEY = "index";
    private final Map<Integer, TankSlot> tanks;
    private final EnumMap<EnumFacing, IFluidHandler> handlers;
    private final IFluidHandler noFacingHandler;
    
    public ComponentTankContainer(final IMachine machine) {
        super(machine);
        this.tanks = new LinkedHashMap<Integer, TankSlot>();
        this.handlers = new EnumMap<EnumFacing, IFluidHandler>(EnumFacing.class);
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            this.handlers.put(facing, (IFluidHandler)new TankContainer(this, (Map)this.tanks, facing));
        }
        this.noFacingHandler = (IFluidHandler)new TankContainer(this, (Map)this.tanks, (EnumFacing)null);
    }
    
    @Override
    public final TankSlot addTank(final int index, final String name, final int capacity) {
        final TankSlot tank = new TankSlot(index, name, capacity);
        this.tanks.put(index, tank);
        return tank;
    }
    
    @Override
    public final TankSlot addTank(final int index, final ResourceLocation name, final int capacity) {
        final TankSlot tank = new TankSlot(index, name, capacity);
        this.tanks.put(index, tank);
        return tank;
    }
    
    private int fill(final int tankIndex, final FluidStack resource, final boolean doFill) {
        if (!this.tanks.containsKey(tankIndex)) {
            return 0;
        }
        if (!this.isLiquidValidForTank(resource, tankIndex)) {
            return 0;
        }
        final TankSlot tank = this.tanks.get(tankIndex);
        final int filled = tank.getTank().fill(resource, doFill);
        if (filled > 0) {
            this.markDirty();
        }
        return filled;
    }
    
    @Nullable
    private FluidStack drain(final int tankIndex, final int maxDrain, final boolean doDrain) {
        if (!this.tanks.containsKey(tankIndex)) {
            return null;
        }
        final TankSlot tank = this.tanks.get(tankIndex);
        final FluidStack drained = tank.getTank().drain(maxDrain, doDrain);
        if (drained != null && doDrain) {
            this.markDirty();
        }
        return drained;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        super.readFromNBT(compound);
        NBTUtil.readFromList(compound, "liquidTanks", tankNBT -> {
            final int index = tankNBT.func_74762_e("index");
            if (this.tanks.containsKey(index)) {
                final TankSlot tank = this.tanks.get(index);
                tank.readFromNBT(tankNBT);
            }
        });
    }
    
    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        compound = super.writeToNBT(compound);
        NBTUtil.writeToList(compound, "liquidTanks", this.tanks, (index, tank) -> {
            final NBTTagCompound tankNBT = new NBTTagCompound();
            tankNBT.func_74768_a("index", (int)index);
            tank.writeToNBT(tankNBT);
            return tankNBT;
        });
        return compound;
    }
    
    public boolean isTankReadOnly(final int index) {
        return this.tanks.get(index).isReadOnly();
    }
    
    public boolean isLiquidValidForTank(final FluidStack liquid, final int index) {
        final TankSlot slot = this.getTankSlot(index);
        return slot != null && slot.isValid(liquid) && !slot.isReadOnly();
    }
    
    @Override
    public TankInfo[] getTankInfos() {
        return TankInfo.get(this);
    }
    
    @Override
    public IFluidTank getTank(final int index) {
        return this.getTanks()[index];
    }
    
    @Override
    public IFluidTank[] getTanks() {
        final List<IFluidTank> tankList = new ArrayList<IFluidTank>();
        for (final TankSlot tank : this.tanks.values()) {
            tankList.add((IFluidTank)tank.getTank());
        }
        return tankList.toArray(new IFluidTank[0]);
    }
    
    @Nullable
    @Override
    public TankSlot getTankSlot(final int index) {
        return this.tanks.get(index);
    }
    
    public void markDirty() {
        this.getMachine().markDirty();
    }
    
    @Nullable
    @Override
    public IFluidHandler getHandler(@Nullable final EnumFacing from) {
        if (from == null) {
            return this.noFacingHandler;
        }
        return this.handlers.get(from);
    }
    
    @Nullable
    @Override
    public IFluidHandler getHandler(final int[] targetTanks) {
        final Map<Integer, TankSlot> tanks = new HashMap<Integer, TankSlot>();
        for (final int index : targetTanks) {
            final TankSlot tankSlot = this.tanks.get(index);
            if (tankSlot != null) {
                tanks.put(index, tankSlot);
            }
        }
        if (tanks.isEmpty()) {
            return null;
        }
        return (IFluidHandler)new TankContainer(this, (Map)tanks, (EnumFacing)null);
    }
    
    private static class TankContainer implements IFluidHandler
    {
        private final ComponentTankContainer tankContainer;
        private final Map<Integer, TankSlot> tanks;
        @Nullable
        private final EnumFacing from;
        
        private TankContainer(final ComponentTankContainer tankContainer, final Map<Integer, TankSlot> tanks, @Nullable final EnumFacing from) {
            this.tankContainer = tankContainer;
            this.tanks = tanks;
            this.from = from;
        }
        
        public final int fill(final FluidStack resource, final boolean doFill) {
            final int index = getTankIndexToFill(this.tanks, this.from, resource);
            if (this.tanks.containsKey(index)) {
                return this.tankContainer.fill(index, resource, doFill);
            }
            return 0;
        }
        
        @Nullable
        public FluidStack drain(final FluidStack resource, final boolean doDrain) {
            final int index = getTankIndexToDrain(this.tanks, this.from, null);
            if (this.tanks.containsKey(index)) {
                return this.tankContainer.drain(index, resource.amount, doDrain);
            }
            return null;
        }
        
        @Nullable
        public final FluidStack drain(final int maxDrain, final boolean doDrain) {
            final int index = getTankIndexToDrain(this.tanks, this.from, null);
            if (this.tanks.containsKey(index)) {
                return this.tankContainer.drain(index, maxDrain, doDrain);
            }
            return null;
        }
        
        public IFluidTankProperties[] getTankProperties() {
            final IFluidTankProperties[] properties = new IFluidTankProperties[this.getTanks().length];
            for (int i = 0; i < properties.length; ++i) {
                final IFluidTank tank = this.getTanks()[i];
                properties[i] = (IFluidTankProperties)new FluidTankProperties(tank.getFluid(), tank.getCapacity());
            }
            return properties;
        }
        
        private IFluidTank[] getTanks() {
            final List<IFluidTank> ltanks = new ArrayList<IFluidTank>();
            for (final TankSlot tank : this.tanks.values()) {
                ltanks.add((IFluidTank)tank.getTank());
            }
            return ltanks.toArray(new IFluidTank[0]);
        }
        
        private static int getTankIndexToFill(final Map<Integer, TankSlot> tanks, @Nullable final EnumFacing from, final FluidStack resource) {
            for (final TankSlot tank : tanks.values()) {
                if (tank.isValid(resource) && tank.canInsert(from) && (tank.getContent() == null || tank.getContent().isFluidEqual(resource))) {
                    return tank.getIndex();
                }
            }
            return -1;
        }
        
        private static int getTankIndexToDrain(final Map<Integer, TankSlot> tanks, @Nullable final EnumFacing from, @Nullable final FluidStack resource) {
            for (final TankSlot tank : tanks.values()) {
                if (tank.getContent() != null && tank.canExtract(from) && (resource == null || resource.isFluidEqual(tank.getContent()))) {
                    return tank.getIndex();
                }
            }
            return -1;
        }
    }
}
