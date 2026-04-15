// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import java.awt.Rectangle;
import java.util.function.Consumer;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;

public interface IGhostIngredientHandler<T extends GuiScreen>
{
     <I> List<Target<I>> getTargets(final T p0, final I p1, final boolean p2);
    
    void onComplete();
    
    default boolean shouldHighlightTargets() {
        return true;
    }
    
    public interface Target<I> extends Consumer<I>
    {
        Rectangle getArea();
        
        void accept(final I p0);
    }
}
