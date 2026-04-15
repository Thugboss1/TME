// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server;

import me.paulf.wings.util.CapabilityProviders;
import java.util.function.Consumer;
import me.paulf.wings.Proxy;

public final class ServerProxy extends Proxy
{
    @Override
    public Consumer<CapabilityProviders.CompositeBuilder> createAvianWings(final String name) {
        return builder -> {};
    }
    
    @Override
    public Consumer<CapabilityProviders.CompositeBuilder> createInsectoidWings(final String name) {
        return builder -> {};
    }
}
