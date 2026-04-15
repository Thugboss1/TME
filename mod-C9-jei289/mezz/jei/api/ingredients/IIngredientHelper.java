// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.ingredients;

import java.util.Collection;
import net.minecraft.item.ItemStack;
import java.util.Collections;
import java.awt.Color;
import javax.annotation.Nullable;
import mezz.jei.api.recipe.IFocus;
import java.util.List;

public interface IIngredientHelper<V>
{
    default List<V> expandSubtypes(final List<V> ingredients) {
        return ingredients;
    }
    
    default IFocus<?> translateFocus(final IFocus<V> focus, final IFocusFactory focusFactory) {
        return focus;
    }
    
    @Nullable
    V getMatch(final Iterable<V> p0, final V p1);
    
    String getDisplayName(final V p0);
    
    String getUniqueId(final V p0);
    
    String getWildcardId(final V p0);
    
    String getModId(final V p0);
    
    default String getDisplayModId(final V ingredient) {
        return this.getModId(ingredient);
    }
    
    default Iterable<Color> getColors(final V ingredient) {
        return (Iterable<Color>)Collections.emptyList();
    }
    
    String getResourceId(final V p0);
    
    default ItemStack getCheatItemStack(final V ingredient) {
        return ItemStack.field_190927_a;
    }
    
    V copyIngredient(final V p0);
    
    default boolean isValidIngredient(final V ingredient) {
        return true;
    }
    
    default boolean isIngredientOnServer(final V ingredient) {
        return true;
    }
    
    default Collection<String> getOreDictNames(final V ingredient) {
        return (Collection<String>)Collections.emptyList();
    }
    
    default Collection<String> getCreativeTabNames(final V ingredient) {
        return (Collection<String>)Collections.emptyList();
    }
    
    String getErrorInfo(@Nullable final V p0);
    
    @Deprecated
    default ItemStack cheatIngredient(final V ingredient, final boolean fullStack) {
        return ItemStack.field_190927_a;
    }
    
    public interface IFocusFactory
    {
         <V> IFocus<V> createFocus(final IFocus.Mode p0, final V p1);
    }
}
