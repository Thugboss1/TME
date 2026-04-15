// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.recipes;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lnet/modcrafters/mclib/recipes/IMachineRecipeShapeless;", "Lnet/modcrafters/mclib/recipes/IMachineRecipeInput;", "ingredients", "", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "getIngredients", "()[Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "tesla-core-lib" })
public interface IMachineRecipeShapeless extends IMachineRecipeInput
{
    @NotNull
    IMachineIngredient[] getIngredients();
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static boolean isInputFor(final IMachineRecipeShapeless $this, @NotNull final IMachineRecipeInput inventory) {
            Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
            return IMachineRecipeInput.DefaultImpls.isInputFor($this, inventory);
        }
    }
}
