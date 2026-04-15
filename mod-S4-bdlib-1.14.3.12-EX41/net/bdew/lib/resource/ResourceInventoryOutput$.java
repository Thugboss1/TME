// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class ResourceInventoryOutput$ extends AbstractFunction1<DataSlotResource, ResourceInventoryOutput> implements Serializable
{
    public static final ResourceInventoryOutput$ MODULE$;
    
    static {
        new ResourceInventoryOutput$();
    }
    
    public final String toString() {
        return "ResourceInventoryOutput";
    }
    
    public ResourceInventoryOutput apply(final DataSlotResource res) {
        return new ResourceInventoryOutput(res);
    }
    
    public Option<DataSlotResource> unapply(final ResourceInventoryOutput x$0) {
        return (Option<DataSlotResource>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.res()));
    }
    
    private Object readResolve() {
        return ResourceInventoryOutput$.MODULE$;
    }
    
    private ResourceInventoryOutput$() {
        MODULE$ = this;
    }
}
