// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.inventory;

import net.modcrafters.mclib.ingredients.implementations.ItemWrapperIngredient;
import net.modcrafters.mclib.ingredients.implementations.NoIngredient;
import net.modcrafters.mclib.ingredients._magicKt;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003H&¨\u0006\u000e" }, d2 = { "Lnet/modcrafters/mclib/inventory/IItemInventory;", "Lnet/modcrafters/mclib/inventory/IMachineInventory;", "extract", "", "ingredient", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "fromSlot", "simulate", "", "extractStack", "Lnet/minecraft/item/ItemStack;", "getIngredient", "slot", "getSlotContent", "tesla-core-lib" })
public interface IItemInventory extends IMachineInventory
{
    @NotNull
    ItemStack getSlotContent(final int p0);
    
    @NotNull
    ItemStack extractStack(@NotNull final IMachineIngredient p0, final int p1, final boolean p2);
    
    int extract(@NotNull final IMachineIngredient p0, final int p1, final boolean p2);
    
    @NotNull
    IMachineIngredient getIngredient(final int p0);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static int extract(final IItemInventory $this, @NotNull final IMachineIngredient ingredient, final int fromSlot, final boolean simulate) {
            Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
            return $this.extractStack(ingredient, fromSlot, simulate).func_190916_E();
        }
        
        @NotNull
        public static IMachineIngredient getIngredient(final IItemInventory $this, final int slot) {
            final ItemWrapperIngredient ingredient = _magicKt.asIngredient($this.getSlotContent(slot));
            return (ingredient != null) ? ingredient : ((IMachineIngredient)NoIngredient.INSTANCE);
        }
    }
}
