// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.recipe;

import net.minecraft.item.ItemStack;
import java.util.function.Predicate;

public class RecipeFilter
{
    private final Predicate<? super ItemStack> predicate;
    
    public RecipeFilter(final Predicate<? super ItemStack> predicate) {
        this.predicate = predicate;
    }
    
    public boolean matches(final ItemStack itemStack) {
        return this.predicate.test(itemStack);
    }
}
