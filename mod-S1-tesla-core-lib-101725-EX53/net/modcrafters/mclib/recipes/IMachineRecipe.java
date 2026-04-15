// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.recipes;

import net.modcrafters.mclib.ingredients.IMachineIngredient;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.minecraftforge.registries.IForgeRegistryEntry;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f" }, d2 = { "Lnet/modcrafters/mclib/recipes/IMachineRecipe;", "T", "Lnet/minecraftforge/registries/IForgeRegistryEntry;", "inputs", "", "Lnet/modcrafters/mclib/recipes/IMachineRecipeInput;", "getInputs", "()[Lnet/modcrafters/mclib/recipes/IMachineRecipeInput;", "primaryOutput", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "getPrimaryOutput", "()Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "secondaryOutput", "getSecondaryOutput", "()[Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "tesla-core-lib" })
public interface IMachineRecipe<T extends IMachineRecipe<T>> extends IForgeRegistryEntry<T>
{
    @NotNull
    IMachineRecipeInput[] getInputs();
    
    @NotNull
    IMachineIngredient getPrimaryOutput();
    
    @NotNull
    IMachineIngredient[] getSecondaryOutput();
}
