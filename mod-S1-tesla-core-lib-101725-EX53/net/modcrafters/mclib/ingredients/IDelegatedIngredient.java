// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients;

import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.inventory.IMachineInventory;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0001H&¨\u0006\u0003" }, d2 = { "Lnet/modcrafters/mclib/ingredients/IDelegatedIngredient;", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "getIngredient", "tesla-core-lib" })
public interface IDelegatedIngredient extends IMachineIngredient
{
    @NotNull
    IMachineIngredient getIngredient();
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static boolean isMatch(final IDelegatedIngredient $this, @NotNull final IMachineInventory inventory, final int slot, @NotNull final IngredientAmountMatch amountMatch) {
            Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
            Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
            return IMachineIngredient.DefaultImpls.isMatch($this, inventory, slot, amountMatch);
        }
        
        public static boolean isSame(final IDelegatedIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return IMachineIngredient.DefaultImpls.isSame($this, ingredient);
        }
        
        public static boolean isEnough(final IDelegatedIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return IMachineIngredient.DefaultImpls.isEnough($this, ingredient);
        }
        
        public static boolean isSameIngredient(final IDelegatedIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return IMachineIngredient.DefaultImpls.isSameIngredient($this, ingredient);
        }
    }
}
