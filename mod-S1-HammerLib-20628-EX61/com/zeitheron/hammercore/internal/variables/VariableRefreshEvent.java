// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.variables;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.eventhandler.GenericEvent;

public class VariableRefreshEvent<E> extends GenericEvent<IVariable<E>>
{
    private final IVariable<E> var;
    private final Side side;
    
    public VariableRefreshEvent(final Class<IVariable<E>> type, final IVariable<E> var, final Side side) {
        super((Class)type);
        this.var = var;
        this.side = side;
    }
    
    public ResourceLocation getVariableId() {
        return this.var.getId();
    }
    
    public IVariable<E> getVariable() {
        return this.var;
    }
}
