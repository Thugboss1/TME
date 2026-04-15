// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api;

public interface ITimers
{
    void start(final int p0, final int p1, final boolean p2);
    
    void forceStart(final int p0, final int p1, final boolean p2);
    
    boolean has(final int p0);
    
    boolean stop(final int p0);
    
    void reset(final int p0);
    
    void clear();
}
