// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.utils;

import org.jetbrains.annotations.Nullable;
import net.minecraft.item.Item;
import java.util.List;
import net.minecraftforge.items.IItemHandler;
import net.ndrei.teslacorelib.compatibility.ItemStackUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u0012\u0010\u0007\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001\u001a$\u0010\b\u001a\u00020\u0003*\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0005\u001a\u0010\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e*\u00020\t\u001a\u001a\u0010\u000f\u001a\u00020\u0001*\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0005\u001a\u001a\u0010\u0010\u001a\u00020\u0001*\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0005\u001a\u001c\u0010\u0011\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u001a \u0010\n\u001a\u00020\u0001*\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0003¨\u0006\u0016" }, d2 = { "copyWithSize", "Lnet/minecraft/item/ItemStack;", "size", "", "equalsIgnoreSize", "", "b", "equalsIgnoreSizeAndNBT", "extractFromCombinedInventory", "Lnet/minecraftforge/items/IItemHandler;", "stack", "amount", "simulate", "getCombinedInventory", "", "insertInExistingStacks", "insertItems", "isEnough", "other", "ignoreSize", "Lnet/minecraft/item/Item;", "meta", "tesla-core-lib" })
public final class ItemextensionsKt
{
    @NotNull
    public static final ItemStack copyWithSize(@NotNull final ItemStack $receiver, final int size) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return ItemStackUtil.INSTANCE.copyWithSize($receiver, size);
    }
    
    public static final boolean equalsIgnoreSize(@NotNull final ItemStack $receiver, @NotNull final ItemStack b) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)b, "b");
        return ItemStackUtil.INSTANCE.areEqualIgnoreSize($receiver, b);
    }
    
    public static final boolean equalsIgnoreSizeAndNBT(@NotNull final ItemStack $receiver, @NotNull final ItemStack b) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)b, "b");
        return ItemStackUtil.INSTANCE.areEqualIgnoreSizeAndNBT($receiver, b);
    }
    
    @NotNull
    public static final List<ItemStack> getCombinedInventory(@NotNull final IItemHandler $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return ItemStackUtil.INSTANCE.getCombinedInventory($receiver);
    }
    
    public static final int extractFromCombinedInventory(@NotNull final IItemHandler $receiver, @NotNull final ItemStack stack, final int amount, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return ItemStackUtil.INSTANCE.extractFromCombinedInventory($receiver, stack, amount, simulate);
    }
    
    @NotNull
    public static final ItemStack insertInExistingStacks(@NotNull final IItemHandler $receiver, @NotNull final ItemStack stack, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return ItemStackUtil.INSTANCE.insertItemInExistingStacks($receiver, stack, simulate);
    }
    
    @NotNull
    public static final ItemStack insertItems(@NotNull final IItemHandler $receiver, @NotNull final ItemStack stack, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return ItemStackUtil.INSTANCE.insertItems($receiver, stack, simulate);
    }
    
    @NotNull
    public static final ItemStack stack(@Nullable final Item $receiver, final int size, final int meta) {
        ItemStack field_190927_a;
        if ($receiver != null) {
            field_190927_a = new ItemStack($receiver, size, meta);
        }
        else {
            Intrinsics.checkExpressionValueIsNotNull((Object)(field_190927_a = ItemStack.field_190927_a), "ItemStack.EMPTY");
        }
        return field_190927_a;
    }
    
    public static final boolean isEnough(@NotNull final ItemStack $receiver, @NotNull final ItemStack other, final boolean ignoreSize) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)other, "other");
        return equalsIgnoreSize($receiver, other) && (ignoreSize || $receiver.func_190916_E() <= other.func_190916_E());
    }
}
