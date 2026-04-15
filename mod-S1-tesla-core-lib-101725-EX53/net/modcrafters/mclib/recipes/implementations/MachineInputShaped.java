// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.recipes.implementations;

import net.modcrafters.mclib.ingredients.IDelegatedIngredient;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.inventory.IMachineInventory;
import org.jetbrains.annotations.Nullable;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.ingredients.IPositionedIngredient;
import kotlin.Metadata;
import net.modcrafters.mclib.recipes.IMachineRecipeShaped;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001d" }, d2 = { "Lnet/modcrafters/mclib/recipes/implementations/MachineInputShaped;", "Lnet/modcrafters/mclib/recipes/implementations/MachineInput;", "Lnet/modcrafters/mclib/recipes/IMachineRecipeShaped;", "key", "", "width", "", "height", "ingredients", "", "Lnet/modcrafters/mclib/ingredients/IPositionedIngredient;", "(Ljava/lang/String;II[Lnet/modcrafters/mclib/ingredients/IPositionedIngredient;)V", "getHeight", "()I", "getIngredients", "()[Lnet/modcrafters/mclib/ingredients/IPositionedIngredient;", "[Lnet/modcrafters/mclib/ingredients/IPositionedIngredient;", "getWidth", "getIngredient", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "column", "row", "isMatch", "", "inventory", "Lnet/modcrafters/mclib/inventory/IMachineInventory;", "process", "simulate", "", "tesla-core-lib" })
public final class MachineInputShaped extends MachineInput implements IMachineRecipeShaped
{
    private final int width;
    private final int height;
    @NotNull
    private final IPositionedIngredient[] ingredients;
    
    @Nullable
    @Override
    public IMachineIngredient getIngredient(final int column, final int row) {
        for (final IPositionedIngredient it : this.getIngredients()) {
            final Object element$iv = it;
            if (it.getSlot() == column + row * this.getWidth()) {
                final Object o2;
                final Object o = o2 = element$iv;
                return (o2 != null) ? ((IDelegatedIngredient)o).getIngredient() : null;
            }
        }
        Object o2;
        final Object o = o2 = null;
        return (o2 != null) ? ((IDelegatedIngredient)o).getIngredient() : null;
    }
    
    @Override
    public void isMatch(@NotNull final IMachineInventory inventory) {
        Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
    }
    
    @Override
    public void process(@NotNull final IMachineInventory inventory, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @NotNull
    @Override
    public IPositionedIngredient[] getIngredients() {
        return this.ingredients;
    }
    
    public MachineInputShaped(@NotNull final String key, final int width, final int height, @NotNull final IPositionedIngredient[] ingredients) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        Intrinsics.checkParameterIsNotNull((Object)ingredients, "ingredients");
        super(key);
        this.width = width;
        this.height = height;
        this.ingredients = ingredients;
    }
}
