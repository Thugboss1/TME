// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.ingredients.IngredientAmountMatch;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import kotlin.Metadata;
import net.modcrafters.mclib.ingredients.IPositionedIngredient;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\u0006H\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\b\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0011" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/PositionedIngredient;", "Lnet/modcrafters/mclib/ingredients/implementations/BaseDelegatedIngredient;", "Lnet/modcrafters/mclib/ingredients/IPositionedIngredient;", "slot", "", "ingredient", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "(ILnet/modcrafters/mclib/ingredients/IMachineIngredient;)V", "amount", "getAmount", "()I", "getSlot", "getIngredient", "isMatch", "", "amountMatch", "Lnet/modcrafters/mclib/ingredients/IngredientAmountMatch;", "tesla-core-lib" })
public final class PositionedIngredient extends BaseDelegatedIngredient implements IPositionedIngredient
{
    private final int slot;
    private final IMachineIngredient ingredient;
    
    @NotNull
    @Override
    public IMachineIngredient getIngredient() {
        return this.ingredient;
    }
    
    @Override
    public boolean isMatch(@NotNull final IMachineIngredient ingredient, @NotNull final IngredientAmountMatch amountMatch) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
        return this.getIngredient().isMatch(ingredient, amountMatch);
    }
    
    @Override
    public int getAmount() {
        return this.ingredient.getAmount();
    }
    
    @Override
    public int getSlot() {
        return this.slot;
    }
    
    public PositionedIngredient(final int slot, @NotNull final IMachineIngredient ingredient) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        this.slot = slot;
        this.ingredient = ingredient;
    }
}
