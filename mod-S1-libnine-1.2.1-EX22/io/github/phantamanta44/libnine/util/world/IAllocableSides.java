// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.world;

public interface IAllocableSides<E extends Enum<E>>
{
    void setFace(final BlockSide p0, final E p1);
    
    E getFace(final BlockSide p0);
}
