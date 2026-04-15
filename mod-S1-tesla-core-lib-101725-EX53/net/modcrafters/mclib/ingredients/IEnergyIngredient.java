// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.inventory.IMachineInventory;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002" }, d2 = { "Lnet/modcrafters/mclib/ingredients/IEnergyIngredient;", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "tesla-core-lib" })
public interface IEnergyIngredient extends IMachineIngredient
{
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static boolean isMatch(final IEnergyIngredient $this, @NotNull final IMachineInventory inventory, final int slot, @NotNull final IngredientAmountMatch amountMatch) {
            Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
            Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
            return IMachineIngredient.DefaultImpls.isMatch($this, inventory, slot, amountMatch);
        }
        
        public static boolean isSame(final IEnergyIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return IMachineIngredient.DefaultImpls.isSame($this, ingredient);
        }
        
        public static boolean isEnough(final IEnergyIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return IMachineIngredient.DefaultImpls.isEnough($this, ingredient);
        }
        
        public static boolean isSameIngredient(final IEnergyIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return IMachineIngredient.DefaultImpls.isSameIngredient($this, ingredient);
        }
    }
}
