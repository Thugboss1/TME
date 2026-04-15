// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.ingredients;

public interface IIngredientBlacklist
{
     <V> void addIngredientToBlacklist(final V p0);
    
     <V> void removeIngredientFromBlacklist(final V p0);
    
     <V> boolean isIngredientBlacklisted(final V p0);
}
