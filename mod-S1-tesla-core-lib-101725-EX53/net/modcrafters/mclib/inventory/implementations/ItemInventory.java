// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.inventory.implementations;

import net.modcrafters.mclib.ingredients.IFluidIngredient;
import net.modcrafters.mclib.ingredients.IItemIngredient;
import net.modcrafters.mclib.ingredients.IngredientAmountMatch;
import net.modcrafters.mclib.inventory.IMachineInventory;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.ItemStack;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import net.minecraftforge.items.IItemHandler;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.modcrafters.mclib.inventory.IItemInventory;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016" }, d2 = { "Lnet/modcrafters/mclib/inventory/implementations/ItemInventory;", "Lnet/modcrafters/mclib/inventory/IItemInventory;", "key", "", "handler", "Lnet/minecraftforge/items/IItemHandler;", "(Ljava/lang/String;Lnet/minecraftforge/items/IItemHandler;)V", "getKey", "()Ljava/lang/String;", "slots", "", "getSlots", "()I", "extractStack", "Lnet/minecraft/item/ItemStack;", "ingredient", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "fromSlot", "simulate", "", "getSlotContent", "slot", "tesla-core-lib" })
public class ItemInventory implements IItemInventory
{
    @NotNull
    private final String key;
    private final IItemHandler handler;
    
    @NotNull
    @Override
    public ItemStack extractStack(@NotNull final IMachineIngredient ingredient, final int fromSlot, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        final ItemStack source = this.getSlotContent(fromSlot);
        if (ingredient.isMatch(this, fromSlot, IngredientAmountMatch.BE_ENOUGH)) {
            if (!(ingredient instanceof IItemIngredient)) {
                if (ingredient instanceof IFluidIngredient) {}
            }
        }
        final ItemStack field_190927_a = ItemStack.field_190927_a;
        Intrinsics.checkExpressionValueIsNotNull((Object)field_190927_a, "ItemStack.EMPTY");
        return field_190927_a;
    }
    
    @Override
    public int getSlots() {
        return this.handler.getSlots();
    }
    
    @NotNull
    @Override
    public ItemStack getSlotContent(final int slot) {
        return this.handler.getStackInSlot(slot);
    }
    
    @NotNull
    @Override
    public String getKey() {
        return this.key;
    }
    
    public ItemInventory(@NotNull final String key, @NotNull final IItemHandler handler) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        Intrinsics.checkParameterIsNotNull((Object)handler, "handler");
        this.key = key;
        this.handler = handler;
    }
    
    @Override
    public int extract(@NotNull final IMachineIngredient ingredient, final int fromSlot, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return DefaultImpls.extract(this, ingredient, fromSlot, simulate);
    }
    
    @NotNull
    @Override
    public IMachineIngredient getIngredient(final int slot) {
        return DefaultImpls.getIngredient(this, slot);
    }
}
