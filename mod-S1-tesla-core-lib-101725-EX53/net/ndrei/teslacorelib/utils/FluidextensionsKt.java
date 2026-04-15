// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.utils;

import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import java.util.Iterator;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fluids.IFluidTank;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.fluids.FluidStack;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000,\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0018\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\u0006\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u001a\n\u0010\n\u001a\u00020\u000b*\u00020\f\u001a\u0018\u0010\r\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b\u001a\u0012\u0010\r\u001a\u00020\b*\u00020\b2\u0006\u0010\t\u001a\u00020\u0006\u001a\u0012\u0010\r\u001a\u00020\b*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u001a\f\u0010\u000e\u001a\u0004\u0018\u00010\u0002*\u00020\b\u001a \u0010\u000f\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0001\u001a\u0018\u0010\u0012\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0013\u001a\u00020\f\"\u0017\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0014" }, d2 = { "isEmpty", "", "Lnet/minecraftforge/fluids/FluidStack;", "(Lnet/minecraftforge/fluids/FluidStack;)Z", "canFillFrom", "", "Lnet/minecraftforge/fluids/IFluidTank;", "bucket", "Lnet/minecraft/item/ItemStack;", "tank", "discardUsedItem", "", "Lnet/minecraftforge/items/IItemHandlerModifiable;", "fillFrom", "getContainedFluid", "isEnough", "other", "ignoreSize", "processInputInventory", "inventory", "tesla-core-lib" })
public final class FluidextensionsKt
{
    public static final boolean isEmpty(@Nullable final FluidStack $receiver) {
        return $receiver == null || $receiver.amount == 0;
    }
    
    public static final boolean canFillFrom(@NotNull final IFluidTank $receiver, @NotNull final ItemStack bucket) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)bucket, "bucket");
        return FluidUtils.INSTANCE.canFillFrom($receiver, bucket);
    }
    
    @NotNull
    public static final ItemStack fillFrom(@NotNull final IFluidTank $receiver, @NotNull final ItemStack bucket) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)bucket, "bucket");
        return FluidUtils.INSTANCE.fillFluidFrom($receiver, bucket);
    }
    
    public static final boolean canFillFrom(@NotNull final Iterable<? extends IFluidTank> $receiver, @NotNull final ItemStack bucket) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)bucket, "bucket");
        final Iterable $receiver$iv = $receiver;
        boolean b;
        if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $receiver$iv) {
                final IFluidTank it = (IFluidTank)element$iv;
                if (canFillFrom(it, bucket)) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    @NotNull
    public static final ItemStack fillFrom(@NotNull final Iterable<? extends IFluidTank> $receiver, @NotNull final ItemStack bucket) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$receiver"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* bucket */
        //     7: ldc             "bucket"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $receiver */
        //    13: astore_2       
        //    14: aload_1         /* bucket */
        //    15: invokevirtual   net/minecraft/item/ItemStack.func_77946_l:()Lnet/minecraft/item/ItemStack;
        //    18: astore_3        /* initial$iv */
        //    19: aload_3         /* initial$iv */
        //    20: astore          accumulator$iv
        //    22: aload_2         /* $receiver$iv */
        //    23: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    28: astore          5
        //    30: aload           5
        //    32: invokeinterface java/util/Iterator.hasNext:()Z
        //    37: ifeq            78
        //    40: aload           5
        //    42: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    47: astore          element$iv
        //    49: aload           accumulator$iv
        //    51: aload           element$iv
        //    53: checkcast       Lnet/minecraftforge/fluids/IFluidTank;
        //    56: astore          7
        //    58: astore          b
        //    60: aload           t
        //    62: aload           b
        //    64: dup            
        //    65: ldc             "b"
        //    67: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    70: invokestatic    net/ndrei/teslacorelib/utils/FluidextensionsKt.fillFrom:(Lnet/minecraftforge/fluids/IFluidTank;Lnet/minecraft/item/ItemStack;)Lnet/minecraft/item/ItemStack;
        //    73: astore          accumulator$iv
        //    75: goto            30
        //    78: aload           accumulator$iv
        //    80: dup            
        //    81: ldc             "this.fold(bucket.copy()) { b, t -> t.fillFrom(b) }"
        //    83: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    86: areturn        
        //    Signature:
        //  (Ljava/lang/Iterable<+Lnet/minecraftforge/fluids/IFluidTank;>;Lnet/minecraft/item/ItemStack;)Lnet/minecraft/item/ItemStack;
        //    StackMapTable: 00 02 FF 00 1E 00 06 07 00 49 07 00 5B 07 00 49 07 00 5B 07 00 5B 07 00 4F 00 00 2F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final boolean processInputInventory(@NotNull final Iterable<? extends IFluidTank> $receiver, @NotNull final IItemHandlerModifiable inventory) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
        final ItemStack stackInSlot;
        final ItemStack stack = stackInSlot = inventory.getStackInSlot(0);
        Intrinsics.checkExpressionValueIsNotNull((Object)stackInSlot, "stack");
        if (!stackInSlot.func_190926_b() && canFillFrom($receiver, stack)) {
            final ItemStack result = fillFrom($receiver, stack);
            if (!ItemStack.func_77989_b(stack, result)) {
                inventory.setStackInSlot(0, result);
                if (!canFillFrom($receiver, result)) {
                    discardUsedItem(inventory);
                }
                return true;
            }
        }
        else if (!stack.func_190926_b()) {
            discardUsedItem(inventory);
        }
        return false;
    }
    
    public static final void discardUsedItem(@NotNull final IItemHandlerModifiable $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        $receiver.setStackInSlot(0, $receiver.insertItem(1, $receiver.getStackInSlot(0), false));
    }
    
    public static final boolean canFillFrom(@NotNull final ItemStack $receiver, @NotNull final IFluidTank tank) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        return FluidUtils.INSTANCE.canDrainInto(tank, $receiver);
    }
    
    @NotNull
    public static final ItemStack fillFrom(@NotNull final ItemStack $receiver, @NotNull final IFluidTank tank) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        return FluidUtils.INSTANCE.drainInto(tank, $receiver);
    }
    
    @Nullable
    public static final FluidStack getContainedFluid(@NotNull final ItemStack $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        if ($receiver.func_190926_b() || !$receiver.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            return null;
        }
        final IFluidHandlerItem fluidHandlerItem = (IFluidHandlerItem)$receiver.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
        if (fluidHandlerItem != null) {
            final IFluidHandlerItem handler = fluidHandlerItem;
            return handler.drain(1000, false);
        }
        return null;
    }
    
    public static final boolean isEnough(@Nullable final FluidStack $receiver, @Nullable final FluidStack other, final boolean ignoreSize) {
        return $receiver != null && other != null && $receiver.isFluidEqual(other) && (ignoreSize || $receiver.amount <= other.amount);
    }
}
