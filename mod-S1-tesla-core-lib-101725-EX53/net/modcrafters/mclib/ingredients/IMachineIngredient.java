// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients;

import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.inventory.IMachineInventory;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0000H\u0016J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bH&J\"\u0010\t\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0000H\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0000H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0011" }, d2 = { "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "", "amount", "", "getAmount", "()I", "isEnough", "", "ingredient", "isMatch", "amountMatch", "Lnet/modcrafters/mclib/ingredients/IngredientAmountMatch;", "inventory", "Lnet/modcrafters/mclib/inventory/IMachineInventory;", "slot", "isSame", "isSameIngredient", "tesla-core-lib" })
public interface IMachineIngredient
{
    boolean isMatch(@NotNull final IMachineIngredient p0, @NotNull final IngredientAmountMatch p1);
    
    boolean isSame(@NotNull final IMachineIngredient p0);
    
    boolean isEnough(@NotNull final IMachineIngredient p0);
    
    boolean isSameIngredient(@NotNull final IMachineIngredient p0);
    
    boolean isMatch(@NotNull final IMachineInventory p0, final int p1, @NotNull final IngredientAmountMatch p2);
    
    int getAmount();
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static boolean isSame(final IMachineIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return $this.isMatch(ingredient, IngredientAmountMatch.EXACT);
        }
        
        public static boolean isEnough(final IMachineIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return $this.isMatch(ingredient, IngredientAmountMatch.BE_ENOUGH);
        }
        
        public static boolean isSameIngredient(final IMachineIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return $this.isMatch(ingredient, IngredientAmountMatch.IGNORE_SIZE);
        }
        
        public static boolean isMatch(final IMachineIngredient $this, @NotNull final IMachineInventory inventory, final int slot, @NotNull final IngredientAmountMatch amountMatch) {
            Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
            Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
            return $this.isMatch(inventory.getIngredient(slot), amountMatch);
        }
    }
}
