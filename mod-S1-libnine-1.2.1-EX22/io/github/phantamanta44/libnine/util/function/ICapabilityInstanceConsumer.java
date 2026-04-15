// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.function;

import net.minecraftforge.common.capabilities.Capability;

public interface ICapabilityInstanceConsumer
{
     <C> void accept(final Capability<C> p0, final C p1);
}
