// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import net.modcrafters.mclib.ingredients.IMachineIngredient;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.ingredients.IngredientAmountMatch;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.inventory.IMachineInventory;
import kotlin.Metadata;
import net.modcrafters.mclib.ingredients.IDelegatedIngredient;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/BaseDelegatedIngredient;", "Lnet/modcrafters/mclib/ingredients/IDelegatedIngredient;", "()V", "tesla-core-lib" })
public abstract class BaseDelegatedIngredient implements IDelegatedIngredient
{
    @Override
    public boolean isMatch(@NotNull final IMachineInventory inventory, final int slot, @NotNull final IngredientAmountMatch amountMatch) {
        Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
        Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
        return DefaultImpls.isMatch(this, inventory, slot, amountMatch);
    }
    
    @Override
    public boolean isSame(@NotNull final IMachineIngredient ingredient) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return DefaultImpls.isSame(this, ingredient);
    }
    
    @Override
    public boolean isEnough(@NotNull final IMachineIngredient ingredient) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return DefaultImpls.isEnough(this, ingredient);
    }
    
    @Override
    public boolean isSameIngredient(@NotNull final IMachineIngredient ingredient) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return DefaultImpls.isSameIngredient(this, ingredient);
    }
}
