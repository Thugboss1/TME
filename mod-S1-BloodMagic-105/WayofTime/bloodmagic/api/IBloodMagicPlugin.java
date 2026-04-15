// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.api;

public interface IBloodMagicPlugin
{
    default void register(final IBloodMagicAPI api) {
    }
    
    default void registerRecipes(final IBloodMagicRecipeRegistrar recipeRegistrar) {
    }
}
