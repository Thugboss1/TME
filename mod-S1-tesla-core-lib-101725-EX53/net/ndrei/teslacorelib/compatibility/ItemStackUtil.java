// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.compatibility;

import net.minecraftforge.items.ItemHandlerHelper;
import java.util.List;
import net.minecraftforge.items.IItemHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import org.jetbrains.annotations.Nullable;
import net.minecraft.item.ItemStack;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u0016\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010J(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\tJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0004H\u0007J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0010H\u0007J \u0010\u001b\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\tJ\u001e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\tJ\u0012\u0010\u001e\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0007J\u0018\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0018\u0010 \u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0010H\u0007R\u001a\u0010\u0003\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006!" }, d2 = { "Lnet/ndrei/teslacorelib/compatibility/ItemStackUtil;", "", "()V", "emptyStack", "Lnet/minecraft/item/ItemStack;", "emptyStack$annotations", "getEmptyStack", "()Lnet/minecraft/item/ItemStack;", "areEqualIgnoreSize", "", "a", "b", "areEqualIgnoreSizeAndNBT", "copyWithSize", "stack", "size", "", "extractFromCombinedInventory", "handler", "Lnet/minecraftforge/items/IItemHandler;", "amount", "simulate", "getCombinedInventory", "", "getSize", "grow", "", "insertItemInExistingStacks", "dest", "insertItems", "isEmpty", "setSize", "shrink", "tesla-core-lib" })
public final class ItemStackUtil
{
    public static final ItemStackUtil INSTANCE;
    
    @Deprecated(message = "This was for the stupid 1.10 / 1.11 compatibility. Stop using it!", replaceWith = @ReplaceWith(imports = {}, expression = "ItemStack::isEmpty"))
    @java.lang.Deprecated
    public final boolean isEmpty(@Nullable final ItemStack stack) {
        return stack == null || stack.func_190926_b() || stack.func_190916_E() == 0;
    }
    
    @Deprecated(message = "This was for the stupid 1.10 / 1.11 compatibility. Stop using it!", replaceWith = @ReplaceWith(imports = {}, expression = "ItemStack::grow"))
    @java.lang.Deprecated
    public final void grow(@NotNull final ItemStack stack, final int amount) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        stack.func_190917_f(amount);
    }
    
    @Deprecated(message = "This was for the stupid 1.10 / 1.11 compatibility. Stop using it!", replaceWith = @ReplaceWith(imports = {}, expression = "ItemStack::shrink"))
    @java.lang.Deprecated
    public final void shrink(@NotNull final ItemStack stack, final int amount) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        stack.func_190918_g(amount);
    }
    
    @Deprecated(message = "This was for the stupid 1.10 / 1.11 compatibility. Stop using it!", replaceWith = @ReplaceWith(imports = {}, expression = "ItemStack::count"))
    @java.lang.Deprecated
    public final int getSize(@NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return ItemStackUtil.INSTANCE.isEmpty(stack) ? 0 : stack.func_190916_E();
    }
    
    @Deprecated(message = "This was for the stupid 1.10 / 1.11 compatibility. Stop using it!", replaceWith = @ReplaceWith(imports = {}, expression = "ItemStack::count"))
    @java.lang.Deprecated
    public final void setSize(@NotNull final ItemStack stack, final int size) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        stack.func_190920_e(size);
    }
    
    @NotNull
    public final ItemStack copyWithSize(@NotNull final ItemStack stack, final int size) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        final ItemStack func_77946_l;
        final ItemStack result = func_77946_l = stack.func_77946_l();
        Intrinsics.checkExpressionValueIsNotNull((Object)func_77946_l, "result");
        func_77946_l.func_190920_e(size);
        return result;
    }
    
    @NotNull
    @java.lang.Deprecated
    public final ItemStack getEmptyStack() {
        final ItemStack field_190927_a = ItemStack.field_190927_a;
        Intrinsics.checkExpressionValueIsNotNull((Object)field_190927_a, "ItemStack.EMPTY");
        return field_190927_a;
    }
    
    @NotNull
    public final List<ItemStack> getCombinedInventory(@NotNull final IItemHandler handler) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "handler"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: invokestatic    com/google/common/collect/Lists.newArrayList:()Ljava/util/ArrayList;
        //     9: astore_2        /* list */
        //    10: iconst_0       
        //    11: istore_3       
        //    12: aload_1         /* handler */
        //    13: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    18: istore          4
        //    20: iload_3        
        //    21: iload           4
        //    23: if_icmpge       166
        //    26: aload_1         /* handler */
        //    27: iload_3         /* i */
        //    28: invokeinterface net/minecraftforge/items/IItemHandler.getStackInSlot:(I)Lnet/minecraft/item/ItemStack;
        //    33: astore          stack
        //    35: aload           stack
        //    37: dup            
        //    38: ldc             "stack"
        //    40: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    43: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //    46: ifeq            52
        //    49: goto            160
        //    52: aload_2         /* list */
        //    53: dup            
        //    54: ldc             "list"
        //    56: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    59: checkcast       Ljava/lang/Iterable;
        //    62: astore          $receiver$iv
        //    64: aload           $receiver$iv
        //    66: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    71: astore          8
        //    73: aload           8
        //    75: invokeinterface java/util/Iterator.hasNext:()Z
        //    80: ifeq            120
        //    83: aload           8
        //    85: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    90: astore          element$iv
        //    92: aload           element$iv
        //    94: checkcast       Lnet/minecraft/item/ItemStack;
        //    97: astore          it
        //    99: aload           it
        //   101: dup            
        //   102: ldc             "it"
        //   104: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   107: aload           stack
        //   109: invokestatic    net/ndrei/teslacorelib/utils/ItemextensionsKt.equalsIgnoreSize:(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;)Z
        //   112: ifeq            73
        //   115: aload           element$iv
        //   117: goto            121
        //   120: aconst_null    
        //   121: checkcast       Lnet/minecraft/item/ItemStack;
        //   124: astore          match
        //   126: aload           match
        //   128: ifnonnull       144
        //   131: aload_2         /* list */
        //   132: aload           stack
        //   134: invokevirtual   net/minecraft/item/ItemStack.func_77946_l:()Lnet/minecraft/item/ItemStack;
        //   137: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   140: pop            
        //   141: goto            160
        //   144: aload           match
        //   146: aload           match
        //   148: invokevirtual   net/minecraft/item/ItemStack.func_190916_E:()I
        //   151: aload           stack
        //   153: invokevirtual   net/minecraft/item/ItemStack.func_190916_E:()I
        //   156: iadd           
        //   157: invokevirtual   net/minecraft/item/ItemStack.func_190920_e:(I)V
        //   160: iinc            i, 1
        //   163: goto            20
        //   166: aload_2         /* list */
        //   167: dup            
        //   168: ldc             "list"
        //   170: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   173: checkcast       Ljava/util/List;
        //   176: areturn        
        //    Signature:
        //  (Lnet/minecraftforge/items/IItemHandler;)Ljava/util/List<Lnet/minecraft/item/ItemStack;>;
        //    StackMapTable: 00 08 FE 00 14 07 00 7D 01 01 FC 00 1F 07 00 3B FE 00 14 00 07 00 85 07 00 8B 2E 40 07 00 04 FF 00 16 00 09 07 00 02 07 00 78 07 00 7D 01 01 07 00 3B 07 00 3B 07 00 85 07 00 8B 00 00 F8 00 0F FA 00 05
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
    
    public final int extractFromCombinedInventory(@NotNull final IItemHandler handler, @NotNull final ItemStack stack, final int amount, final boolean simulate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "handler"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* stack */
        //     7: ldc             "stack"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* stack */
        //    13: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //    16: ifeq            21
        //    19: iconst_0       
        //    20: ireturn        
        //    21: aload_2         /* stack */
        //    22: iload_3         /* amount */
        //    23: invokestatic    net/ndrei/teslacorelib/utils/ItemextensionsKt.copyWithSize:(Lnet/minecraft/item/ItemStack;I)Lnet/minecraft/item/ItemStack;
        //    26: astore          result
        //    28: iconst_0       
        //    29: istore          taken
        //    31: iconst_0       
        //    32: istore          7
        //    34: aload_1         /* handler */
        //    35: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    40: istore          8
        //    42: iload           7
        //    44: iload           8
        //    46: if_icmpge       153
        //    49: aload_1         /* handler */
        //    50: iload           i
        //    52: invokeinterface net/minecraftforge/items/IItemHandler.getStackInSlot:(I)Lnet/minecraft/item/ItemStack;
        //    57: astore          temp
        //    59: aload           temp
        //    61: dup            
        //    62: ldc             "temp"
        //    64: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    67: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //    70: ifne            82
        //    73: aload           temp
        //    75: aload_2         /* stack */
        //    76: invokestatic    net/ndrei/teslacorelib/utils/ItemextensionsKt.equalsIgnoreSize:(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;)Z
        //    79: ifne            85
        //    82: goto            147
        //    85: aload_1         /* handler */
        //    86: iload           i
        //    88: aload           result
        //    90: invokevirtual   net/minecraft/item/ItemStack.func_190916_E:()I
        //    93: aload           temp
        //    95: invokevirtual   net/minecraft/item/ItemStack.func_190916_E:()I
        //    98: invokestatic    java/lang/Math.min:(II)I
        //   101: iload           simulate
        //   103: invokeinterface net/minecraftforge/items/IItemHandler.extractItem:(IIZ)Lnet/minecraft/item/ItemStack;
        //   108: astore          takenStack
        //   110: iload           taken
        //   112: aload           takenStack
        //   114: dup            
        //   115: ldc             "takenStack"
        //   117: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   120: invokevirtual   net/minecraft/item/ItemStack.func_190916_E:()I
        //   123: iadd           
        //   124: istore          taken
        //   126: aload           result
        //   128: aload           takenStack
        //   130: invokevirtual   net/minecraft/item/ItemStack.func_190916_E:()I
        //   133: invokevirtual   net/minecraft/item/ItemStack.func_190918_g:(I)V
        //   136: aload           result
        //   138: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //   141: ifeq            147
        //   144: goto            153
        //   147: iinc            i, 1
        //   150: goto            42
        //   153: iload           taken
        //   155: ireturn        
        //    StackMapTable: 00 06 15 FF 00 14 00 09 07 00 02 07 00 78 07 00 3B 01 01 07 00 3B 01 01 01 00 00 FC 00 27 07 00 3B 02 3D FA 00 05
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
    
    @NotNull
    public final ItemStack insertItemInExistingStacks(@Nullable final IItemHandler dest, @NotNull final ItemStack stack, final boolean simulate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "stack"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* stack */
        //     7: astore          remaining
        //     9: aload_1         /* dest */
        //    10: ifnull          21
        //    13: aload           remaining
        //    15: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //    18: ifeq            31
        //    21: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //    24: dup            
        //    25: ldc             "ItemStack.EMPTY"
        //    27: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    30: areturn        
        //    31: iconst_0       
        //    32: istore          5
        //    34: aload_1         /* dest */
        //    35: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    40: istore          6
        //    42: iload           5
        //    44: iload           6
        //    46: if_icmpge       115
        //    49: aload_1         /* dest */
        //    50: iload           i
        //    52: invokeinterface net/minecraftforge/items/IItemHandler.getStackInSlot:(I)Lnet/minecraft/item/ItemStack;
        //    57: dup            
        //    58: ldc             "dest.getStackInSlot(i)"
        //    60: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    63: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //    66: ifeq            72
        //    69: goto            109
        //    72: aload_1         /* dest */
        //    73: iload           i
        //    75: aload           remaining
        //    77: iload_3         /* simulate */
        //    78: invokeinterface net/minecraftforge/items/IItemHandler.insertItem:(ILnet/minecraft/item/ItemStack;Z)Lnet/minecraft/item/ItemStack;
        //    83: dup            
        //    84: ldc             "dest.insertItem(i, remaining, simulate)"
        //    86: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    89: astore          remaining
        //    91: aload           remaining
        //    93: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //    96: ifeq            109
        //    99: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //   102: dup            
        //   103: ldc             "ItemStack.EMPTY"
        //   105: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   108: areturn        
        //   109: iinc            i, 1
        //   112: goto            42
        //   115: aload           remaining
        //   117: areturn        
        //    StackMapTable: 00 06 FC 00 15 07 00 3B 09 FD 00 0A 01 01 1D 24 05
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
    
    @NotNull
    public final ItemStack insertItems(@NotNull final IItemHandler dest, @NotNull final ItemStack stack, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)dest, "dest");
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        final ItemStack remaining = ItemStackUtil.INSTANCE.insertItemInExistingStacks(dest, stack, simulate);
        ItemStack itemStack;
        if (remaining.func_190926_b()) {
            Intrinsics.checkExpressionValueIsNotNull((Object)(itemStack = ItemStack.field_190927_a), "ItemStack.EMPTY");
        }
        else {
            Intrinsics.checkExpressionValueIsNotNull((Object)(itemStack = ItemHandlerHelper.insertItem(dest, remaining, simulate)), "ItemHandlerHelper.insert\u2026est, remaining, simulate)");
        }
        return itemStack;
    }
    
    public final boolean areEqualIgnoreSize(@NotNull final ItemStack a, @NotNull final ItemStack b) {
        Intrinsics.checkParameterIsNotNull((Object)a, "a");
        Intrinsics.checkParameterIsNotNull((Object)b, "b");
        boolean itemStacksEqualUsingNBTShareTag;
        if (a.func_190926_b() && b.func_190926_b()) {
            itemStacksEqualUsingNBTShareTag = true;
        }
        else if (a.func_190926_b() != b.func_190926_b()) {
            itemStacksEqualUsingNBTShareTag = false;
        }
        else {
            final ItemStack x = ItemStackUtil.INSTANCE.copyWithSize(a, b.func_190916_E());
            itemStacksEqualUsingNBTShareTag = ItemStack.areItemStacksEqualUsingNBTShareTag(x, b);
        }
        return itemStacksEqualUsingNBTShareTag;
    }
    
    public final boolean areEqualIgnoreSizeAndNBT(@NotNull final ItemStack a, @NotNull final ItemStack b) {
        Intrinsics.checkParameterIsNotNull((Object)a, "a");
        Intrinsics.checkParameterIsNotNull((Object)b, "b");
        boolean func_77989_b;
        if (a.func_190926_b() && b.func_190926_b()) {
            func_77989_b = true;
        }
        else if (a.func_190926_b() != b.func_190926_b()) {
            func_77989_b = false;
        }
        else {
            final ItemStack x = ItemStackUtil.INSTANCE.copyWithSize(a, b.func_190916_E());
            func_77989_b = ItemStack.func_77989_b(x, b);
        }
        return func_77989_b;
    }
    
    private ItemStackUtil() {
    }
    
    static {
        INSTANCE = new ItemStackUtil();
    }
}
