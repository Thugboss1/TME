// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.power;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.IFluidTank;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.core.INbtWritable;
import forestry.api.core.INbtReadable;

public class TankInfo implements INbtReadable, INbtWritable
{
    @Nullable
    private FluidStack liquid;
    private float capacity;
    
    public TankInfo(final IFluidTank tank) {
        this.capacity = 0.0f;
        this.capacity = (float)tank.getCapacity();
        this.liquid = tank.getFluid();
    }
    
    public TankInfo() {
        this.capacity = 0.0f;
    }
    
    public static TankInfo[] get(final ITankMachine machine) {
        final TankInfo[] info = new TankInfo[machine.getTanks().length];
        for (int i = 0; i < info.length; ++i) {
            info[i] = new TankInfo(machine.getTanks()[i]);
        }
        return info;
    }
    
    public float getAmount() {
        return (this.liquid == null) ? 0.0f : ((float)this.liquid.amount);
    }
    
    public float getCapacity() {
        return this.capacity;
    }
    
    public boolean isEmpty() {
        return this.liquid == null;
    }
    
    public String getName() {
        return (this.liquid == null) ? "" : this.liquid.getFluid().getLocalizedName(this.liquid);
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.capacity = (float)nbt.func_74762_e("capacity");
        if (nbt.func_74764_b("liquid")) {
            this.liquid = FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("liquid"));
        }
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("capacity", (int)this.getCapacity());
        if (this.liquid == null) {
            return nbt;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        this.liquid.writeToNBT(tag);
        nbt.func_74782_a("liquid", (NBTBase)tag);
        return nbt;
    }
    
    @Nullable
    public FluidStack getLiquid() {
        return this.liquid;
    }
}
