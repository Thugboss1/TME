// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.collections.CollectionsKt;
import java.util.List;
import net.minecraft.item.ItemStack;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/ItemWrapperIngredient;", "Lnet/modcrafters/mclib/ingredients/implementations/BaseItemIngredient;", "stack", "Lnet/minecraft/item/ItemStack;", "(Lnet/minecraft/item/ItemStack;)V", "amount", "", "getAmount", "()I", "itemStacks", "", "getItemStacks", "()Ljava/util/List;", "tesla-core-lib" })
public final class ItemWrapperIngredient extends BaseItemIngredient
{
    private final ItemStack stack;
    
    @NotNull
    @Override
    public List<ItemStack> getItemStacks() {
        return CollectionsKt.listOf((Object)this.stack);
    }
    
    @Override
    public int getAmount() {
        return this.stack.func_190916_E();
    }
    
    public ItemWrapperIngredient(@NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        this.stack = stack;
    }
}
