// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data;

public interface IData
{
    void put(final String p0, final Object p1);
    
    Object get(final String p0);
    
    void remove(final String p0);
    
    boolean has(final String p0);
    
    String[] getKeys();
    
    void clear();
}
