// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

public interface IDrawableBuilder
{
    IDrawableBuilder setTextureSize(final int p0, final int p1);
    
    IDrawableBuilder addPadding(final int p0, final int p1, final int p2, final int p3);
    
    IDrawableBuilder trim(final int p0, final int p1, final int p2, final int p3);
    
    IDrawableStatic build();
    
    IDrawableAnimated buildAnimated(final int p0, final IDrawableAnimated.StartDirection p1, final boolean p2);
    
    IDrawableAnimated buildAnimated(final ITickTimer p0, final IDrawableAnimated.StartDirection p1);
}
