// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraftforge.registries;

public interface IRegistryDelegate<T>
{
    T get();
    
    nf name();
    
    Class<T> type();
}
