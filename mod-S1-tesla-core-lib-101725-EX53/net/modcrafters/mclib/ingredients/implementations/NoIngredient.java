// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import net.modcrafters.mclib.inventory.IMachineInventory;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.ingredients.IngredientAmountMatch;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.modcrafters.mclib.ingredients.IMachineIngredient;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/NoIngredient;", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "()V", "amount", "", "getAmount", "()I", "isMatch", "", "ingredient", "amountMatch", "Lnet/modcrafters/mclib/ingredients/IngredientAmountMatch;", "tesla-core-lib" })
public final class NoIngredient implements IMachineIngredient
{
    private static final int amount = 0;
    public static final NoIngredient INSTANCE;
    
    @Override
    public boolean isMatch(@NotNull final IMachineIngredient ingredient, @NotNull final IngredientAmountMatch amountMatch) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
        return ingredient == NoIngredient.INSTANCE;
    }
    
    @Override
    public int getAmount() {
        return NoIngredient.amount;
    }
    
    private NoIngredient() {
    }
    
    static {
        INSTANCE = new NoIngredient();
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
