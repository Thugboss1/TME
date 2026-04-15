// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.variables;

import net.minecraftforge.fml.common.eventhandler.Event;
import com.zeitheron.hammercore.utils.base.EvtBus;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;

public interface IVariable<T>
{
    T get();
    
    void set(final T p0);
    
    NBTTagCompound writeToNBT(final NBTTagCompound p0);
    
    void readFromNBT(final NBTTagCompound p0);
    
    boolean hasChanged();
    
    void setNotChanged();
    
    ResourceLocation getId();
    
    default NetworkDirection direction() {
        return NetworkDirection.SERVER_TO_CLIENT;
    }
    
    default void notifyUpdate(final Side side) {
        EvtBus.postSafe(MinecraftForge.EVENT_BUS, (Event)new VariableRefreshEvent((Class<IVariable<Object>>)this.getClass(), (IVariable<Object>)this, side));
    }
}
