// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles.base;

import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import hellfirepvp.modularmachinery.common.util.IOInventory;

public abstract class TileInventory extends TileColorableMachineComponent
{
    protected IOInventory inventory;
    
    public TileInventory() {
    }
    
    public TileInventory(final int size) {
        this.inventory = this.buildInventory(this, size);
    }
    
    public abstract IOInventory buildInventory(final TileInventory p0, final int p1);
    
    public IOInventory getInventory() {
        return this.inventory;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound compound) {
        super.readCustomNBT(compound);
        this.inventory = IOInventory.deserialize(this, compound.func_74775_l("inventory"));
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound compound) {
        super.writeCustomNBT(compound);
        compound.func_74782_a("inventory", (NBTBase)this.inventory.writeNBT());
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.inventory;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
}
