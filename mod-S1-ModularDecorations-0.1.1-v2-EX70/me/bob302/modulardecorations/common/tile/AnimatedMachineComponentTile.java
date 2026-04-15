// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.tile;

import javax.annotation.Nullable;
import me.bob302.modulardecorations.common.tile.machinecomponent.MachineComponentAnimationProvider;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;
import net.minecraft.nbt.NBTTagCompound;
import hellfirepvp.modularmachinery.common.tiles.base.MachineComponentTile;
import hellfirepvp.modularmachinery.common.tiles.base.TileColorableMachineComponent;

public abstract class AnimatedMachineComponentTile extends TileColorableMachineComponent implements MachineComponentTile
{
    protected int tickLeft;
    protected boolean active;
    
    public AnimatedMachineComponentTile() {
        this.tickLeft = 0;
        this.active = false;
    }
    
    public void readCustomNBT(final NBTTagCompound compound) {
        super.readCustomNBT(compound);
        this.tickLeft = compound.func_74762_e("ticks_left");
        this.active = compound.func_74767_n("active");
    }
    
    public void writeCustomNBT(final NBTTagCompound compound) {
        super.writeCustomNBT(compound);
        compound.func_74768_a("ticks_left", this.tickLeft);
        compound.func_74757_a("active", this.active);
    }
    
    public void removeTick() {
        --this.tickLeft;
    }
    
    public int getTicks() {
        return this.tickLeft;
    }
    
    public void setTicks(final int ticks) {
        this.tickLeft = ticks;
    }
    
    public void setActive(final boolean active) {
        this.active = active;
    }
    
    public boolean isActive() {
        return this.active;
    }
    
    @Nullable
    public MachineComponent provideComponent() {
        return new MachineComponentAnimationProvider(this, IOType.OUTPUT);
    }
}
