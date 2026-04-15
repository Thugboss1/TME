// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.inventory.IMachineInventory;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006" }, d2 = { "Lnet/modcrafters/mclib/ingredients/IPositionedIngredient;", "Lnet/modcrafters/mclib/ingredients/IDelegatedIngredient;", "slot", "", "getSlot", "()I", "tesla-core-lib" })
public interface IPositionedIngredient extends IDelegatedIngredient
{
    int getSlot();
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static boolean isMatch(final IPositionedIngredient $this, @NotNull final IMachineInventory inventory, final int slot, @NotNull final IngredientAmountMatch amountMatch) {
            Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
            Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
            return IDelegatedIngredient.DefaultImpls.isMatch($this, inventory, slot, amountMatch);
        }
        
        public static boolean isSame(final IPositionedIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return IDelegatedIngredient.DefaultImpls.isSame($this, ingredient);
        }
        
        public static boolean isEnough(final IPositionedIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return IDelegatedIngredient.DefaultImpls.isEnough($this, ingredient);
        }
        
        public static boolean isSameIngredient(final IPositionedIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return IDelegatedIngredient.DefaultImpls.isSameIngredient($this, ingredient);
        }
    }
}
