// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.common.capabilities.Capability;

public final class Capabilities$
{
    public static final Capabilities$ MODULE$;
    private Capability<IFluidHandler> CAP_FLUID_HANDLER;
    private Capability<IFluidHandlerItem> CAP_FLUID_HANDLER_ITEM;
    private Capability<IItemHandler> CAP_ITEM_HANDLER;
    
    static {
        new Capabilities$();
    }
    
    public Capability<IFluidHandler> CAP_FLUID_HANDLER() {
        return this.CAP_FLUID_HANDLER;
    }
    
    @CapabilityInject(IFluidHandler.class)
    public void CAP_FLUID_HANDLER_$eq(final Capability<IFluidHandler> x$1) {
        this.CAP_FLUID_HANDLER = x$1;
    }
    
    public Capability<IFluidHandlerItem> CAP_FLUID_HANDLER_ITEM() {
        return this.CAP_FLUID_HANDLER_ITEM;
    }
    
    @CapabilityInject(IFluidHandlerItem.class)
    public void CAP_FLUID_HANDLER_ITEM_$eq(final Capability<IFluidHandlerItem> x$1) {
        this.CAP_FLUID_HANDLER_ITEM = x$1;
    }
    
    public Capability<IItemHandler> CAP_ITEM_HANDLER() {
        return this.CAP_ITEM_HANDLER;
    }
    
    @CapabilityInject(IItemHandler.class)
    public void CAP_ITEM_HANDLER_$eq(final Capability<IItemHandler> x$1) {
        this.CAP_ITEM_HANDLER = x$1;
    }
    
    private Capabilities$() {
        MODULE$ = this;
    }
}
