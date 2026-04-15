// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.tank;

import mekanism.api.Coord4D;
import net.minecraft.util.EnumFacing;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import mekanism.common.util.FluidContainerUtils;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.multiblock.SynchronizedData;

public class SynchronizedTankData extends SynchronizedData<SynchronizedTankData>
{
    public FluidStack fluidStored;
    public FluidStack prevFluid;
    public int prevFluidStage;
    public FluidContainerUtils.ContainerEditMode editMode;
    public NonNullList<ItemStack> inventory;
    public Set<ValveData> valves;
    
    public SynchronizedTankData() {
        this.prevFluidStage = 0;
        this.editMode = FluidContainerUtils.ContainerEditMode.BOTH;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        this.valves = new HashSet<ValveData>();
    }
    
    public boolean needsRenderUpdate() {
        if ((this.fluidStored == null && this.prevFluid != null) || (this.fluidStored != null && this.prevFluid == null)) {
            return true;
        }
        if (this.fluidStored != null) {
            final int totalStage = (this.volHeight - 2) * 640;
            final int currentStage = (int)(this.fluidStored.amount / (float)(this.volume * 64000) * totalStage);
            final boolean stageChanged = currentStage != this.prevFluidStage;
            this.prevFluidStage = currentStage;
            return this.fluidStored.getFluid() != this.prevFluid.getFluid() || stageChanged;
        }
        return false;
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return this.inventory;
    }
    
    public static class ValveData
    {
        public EnumFacing side;
        public Coord4D location;
        public boolean prevActive;
        public int activeTicks;
        
        public void onTransfer() {
            this.activeTicks = 30;
        }
        
        @Override
        public int hashCode() {
            int code = 1;
            code = 31 * code + this.side.ordinal();
            code = 31 * code + this.location.hashCode();
            return code;
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof ValveData && ((ValveData)obj).side == this.side && ((ValveData)obj).location.equals(this.location);
        }
    }
}
