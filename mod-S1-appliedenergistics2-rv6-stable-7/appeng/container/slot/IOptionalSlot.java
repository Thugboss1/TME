// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

public interface IOptionalSlot
{
    default boolean isRenderDisabled() {
        return false;
    }
    
    int getSourceX();
    
    int getSourceY();
}
