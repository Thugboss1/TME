// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import kotlin.jvm.internal.Intrinsics;
import kotlin.collections.ArraysKt;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/ItemIngredient;", "Lnet/modcrafters/mclib/ingredients/implementations/BaseItemIngredient;", "stacks", "", "Lnet/minecraft/item/ItemStack;", "([Lnet/minecraft/item/ItemStack;)V", "amount", "", "getAmount", "()I", "itemStacks", "", "getItemStacks", "()Ljava/util/List;", "getStacks", "()[Lnet/minecraft/item/ItemStack;", "[Lnet/minecraft/item/ItemStack;", "tesla-core-lib" })
public final class ItemIngredient extends BaseItemIngredient
{
    @NotNull
    private final ItemStack[] stacks;
    
    @NotNull
    @Override
    public List<ItemStack> getItemStacks() {
        return ArraysKt.toList((Object[])this.stacks);
    }
    
    @Override
    public int getAmount() {
        final ItemStack itemStack = (ItemStack)ArraysKt.firstOrNull((Object[])this.stacks);
        return (itemStack != null) ? itemStack.func_190916_E() : 0;
    }
    
    @NotNull
    public final ItemStack[] getStacks() {
        return this.stacks;
    }
    
    public ItemIngredient(@NotNull final ItemStack... stacks) {
        Intrinsics.checkParameterIsNotNull((Object)stacks, "stacks");
        this.stacks = stacks;
    }
}
