// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraftforge.fml.common.registry;

public interface RegistryDelegate<T>
{
    T get();
    
    nf name();
    
    Class<T> type();
}
