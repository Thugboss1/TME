// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.recipes;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.ingredients.IPositionedIngredient;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H&R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0005¨\u0006\u0011" }, d2 = { "Lnet/modcrafters/mclib/recipes/IMachineRecipeShaped;", "Lnet/modcrafters/mclib/recipes/IMachineRecipeInput;", "height", "", "getHeight", "()I", "ingredients", "", "Lnet/modcrafters/mclib/ingredients/IPositionedIngredient;", "getIngredients", "()[Lnet/modcrafters/mclib/ingredients/IPositionedIngredient;", "width", "getWidth", "getIngredient", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "column", "row", "tesla-core-lib" })
public interface IMachineRecipeShaped extends IMachineRecipeInput
{
    int getWidth();
    
    int getHeight();
    
    @NotNull
    IPositionedIngredient[] getIngredients();
    
    @Nullable
    IMachineIngredient getIngredient(final int p0, final int p1);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static int getWidth(final IMachineRecipeShaped $this) {
            return 3;
        }
        
        public static int getHeight(final IMachineRecipeShaped $this) {
            return 3;
        }
        
        public static boolean isInputFor(final IMachineRecipeShaped $this, @NotNull final IMachineRecipeInput inventory) {
            Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
            return IMachineRecipeInput.DefaultImpls.isInputFor($this, inventory);
        }
    }
}
