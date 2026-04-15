// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import net.minecraft.util.NonNullList;
import net.ndrei.teslacorelib.compatibility.ItemStackUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import org.jetbrains.annotations.Nullable;
import net.minecraft.item.ItemStack;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\b\u0016\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\bH\u0016J\u0018\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0005H\u0016J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u000e\u0010!\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\bJ\b\u0010\"\u001a\u00020 H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006#" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/LockableItemHandler;", "Lnet/ndrei/teslacorelib/inventory/SyncItemHandler;", "Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;", "stacks", "Lnet/minecraft/util/NonNullList;", "Lnet/minecraft/item/ItemStack;", "(Lnet/minecraft/util/NonNullList;)V", "size", "", "(I)V", "_locked", "", "filter", "", "getFilter", "()[Lnet/minecraft/item/ItemStack;", "setFilter", "([Lnet/minecraft/item/ItemStack;)V", "[Lnet/minecraft/item/ItemStack;", "value", "locked", "getLocked", "()Z", "setLocked", "(Z)V", "canExtractItem", "slot", "canInsertItem", "stack", "deserializeNBT", "", "nbt", "Lnet/minecraft/nbt/NBTTagCompound;", "getFilterStack", "serializeNBT", "tesla-core-lib" })
public class LockableItemHandler extends SyncItemHandler implements IFilteredItemHandler
{
    @Nullable
    private ItemStack[] filter;
    private boolean _locked;
    
    @Nullable
    public final ItemStack[] getFilter() {
        return this.filter;
    }
    
    public final void setFilter(@Nullable final ItemStack[] <set-?>) {
        this.filter = <set-?>;
    }
    
    public final boolean getLocked() {
        return this._locked;
    }
    
    public final void setLocked(final boolean value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iload_1         /* value */
        //     2: putfield        net/ndrei/teslacorelib/inventory/LockableItemHandler._locked:Z
        //     5: aload_0         /* this */
        //     6: getfield        net/ndrei/teslacorelib/inventory/LockableItemHandler._locked:Z
        //     9: ifeq            196
        //    12: aload_0         /* this */
        //    13: iconst_0       
        //    14: aload_0         /* this */
        //    15: invokevirtual   net/ndrei/teslacorelib/inventory/LockableItemHandler.getSlots:()I
        //    18: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    21: checkcast       Ljava/lang/Iterable;
        //    24: astore_2       
        //    25: astore          11
        //    27: aload_2         /* $receiver$iv */
        //    28: astore_3       
        //    29: new             Ljava/util/ArrayList;
        //    32: dup            
        //    33: aload_2         /* $receiver$iv */
        //    34: bipush          10
        //    36: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    39: invokespecial   java/util/ArrayList.<init>:(I)V
        //    42: checkcast       Ljava/util/Collection;
        //    45: astore          destination$iv$iv
        //    47: aload_3         /* $receiver$iv$iv */
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          5
        //    55: aload           5
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            141
        //    65: aload           5
        //    67: checkcast       Lkotlin/collections/IntIterator;
        //    70: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //    73: istore          item$iv$iv
        //    75: aload           destination$iv$iv
        //    77: iload           item$iv$iv
        //    79: istore          7
        //    81: astore          12
        //    83: aload_0         /* this */
        //    84: iload           it
        //    86: invokevirtual   net/ndrei/teslacorelib/inventory/LockableItemHandler.getStackInSlot:(I)Lnet/minecraft/item/ItemStack;
        //    89: dup            
        //    90: ldc             "this.getStackInSlot(it)"
        //    92: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    95: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //    98: ifeq            107
        //   101: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //   104: goto            126
        //   107: getstatic       net/ndrei/teslacorelib/compatibility/ItemStackUtil.INSTANCE:Lnet/ndrei/teslacorelib/compatibility/ItemStackUtil;
        //   110: aload_0         /* this */
        //   111: iload           it
        //   113: invokevirtual   net/ndrei/teslacorelib/inventory/LockableItemHandler.getStackInSlot:(I)Lnet/minecraft/item/ItemStack;
        //   116: dup            
        //   117: ldc             "this.getStackInSlot(it)"
        //   119: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   122: iconst_1       
        //   123: invokevirtual   net/ndrei/teslacorelib/compatibility/ItemStackUtil.copyWithSize:(Lnet/minecraft/item/ItemStack;I)Lnet/minecraft/item/ItemStack;
        //   126: astore          13
        //   128: aload           12
        //   130: aload           13
        //   132: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   137: pop            
        //   138: goto            55
        //   141: aload           destination$iv$iv
        //   143: checkcast       Ljava/util/List;
        //   146: astore          12
        //   148: aload           11
        //   150: aload           12
        //   152: checkcast       Ljava/util/Collection;
        //   155: astore_2       
        //   156: astore          11
        //   158: aload_2         /* $receiver$iv */
        //   159: astore_3        /* thisCollection$iv */
        //   160: aload_3         /* thisCollection$iv */
        //   161: iconst_0       
        //   162: anewarray       Lnet/minecraft/item/ItemStack;
        //   165: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   170: dup            
        //   171: ifnonnull       184
        //   174: new             Lkotlin/TypeCastException;
        //   177: dup            
        //   178: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //   180: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   183: athrow         
        //   184: astore          12
        //   186: aload           11
        //   188: aload           12
        //   190: checkcast       [Lnet/minecraft/item/ItemStack;
        //   193: putfield        net/ndrei/teslacorelib/inventory/LockableItemHandler.filter:[Lnet/minecraft/item/ItemStack;
        //   196: aload_0         /* this */
        //   197: iconst_m1      
        //   198: invokevirtual   net/ndrei/teslacorelib/inventory/LockableItemHandler.onContentsChanged:(I)V
        //   201: return         
        //    StackMapTable: 00 06 FF 00 37 00 0C 07 00 02 01 07 00 47 07 00 47 07 00 54 07 00 5A 00 00 00 00 00 07 00 02 00 00 FF 00 33 00 0D 07 00 02 01 07 00 47 07 00 47 07 00 54 07 00 5A 01 01 00 00 00 07 00 02 07 00 54 00 00 52 07 00 70 FF 00 0E 00 0C 07 00 02 01 07 00 47 07 00 47 07 00 54 07 00 5A 00 00 00 00 00 07 00 02 00 00 FF 00 2A 00 0D 07 00 02 01 07 00 54 07 00 54 07 00 54 07 00 5A 00 00 00 00 00 07 00 02 07 00 86 00 01 07 00 93 FF 00 0B 00 02 07 00 02 01 00 00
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
    
    public void deserializeNBT(@Nullable final NBTTagCompound nbt) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* nbt */
        //     2: ifnull          23
        //     5: aload_1         /* nbt */
        //     6: ldc             "_locked"
        //     8: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74764_b:(Ljava/lang/String;)Z
        //    11: ifeq            23
        //    14: aload_1         /* nbt */
        //    15: ldc             "_locked"
        //    17: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74767_n:(Ljava/lang/String;)Z
        //    20: goto            24
        //    23: iconst_0       
        //    24: invokevirtual   net/ndrei/teslacorelib/inventory/LockableItemHandler.setLocked:(Z)V
        //    27: new             Ljava/util/ArrayList;
        //    30: dup            
        //    31: invokespecial   java/util/ArrayList.<init>:()V
        //    34: checkcast       Ljava/util/List;
        //    37: astore_2        /* filter */
        //    38: aload_0         /* this */
        //    39: invokevirtual   net/ndrei/teslacorelib/inventory/LockableItemHandler.getLocked:()Z
        //    42: ifeq            160
        //    45: aload_1         /* nbt */
        //    46: ifnull          160
        //    49: aload_1         /* nbt */
        //    50: ldc             "_filterSize"
        //    52: iconst_3       
        //    53: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_150297_b:(Ljava/lang/String;I)Z
        //    56: ifeq            160
        //    59: aload_1         /* nbt */
        //    60: ldc             "_filterSize"
        //    62: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74762_e:(Ljava/lang/String;)I
        //    65: istore_3        /* size */
        //    66: iconst_0       
        //    67: istore          4
        //    69: iload_3         /* size */
        //    70: iconst_1       
        //    71: isub           
        //    72: istore          5
        //    74: iload           4
        //    76: iload           5
        //    78: if_icmpgt       160
        //    81: new             Ljava/lang/StringBuilder;
        //    84: dup            
        //    85: invokespecial   java/lang/StringBuilder.<init>:()V
        //    88: ldc             "_filter_"
        //    90: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    93: iload           x
        //    95: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    98: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   101: astore          key
        //   103: aload_2         /* filter */
        //   104: iload           x
        //   106: aload_1         /* nbt */
        //   107: aload           key
        //   109: bipush          10
        //   111: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_150297_b:(Ljava/lang/String;I)Z
        //   114: ifeq            133
        //   117: new             Lnet/minecraft/item/ItemStack;
        //   120: dup            
        //   121: aload_1         /* nbt */
        //   122: aload           key
        //   124: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74775_l:(Ljava/lang/String;)Lnet/minecraft/nbt/NBTTagCompound;
        //   127: invokespecial   net/minecraft/item/ItemStack.<init>:(Lnet/minecraft/nbt/NBTTagCompound;)V
        //   130: goto            136
        //   133: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //   136: dup            
        //   137: ldc             "if (nbt.hasKey(key, Cons\u2026          ItemStack.EMPTY"
        //   139: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   142: invokeinterface java/util/List.add:(ILjava/lang/Object;)V
        //   147: iload           x
        //   149: iload           5
        //   151: if_icmpeq       160
        //   154: iinc            x, 1
        //   157: goto            81
        //   160: aload_0         /* this */
        //   161: aload_2         /* filter */
        //   162: checkcast       Ljava/util/Collection;
        //   165: astore_3       
        //   166: astore          7
        //   168: aload_3         /* $receiver$iv */
        //   169: astore          thisCollection$iv
        //   171: aload           thisCollection$iv
        //   173: iconst_0       
        //   174: anewarray       Lnet/minecraft/item/ItemStack;
        //   177: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   182: dup            
        //   183: ifnonnull       196
        //   186: new             Lkotlin/TypeCastException;
        //   189: dup            
        //   190: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //   192: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   195: athrow         
        //   196: astore          8
        //   198: aload           7
        //   200: aload           8
        //   202: checkcast       [Lnet/minecraft/item/ItemStack;
        //   205: putfield        net/ndrei/teslacorelib/inventory/LockableItemHandler.filter:[Lnet/minecraft/item/ItemStack;
        //   208: aload_0         /* this */
        //   209: aload_1         /* nbt */
        //   210: invokespecial   net/ndrei/teslacorelib/inventory/SyncItemHandler.deserializeNBT:(Lnet/minecraft/nbt/NBTTagCompound;)V
        //   213: return         
        //    StackMapTable: 00 07 57 07 00 02 FF 00 00 00 02 07 00 02 07 00 A8 00 02 07 00 02 01 FF 00 38 00 06 07 00 02 07 00 A8 07 00 86 01 01 01 00 00 FF 00 33 00 07 07 00 02 07 00 A8 07 00 86 01 01 01 07 00 D8 00 02 07 00 86 01 FF 00 02 00 07 07 00 02 07 00 A8 07 00 86 01 01 01 07 00 D8 00 03 07 00 86 01 07 00 70 FF 00 17 00 03 07 00 02 07 00 A8 07 00 86 00 00 FF 00 23 00 08 07 00 02 07 00 A8 07 00 86 07 00 54 07 00 54 00 00 07 00 02 00 01 07 00 93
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
    public NBTTagCompound serializeNBT() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   net/ndrei/teslacorelib/inventory/SyncItemHandler.serializeNBT:()Lnet/minecraft/nbt/NBTTagCompound;
        //     4: astore_1        /* nbt */
        //     5: aload_1         /* nbt */
        //     6: ldc             "_locked"
        //     8: aload_0         /* this */
        //     9: invokevirtual   net/ndrei/teslacorelib/inventory/LockableItemHandler.getLocked:()Z
        //    12: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74757_a:(Ljava/lang/String;Z)V
        //    15: aload_0         /* this */
        //    16: invokevirtual   net/ndrei/teslacorelib/inventory/LockableItemHandler.getLocked:()Z
        //    19: ifeq            138
        //    22: aload_0         /* this */
        //    23: getfield        net/ndrei/teslacorelib/inventory/LockableItemHandler.filter:[Lnet/minecraft/item/ItemStack;
        //    26: ifnull          138
        //    29: aload_1         /* nbt */
        //    30: ldc             "_filterSize"
        //    32: aload_0         /* this */
        //    33: getfield        net/ndrei/teslacorelib/inventory/LockableItemHandler.filter:[Lnet/minecraft/item/ItemStack;
        //    36: dup            
        //    37: ifnonnull       43
        //    40: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    43: arraylength    
        //    44: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74768_a:(Ljava/lang/String;I)V
        //    47: iconst_0       
        //    48: istore_2       
        //    49: aload_0         /* this */
        //    50: getfield        net/ndrei/teslacorelib/inventory/LockableItemHandler.filter:[Lnet/minecraft/item/ItemStack;
        //    53: dup            
        //    54: ifnonnull       60
        //    57: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    60: arraylength    
        //    61: istore_3       
        //    62: iload_2        
        //    63: iload_3        
        //    64: if_icmpge       138
        //    67: aload_0         /* this */
        //    68: getfield        net/ndrei/teslacorelib/inventory/LockableItemHandler.filter:[Lnet/minecraft/item/ItemStack;
        //    71: dup            
        //    72: ifnonnull       78
        //    75: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    78: iload_2         /* x */
        //    79: aaload         
        //    80: astore          stack
        //    82: aload           stack
        //    84: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //    87: ifne            132
        //    90: aload_1         /* nbt */
        //    91: new             Ljava/lang/StringBuilder;
        //    94: dup            
        //    95: invokespecial   java/lang/StringBuilder.<init>:()V
        //    98: ldc             "_filter_"
        //   100: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   103: iload_2         /* x */
        //   104: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   107: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   110: aload_0         /* this */
        //   111: getfield        net/ndrei/teslacorelib/inventory/LockableItemHandler.filter:[Lnet/minecraft/item/ItemStack;
        //   114: dup            
        //   115: ifnonnull       121
        //   118: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   121: iload_2         /* x */
        //   122: aaload         
        //   123: invokevirtual   net/minecraft/item/ItemStack.serializeNBT:()Lnet/minecraft/nbt/NBTTagCompound;
        //   126: checkcast       Lnet/minecraft/nbt/NBTBase;
        //   129: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74782_a:(Ljava/lang/String;Lnet/minecraft/nbt/NBTBase;)V
        //   132: iinc            x, 1
        //   135: goto            62
        //   138: aload_1         /* nbt */
        //   139: dup            
        //   140: ldc             "nbt"
        //   142: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   145: areturn        
        //    StackMapTable: 00 07 FF 00 2B 00 02 07 00 02 07 00 A8 00 03 07 00 A8 07 00 D8 07 00 94 FF 00 10 00 03 07 00 02 07 00 A8 01 00 01 07 00 94 FC 00 01 01 4F 07 00 94 FF 00 2A 00 05 07 00 02 07 00 A8 01 01 07 00 70 00 03 07 00 A8 07 00 D8 07 00 94 0A F8 00 05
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
    public boolean canInsertItem(final int slot, @NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        if (this.getLocked() && this.filter != null) {
            final ItemStack[] filter = this.filter;
            if (filter == null) {
                Intrinsics.throwNpe();
            }
            final int length = filter.length;
            if (0 <= slot) {
                if (length > slot) {
                    final ItemStack[] filter2 = this.filter;
                    if (filter2 == null) {
                        Intrinsics.throwNpe();
                    }
                    final ItemStack f = filter2[slot];
                    if (!f.func_190926_b()) {
                        return ItemStackUtil.INSTANCE.areEqualIgnoreSize(f, stack);
                    }
                }
            }
        }
        return !this.getLocked();
    }
    
    @Override
    public boolean canExtractItem(final int slot) {
        return true;
    }
    
    @NotNull
    public final ItemStack getFilterStack(final int slot) {
        if (this.getLocked() && this.filter != null) {
            final ItemStack[] filter = this.filter;
            if (filter == null) {
                Intrinsics.throwNpe();
            }
            final int length = filter.length;
            if (0 <= slot) {
                if (length >= slot) {
                    final ItemStack[] filter2 = this.filter;
                    if (filter2 == null) {
                        Intrinsics.throwNpe();
                    }
                    return filter2[slot];
                }
            }
        }
        ItemStack field_190927_a;
        Intrinsics.checkExpressionValueIsNotNull((Object)(field_190927_a = ItemStack.field_190927_a), "ItemStack.EMPTY");
        return field_190927_a;
    }
    
    public LockableItemHandler(@NotNull final NonNullList<ItemStack> stacks) {
        Intrinsics.checkParameterIsNotNull((Object)stacks, "stacks");
        super(stacks);
    }
    
    public LockableItemHandler(final int size) {
        super(size);
    }
}
