// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients;

import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.inventory.IMachineInventory;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lnet/modcrafters/mclib/ingredients/IItemIngredient;", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "itemStacks", "", "Lnet/minecraft/item/ItemStack;", "getItemStacks", "()Ljava/util/List;", "tesla-core-lib" })
public interface IItemIngredient extends IMachineIngredient
{
    @NotNull
    List<ItemStack> getItemStacks();
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static boolean isMatch(final IItemIngredient $this, @NotNull final IMachineInventory inventory, final int slot, @NotNull final IngredientAmountMatch amountMatch) {
            Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
            Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
            return IMachineIngredient.DefaultImpls.isMatch($this, inventory, slot, amountMatch);
        }
        
        public static boolean isSame(final IItemIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return IMachineIngredient.DefaultImpls.isSame($this, ingredient);
        }
        
        public static boolean isEnough(final IItemIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return IMachineIngredient.DefaultImpls.isEnough($this, ingredient);
        }
        
        public static boolean isSameIngredient(final IItemIngredient $this, @NotNull final IMachineIngredient ingredient) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return IMachineIngredient.DefaultImpls.isSameIngredient($this, ingredient);
        }
    }
}
