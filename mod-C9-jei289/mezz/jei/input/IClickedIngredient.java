// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.input;

import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import java.awt.Rectangle;

public interface IClickedIngredient<V>
{
    V getValue();
    
    @Nullable
    Rectangle getArea();
    
    ItemStack getCheatItemStack();
    
    void onClickHandled();
    
    void setOnClickHandler(final IOnClickHandler p0);
    
    @FunctionalInterface
    public interface IOnClickHandler
    {
        void onClick();
    }
}
