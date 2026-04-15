// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

public interface IActiveState
{
    boolean getActive();
    
    void setActive(final boolean p0);
    
    default boolean wasActiveRecently() {
        return this.getActive();
    }
    
    boolean renderUpdate();
    
    boolean lightUpdate();
}
