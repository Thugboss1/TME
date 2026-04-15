// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import net.modcrafters.mclib.inventory.IMachineInventory;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.ingredients.IngredientAmountMatch;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import kotlin.Metadata;
import net.modcrafters.mclib.ingredients.IEnergyIngredient;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/BaseEnergyIngredient;", "Lnet/modcrafters/mclib/ingredients/IEnergyIngredient;", "()V", "isMatch", "", "ingredient", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "amountMatch", "Lnet/modcrafters/mclib/ingredients/IngredientAmountMatch;", "tesla-core-lib" })
public abstract class BaseEnergyIngredient implements IEnergyIngredient
{
    @Override
    public boolean isMatch(@NotNull final IMachineIngredient ingredient, @NotNull final IngredientAmountMatch amountMatch) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
        return ingredient instanceof IEnergyIngredient && amountMatch.compare(this.getAmount(), ingredient.getAmount());
    }
    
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
