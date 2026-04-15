// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import javax.annotation.Nullable;

public interface ICroppable
{
    void setCroppedZone(@Nullable final IGuiElement p0, final int p1, final int p2, final int p3, final int p4);
    
    @Nullable
    IGuiElement getCropElement();
    
    int getCropX();
    
    int getCropY();
    
    int getCropWidth();
    
    int getCropHeight();
    
    boolean isCropped();
}
