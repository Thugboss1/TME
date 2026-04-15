// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.food;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface IIngredientManager
{
    @Nullable
    String getDescription(final ItemStack p0);
    
    void addIngredient(final ItemStack p0, final String p1);
}
