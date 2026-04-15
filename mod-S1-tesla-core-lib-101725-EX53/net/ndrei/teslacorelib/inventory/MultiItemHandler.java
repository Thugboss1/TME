// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import net.minecraft.item.ItemStack;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.items.IItemHandler;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J \u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u001b\u001a\u00020\u0007H\u0016J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J \u0010\u001d\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\u0018\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001f" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/MultiItemHandler;", "Lnet/ndrei/teslacorelib/inventory/IMultiItemHandler;", "handlers", "", "Lnet/minecraftforge/items/IItemHandler;", "(Ljava/util/List;)V", "inventories", "", "getInventories", "()I", "addItemHandler", "", "handler", "canExtractItem", "", "slot", "inventory", "canInsertItem", "stack", "Lnet/minecraft/item/ItemStack;", "extractItem", "amount", "simulate", "getFilteredInventory", "Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;", "getInventory", "getSlotLimit", "getSlots", "getStackInSlot", "insertItem", "setStackInSlot", "tesla-core-lib" })
public class MultiItemHandler implements IMultiItemHandler
{
    private final List<IItemHandler> handlers;
    
    public final void addItemHandler(@NotNull final IItemHandler handler) {
        Intrinsics.checkParameterIsNotNull((Object)handler, "handler");
        this.handlers.add(handler);
    }
    
    @Override
    public boolean canInsertItem(final int slot, @NotNull final ItemStack stack) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "stack"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iload_1         /* slot */
        //     7: istore_3        /* currentSlot */
        //     8: iload_3         /* currentSlot */
        //     9: ifge            14
        //    12: iconst_0       
        //    13: ireturn        
        //    14: iconst_0       
        //    15: istore          4
        //    17: aload_0         /* this */
        //    18: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    21: checkcast       Ljava/util/Collection;
        //    24: invokeinterface java/util/Collection.size:()I
        //    29: istore          5
        //    31: iload           4
        //    33: iload           5
        //    35: if_icmpge       104
        //    38: aload_0         /* this */
        //    39: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    42: iload           i
        //    44: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    49: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //    52: astore          handler
        //    54: aload           handler
        //    56: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    61: iload_3         /* currentSlot */
        //    62: if_icmple       88
        //    65: aload           handler
        //    67: instanceof      Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;
        //    70: ifeq            86
        //    73: aload           handler
        //    75: checkcast       Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;
        //    78: iload_3         /* currentSlot */
        //    79: aload_2         /* stack */
        //    80: invokeinterface net/ndrei/teslacorelib/inventory/IFilteredItemHandler.canInsertItem:(ILnet/minecraft/item/ItemStack;)Z
        //    85: ireturn        
        //    86: iconst_1       
        //    87: ireturn        
        //    88: iload_3         /* currentSlot */
        //    89: aload           handler
        //    91: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    96: isub           
        //    97: istore_3        /* currentSlot */
        //    98: iinc            i, 1
        //   101: goto            31
        //   104: iconst_0       
        //   105: ireturn        
        //    StackMapTable: 00 05 FC 00 0E 01 FD 00 10 01 01 FC 00 36 07 00 50 01 FA 00 0F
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
    
    @Override
    public boolean canExtractItem(final int slot) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_2        /* currentSlot */
        //     2: iload_2         /* currentSlot */
        //     3: ifge            8
        //     6: iconst_0       
        //     7: ireturn        
        //     8: iconst_0       
        //     9: istore_3       
        //    10: aload_0         /* this */
        //    11: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    14: checkcast       Ljava/util/Collection;
        //    17: invokeinterface java/util/Collection.size:()I
        //    22: istore          4
        //    24: iload_3        
        //    25: iload           4
        //    27: if_icmpge       94
        //    30: aload_0         /* this */
        //    31: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    34: iload_3         /* i */
        //    35: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    40: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //    43: astore          handler
        //    45: aload           handler
        //    47: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    52: iload_2         /* currentSlot */
        //    53: if_icmple       78
        //    56: aload           handler
        //    58: instanceof      Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;
        //    61: ifeq            76
        //    64: aload           handler
        //    66: checkcast       Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;
        //    69: iload_2         /* currentSlot */
        //    70: invokeinterface net/ndrei/teslacorelib/inventory/IFilteredItemHandler.canExtractItem:(I)Z
        //    75: ireturn        
        //    76: iconst_1       
        //    77: ireturn        
        //    78: iload_2         /* currentSlot */
        //    79: aload           handler
        //    81: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    86: isub           
        //    87: istore_2        /* currentSlot */
        //    88: iinc            i, 1
        //    91: goto            24
        //    94: iconst_0       
        //    95: ireturn        
        //    StackMapTable: 00 05 FC 00 08 01 FD 00 0F 01 01 FC 00 33 07 00 50 01 FA 00 0F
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
    
    @Override
    public int getInventories() {
        return this.handlers.size();
    }
    
    @NotNull
    @Override
    public IItemHandler getInventory(final int inventory) {
        return this.handlers.get(inventory);
    }
    
    @Nullable
    @Override
    public IFilteredItemHandler getFilteredInventory(final int inventory) {
        final IItemHandler handler = this.getInventory(inventory);
        if (handler instanceof IFilteredItemHandler) {
            return (IFilteredItemHandler)handler;
        }
        return null;
    }
    
    @Override
    public boolean canInsertItem(final int inventory, final int slot, @NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        final IFilteredItemHandler handler = this.getFilteredInventory(inventory);
        return handler == null || handler.canInsertItem(slot, stack);
    }
    
    @Override
    public boolean canExtractItem(final int inventory, final int slot) {
        final IFilteredItemHandler handler = this.getFilteredInventory(inventory);
        return handler == null || handler.canExtractItem(slot);
    }
    
    public int getSlots() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //     4: checkcast       Ljava/util/Collection;
        //     7: invokestatic    kotlin/collections/CollectionsKt.getIndices:(Ljava/util/Collection;)Lkotlin/ranges/IntRange;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore_1       
        //    14: nop            
        //    15: aload_1         /* $receiver$iv */
        //    16: astore_2       
        //    17: new             Ljava/util/ArrayList;
        //    20: dup            
        //    21: aload_1         /* $receiver$iv */
        //    22: bipush          10
        //    24: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    27: invokespecial   java/util/ArrayList.<init>:(I)V
        //    30: checkcast       Ljava/util/Collection;
        //    33: astore_3        /* destination$iv$iv */
        //    34: aload_2         /* $receiver$iv$iv */
        //    35: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    40: astore          4
        //    42: aload           4
        //    44: invokeinterface java/util/Iterator.hasNext:()Z
        //    49: ifeq            98
        //    52: aload           4
        //    54: checkcast       Lkotlin/collections/IntIterator;
        //    57: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //    60: istore          item$iv$iv
        //    62: aload_3         /* destination$iv$iv */
        //    63: iload           item$iv$iv
        //    65: istore          6
        //    67: astore          10
        //    69: aload_0         /* this */
        //    70: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    73: iload           it
        //    75: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    80: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //    83: astore          11
        //    85: aload           10
        //    87: aload           11
        //    89: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    94: pop            
        //    95: goto            42
        //    98: aload_3         /* destination$iv$iv */
        //    99: checkcast       Ljava/util/List;
        //   102: checkcast       Ljava/lang/Iterable;
        //   105: astore_1       
        //   106: nop            
        //   107: iconst_0       
        //   108: istore_2        /* sum$iv */
        //   109: aload_1         /* $receiver$iv */
        //   110: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   115: astore_3       
        //   116: aload_3        
        //   117: invokeinterface java/util/Iterator.hasNext:()Z
        //   122: ifeq            161
        //   125: aload_3        
        //   126: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   131: astore          element$iv
        //   133: iload_2         /* sum$iv */
        //   134: aload           element$iv
        //   136: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //   139: astore          5
        //   141: istore          10
        //   143: aload           it
        //   145: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //   150: istore          11
        //   152: iload           10
        //   154: iload           11
        //   156: iadd           
        //   157: istore_2        /* sum$iv */
        //   158: goto            116
        //   161: iload_2         /* sum$iv */
        //   162: ireturn        
        //    StackMapTable: 00 04 FF 00 2A 00 05 07 00 02 07 00 6E 07 00 6E 07 00 47 07 00 7E 00 00 37 FF 00 11 00 05 07 00 02 07 00 6E 01 07 00 7E 07 00 04 00 00 2C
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
    public ItemStack getStackInSlot(final int slot) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_2        /* currentSlot */
        //     2: iload_2         /* currentSlot */
        //     3: ifge            16
        //     6: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //     9: dup            
        //    10: ldc             "ItemStack.EMPTY"
        //    12: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    15: areturn        
        //    16: iconst_0       
        //    17: istore_3       
        //    18: aload_0         /* this */
        //    19: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    22: checkcast       Ljava/util/Collection;
        //    25: invokeinterface java/util/Collection.size:()I
        //    30: istore          4
        //    32: iload_3        
        //    33: iload           4
        //    35: if_icmpge       95
        //    38: aload_0         /* this */
        //    39: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    42: iload_3         /* i */
        //    43: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    48: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //    51: astore          handler
        //    53: aload           handler
        //    55: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    60: iload_2         /* currentSlot */
        //    61: if_icmple       79
        //    64: aload           handler
        //    66: iload_2         /* currentSlot */
        //    67: invokeinterface net/minecraftforge/items/IItemHandler.getStackInSlot:(I)Lnet/minecraft/item/ItemStack;
        //    72: dup            
        //    73: ldc             "handler.getStackInSlot(currentSlot)"
        //    75: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    78: areturn        
        //    79: iload_2         /* currentSlot */
        //    80: aload           handler
        //    82: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    87: isub           
        //    88: istore_2        /* currentSlot */
        //    89: iinc            i, 1
        //    92: goto            32
        //    95: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //    98: dup            
        //    99: ldc             "ItemStack.EMPTY"
        //   101: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   104: areturn        
        //    StackMapTable: 00 04 FC 00 10 01 FD 00 0F 01 01 FC 00 2E 07 00 50 FA 00 0F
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
    public ItemStack insertItem(final int slot, @NotNull final ItemStack stack, final boolean simulate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "stack"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iload_1         /* slot */
        //     7: istore          currentSlot
        //     9: iload           currentSlot
        //    11: ifge            24
        //    14: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //    17: dup            
        //    18: ldc             "ItemStack.EMPTY"
        //    20: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    23: areturn        
        //    24: iconst_0       
        //    25: istore          5
        //    27: aload_0         /* this */
        //    28: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    31: checkcast       Ljava/util/Collection;
        //    34: invokeinterface java/util/Collection.size:()I
        //    39: istore          6
        //    41: iload           5
        //    43: iload           6
        //    45: if_icmpge       112
        //    48: aload_0         /* this */
        //    49: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    52: iload           i
        //    54: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    59: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //    62: astore          handler
        //    64: aload           handler
        //    66: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    71: iload           currentSlot
        //    73: if_icmple       94
        //    76: aload           handler
        //    78: iload           currentSlot
        //    80: aload_2         /* stack */
        //    81: iload_3         /* simulate */
        //    82: invokeinterface net/minecraftforge/items/IItemHandler.insertItem:(ILnet/minecraft/item/ItemStack;Z)Lnet/minecraft/item/ItemStack;
        //    87: dup            
        //    88: ldc             "handler.insertItem(currentSlot, stack, simulate)"
        //    90: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    93: areturn        
        //    94: iload           currentSlot
        //    96: aload           handler
        //    98: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //   103: isub           
        //   104: istore          currentSlot
        //   106: iinc            i, 1
        //   109: goto            41
        //   112: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //   115: dup            
        //   116: ldc             "ItemStack.EMPTY"
        //   118: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   121: areturn        
        //    StackMapTable: 00 04 FC 00 18 01 FD 00 10 01 01 FC 00 34 07 00 50 FA 00 11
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
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore          currentSlot
        //     3: iload           currentSlot
        //     5: ifge            18
        //     8: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //    11: dup            
        //    12: ldc             "ItemStack.EMPTY"
        //    14: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    17: areturn        
        //    18: iconst_0       
        //    19: istore          5
        //    21: aload_0         /* this */
        //    22: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    25: checkcast       Ljava/util/Collection;
        //    28: invokeinterface java/util/Collection.size:()I
        //    33: istore          6
        //    35: iload           5
        //    37: iload           6
        //    39: if_icmpge       106
        //    42: aload_0         /* this */
        //    43: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    46: iload           i
        //    48: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    53: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //    56: astore          handler
        //    58: aload           handler
        //    60: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    65: iload           currentSlot
        //    67: if_icmple       88
        //    70: aload           handler
        //    72: iload           currentSlot
        //    74: iload_2         /* amount */
        //    75: iload_3         /* simulate */
        //    76: invokeinterface net/minecraftforge/items/IItemHandler.extractItem:(IIZ)Lnet/minecraft/item/ItemStack;
        //    81: dup            
        //    82: ldc             "handler.extractItem(currentSlot, amount, simulate)"
        //    84: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    87: areturn        
        //    88: iload           currentSlot
        //    90: aload           handler
        //    92: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    97: isub           
        //    98: istore          currentSlot
        //   100: iinc            i, 1
        //   103: goto            35
        //   106: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //   109: dup            
        //   110: ldc             "ItemStack.EMPTY"
        //   112: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   115: areturn        
        //    StackMapTable: 00 04 FC 00 12 01 FD 00 10 01 01 FC 00 34 07 00 50 FA 00 11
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
    
    public int getSlotLimit(final int slot) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_2        /* currentSlot */
        //     2: iload_2         /* currentSlot */
        //     3: ifge            8
        //     6: iconst_0       
        //     7: ireturn        
        //     8: iconst_0       
        //     9: istore_3       
        //    10: aload_0         /* this */
        //    11: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    14: checkcast       Ljava/util/Collection;
        //    17: invokeinterface java/util/Collection.size:()I
        //    22: istore          4
        //    24: iload_3        
        //    25: iload           4
        //    27: if_icmpge       81
        //    30: aload_0         /* this */
        //    31: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    34: iload_3         /* i */
        //    35: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    40: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //    43: astore          handler
        //    45: aload           handler
        //    47: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    52: iload_2         /* currentSlot */
        //    53: if_icmple       65
        //    56: aload           handler
        //    58: iload_2         /* currentSlot */
        //    59: invokeinterface net/minecraftforge/items/IItemHandler.getSlotLimit:(I)I
        //    64: ireturn        
        //    65: iload_2         /* currentSlot */
        //    66: aload           handler
        //    68: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    73: isub           
        //    74: istore_2        /* currentSlot */
        //    75: iinc            i, 1
        //    78: goto            24
        //    81: iconst_0       
        //    82: ireturn        
        //    StackMapTable: 00 04 FC 00 08 01 FD 00 0F 01 01 FC 00 28 07 00 50 FA 00 0F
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
    
    public void setStackInSlot(final int slot, @NotNull final ItemStack stack) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "stack"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iload_1         /* slot */
        //     7: istore_3        /* currentSlot */
        //     8: iload_3         /* currentSlot */
        //     9: iflt            116
        //    12: iconst_0       
        //    13: istore          4
        //    15: aload_0         /* this */
        //    16: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    19: checkcast       Ljava/util/Collection;
        //    22: invokeinterface java/util/Collection.size:()I
        //    27: istore          5
        //    29: iload           4
        //    31: iload           5
        //    33: if_icmpge       116
        //    36: aload_0         /* this */
        //    37: getfield        net/ndrei/teslacorelib/inventory/MultiItemHandler.handlers:Ljava/util/List;
        //    40: iload           i
        //    42: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    47: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //    50: astore          handler
        //    52: aload           handler
        //    54: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    59: iload_3         /* currentSlot */
        //    60: if_icmple       100
        //    63: aload           handler
        //    65: instanceof      Lnet/minecraftforge/items/IItemHandlerModifiable;
        //    68: ifeq            86
        //    71: aload           handler
        //    73: checkcast       Lnet/minecraftforge/items/IItemHandlerModifiable;
        //    76: iload_3         /* currentSlot */
        //    77: aload_2         /* stack */
        //    78: invokeinterface net/minecraftforge/items/IItemHandlerModifiable.setStackInSlot:(ILnet/minecraft/item/ItemStack;)V
        //    83: goto            99
        //    86: new             Ljava/lang/RuntimeException;
        //    89: dup            
        //    90: ldc             "Target inventory is not an IItemHandlerModifiable."
        //    92: invokespecial   java/lang/RuntimeException.<init>:(Ljava/lang/String;)V
        //    95: checkcast       Ljava/lang/Throwable;
        //    98: athrow         
        //    99: return         
        //   100: iload_3         /* currentSlot */
        //   101: aload           handler
        //   103: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //   108: isub           
        //   109: istore_3        /* currentSlot */
        //   110: iinc            i, 1
        //   113: goto            29
        //   116: return         
        //    StackMapTable: 00 05 FE 00 1D 01 01 01 FC 00 38 07 00 50 0C 00 F8 00 0F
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
    
    public MultiItemHandler(@NotNull final List<IItemHandler> handlers) {
        Intrinsics.checkParameterIsNotNull((Object)handlers, "handlers");
        this.handlers = handlers;
    }
    
    public MultiItemHandler() {
        this(null, 1, null);
    }
}
