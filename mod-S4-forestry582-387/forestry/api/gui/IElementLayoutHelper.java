// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import java.util.Collection;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IElementLayoutHelper
{
    boolean add(final IGuiElement p0);
    
    void clear();
    
    void finish(final boolean p0);
    
    default void finish() {
        this.finish(false);
    }
    
    Collection<IElementLayout> layouts();
    
    public interface LayoutFactory
    {
        IElementLayout createLayout(final int p0, final int p1);
    }
}
