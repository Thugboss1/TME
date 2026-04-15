// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities;

import net.minecraftforge.items.IItemHandler;
import net.bdew.lib.capabilities.adapters.InventoryAdapter$;
import scala.Predef$;
import scala.Predef;
import net.minecraftforge.common.capabilities.Capability;
import scala.collection.immutable.Map;

public final class CapAdapters$
{
    public static final CapAdapters$ MODULE$;
    private Map<Capability<?>, CapAdapters.Adapters<?>> registry;
    
    static {
        new CapAdapters$();
    }
    
    public Map<Capability<?>, CapAdapters.Adapters<?>> registry() {
        return this.registry;
    }
    
    public void registry_$eq(final Map<Capability<?>, CapAdapters.Adapters<?>> x$1) {
        this.registry = x$1;
    }
    
    public <T> void add(final Capability<T> cap, final CapAdapter<T> adapter) {
        if (!this.registry().isDefinedAt((Object)cap)) {
            this.registry_$eq((Map<Capability<?>, CapAdapters.Adapters<?>>)this.registry().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)cap), (Object)new CapAdapters.Adapters())));
        }
        this.get((net.minecraftforge.common.capabilities.Capability<Object>)cap).add((CapAdapter<Object>)adapter);
    }
    
    public <T> CapAdapters.Adapters<T> get(final Capability<T> cap) {
        return (CapAdapters.Adapters)this.registry().apply((Object)cap);
    }
    
    public void init() {
        this.registry_$eq((Map<Capability<?>, CapAdapters.Adapters<?>>)this.registry().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)Capabilities$.MODULE$.CAP_FLUID_HANDLER()), (Object)new CapAdapters.Adapters())));
        this.registry_$eq((Map<Capability<?>, CapAdapters.Adapters<?>>)this.registry().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)Capabilities$.MODULE$.CAP_FLUID_HANDLER_ITEM()), (Object)new CapAdapters.Adapters())));
        this.registry_$eq((Map<Capability<?>, CapAdapters.Adapters<?>>)this.registry().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)Capabilities$.MODULE$.CAP_ITEM_HANDLER()), (Object)new CapAdapters.Adapters())));
        this.add(Capabilities$.MODULE$.CAP_ITEM_HANDLER(), InventoryAdapter$.MODULE$);
    }
    
    private CapAdapters$() {
        MODULE$ = this;
        this.registry = (Map<Capability<?>, CapAdapters.Adapters<?>>)Predef$.MODULE$.Map().empty();
    }
}
