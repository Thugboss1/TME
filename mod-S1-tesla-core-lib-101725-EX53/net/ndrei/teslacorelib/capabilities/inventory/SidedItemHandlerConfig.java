// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.capabilities.inventory;

import java.util.Iterator;
import java.util.function.Predicate;
import net.minecraft.nbt.NBTBase;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.inventory.ColoredItemHandlerInfo;
import net.minecraft.util.EnumFacing;
import java.util.List;
import net.minecraft.item.EnumDyeColor;
import java.util.HashMap;
import kotlin.Metadata;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.INBTSerializable;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0003H\u0016J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\u0015\u001a\u00020\fH\u0016J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u000eH\u0016J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\"\u001a\u00020\u0003H\u0016J\u0016\u0010#\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019J\u001e\u0010$\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006H\u0016J\u0016\u0010&\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u000eJ\b\u0010'\u001a\u00020\u0012H\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR6\u0010\n\u001a*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000bj\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006(" }, d2 = { "Lnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;", "Lnet/ndrei/teslacorelib/capabilities/inventory/ISidedItemHandlerConfig;", "Lnet/minecraftforge/common/util/INBTSerializable;", "Lnet/minecraft/nbt/NBTTagList;", "()V", "coloredInfo", "", "Lnet/ndrei/teslacorelib/inventory/ColoredItemHandlerInfo;", "getColoredInfo", "()Ljava/util/List;", "facesConfig", "Ljava/util/HashMap;", "Lnet/minecraft/item/EnumDyeColor;", "", "Lnet/minecraft/util/EnumFacing;", "Lkotlin/collections/HashMap;", "information", "addColoredInfo", "", "name", "", "color", "highlight", "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "index", "", "info", "deserializeNBT", "nbt", "getSidesForColor", "isSideSet", "", "side", "removeColoredInfo", "serializeNBT", "setColorIndex", "setSidesForColor", "sides", "toggleSide", "updated", "tesla-core-lib" })
public class SidedItemHandlerConfig implements ISidedItemHandlerConfig, INBTSerializable<NBTTagList>
{
    private final HashMap<EnumDyeColor, List<EnumFacing>> facesConfig;
    private List<ColoredItemHandlerInfo> information;
    
    @Override
    public boolean isSideSet(@NotNull final EnumDyeColor color, @NotNull final EnumFacing side) {
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        if (this.facesConfig.containsKey(color)) {
            final List list = this.facesConfig.get(color);
            if (list != null && list.contains(side)) {
                return true;
            }
        }
        return false;
    }
    
    public final boolean toggleSide(@NotNull final EnumDyeColor color, @NotNull final EnumFacing side) {
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        if (this.facesConfig.containsKey(color)) {
            final List list = this.facesConfig.get(color);
            if (list != null && list.contains(side)) {
                list.remove(side);
            }
            else if (list != null) {
                list.add(side);
            }
            else {
                final ArrayList arrayList = Lists.newArrayList((Object[])new EnumFacing[] { side });
                Intrinsics.checkExpressionValueIsNotNull((Object)arrayList, "Lists.newArrayList(side)");
                this.setSidesForColor(color, arrayList);
            }
        }
        else {
            final ArrayList arrayList2 = Lists.newArrayList((Object[])new EnumFacing[] { side });
            Intrinsics.checkExpressionValueIsNotNull((Object)arrayList2, "Lists.newArrayList(side)");
            this.setSidesForColor(color, arrayList2);
        }
        this.updated();
        return this.isSideSet(color, side);
    }
    
    @NotNull
    @Override
    public List<ColoredItemHandlerInfo> getColoredInfo() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        net/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig.information:Ljava/util/List;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore_1       
        //    14: nop            
        //    15: aload_1         /* $receiver$iv */
        //    16: astore_2       
        //    17: new             Ljava/util/ArrayList;
        //    20: dup            
        //    21: invokespecial   java/util/ArrayList.<init>:()V
        //    24: checkcast       Ljava/util/Collection;
        //    27: astore_3        /* destination$iv$iv */
        //    28: aload_2         /* $receiver$iv$iv */
        //    29: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    34: astore          4
        //    36: aload           4
        //    38: invokeinterface java/util/Iterator.hasNext:()Z
        //    43: ifeq            93
        //    46: aload           4
        //    48: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    53: astore          element$iv$iv
        //    55: aload           element$iv$iv
        //    57: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredItemHandlerInfo;
        //    60: astore          it
        //    62: aload           it
        //    64: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredItemHandlerInfo.getHighlight:()Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;
        //    67: invokevirtual   net/ndrei/teslacorelib/inventory/BoundingRectangle.isEmpty:()Z
        //    70: ifne            77
        //    73: iconst_1       
        //    74: goto            78
        //    77: iconst_0       
        //    78: ifeq            36
        //    81: aload_3         /* destination$iv$iv */
        //    82: aload           element$iv$iv
        //    84: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    89: pop            
        //    90: goto            36
        //    93: aload_3         /* destination$iv$iv */
        //    94: checkcast       Ljava/util/List;
        //    97: checkcast       Ljava/lang/Iterable;
        //   100: astore_1       
        //   101: nop            
        //   102: aload_1         /* $receiver$iv */
        //   103: astore_2       
        //   104: new             Lnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig$coloredInfo$$inlined$sortedBy$1;
        //   107: dup            
        //   108: invokespecial   net/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig$coloredInfo$$inlined$sortedBy$1.<init>:()V
        //   111: checkcast       Ljava/util/Comparator;
        //   114: astore_3       
        //   115: aload_2        
        //   116: aload_3        
        //   117: invokestatic    kotlin/collections/CollectionsKt.sortedWith:(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
        //   120: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lnet/ndrei/teslacorelib/inventory/ColoredItemHandlerInfo;>;
        //    StackMapTable: 00 04 FF 00 24 00 05 07 00 02 07 00 79 07 00 79 07 00 86 07 00 8C 00 00 FD 00 28 07 00 05 07 00 96 40 01 F9 00 0E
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
    public void addColoredInfo(@NotNull final String name, @NotNull final EnumDyeColor color, @NotNull final BoundingRectangle highlight) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* color */
        //     7: ldc             "color"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* highlight */
        //    13: ldc             "highlight"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_0         /* this */
        //    19: aload_1         /* name */
        //    20: aload_2         /* color */
        //    21: aload_3         /* highlight */
        //    22: aload_0         /* this */
        //    23: getfield        net/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig.information:Ljava/util/List;
        //    26: checkcast       Ljava/lang/Iterable;
        //    29: astore          4
        //    31: astore          16
        //    33: astore          15
        //    35: astore          14
        //    37: astore          13
        //    39: aload           $receiver$iv
        //    41: astore          5
        //    43: new             Ljava/util/ArrayList;
        //    46: dup            
        //    47: aload           $receiver$iv
        //    49: bipush          10
        //    51: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    54: invokespecial   java/util/ArrayList.<init>:(I)V
        //    57: checkcast       Ljava/util/Collection;
        //    60: astore          destination$iv$iv
        //    62: aload           $receiver$iv$iv
        //    64: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    69: astore          7
        //    71: aload           7
        //    73: invokeinterface java/util/Iterator.hasNext:()Z
        //    78: ifeq            124
        //    81: aload           7
        //    83: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    88: astore          item$iv$iv
        //    90: aload           destination$iv$iv
        //    92: aload           item$iv$iv
        //    94: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredItemHandlerInfo;
        //    97: astore          9
        //    99: astore          17
        //   101: aload           it
        //   103: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredItemHandlerInfo.getIndex:()I
        //   106: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   109: astore          18
        //   111: aload           17
        //   113: aload           18
        //   115: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   120: pop            
        //   121: goto            71
        //   124: aload           destination$iv$iv
        //   126: checkcast       Ljava/util/List;
        //   129: astore          17
        //   131: aload           13
        //   133: aload           14
        //   135: aload           15
        //   137: aload           16
        //   139: aload           17
        //   141: checkcast       Ljava/lang/Iterable;
        //   144: invokestatic    kotlin/collections/CollectionsKt.max:(Ljava/lang/Iterable;)Ljava/lang/Comparable;
        //   147: checkcast       Ljava/lang/Integer;
        //   150: dup            
        //   151: ifnull          160
        //   154: invokevirtual   java/lang/Integer.intValue:()I
        //   157: goto            162
        //   160: pop            
        //   161: iconst_0       
        //   162: bipush          10
        //   164: iadd           
        //   165: invokevirtual   net/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig.addColoredInfo:(Ljava/lang/String;Lnet/minecraft/item/EnumDyeColor;Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;I)V
        //   168: return         
        //    StackMapTable: 00 04 FF 00 47 00 11 07 00 02 07 00 C2 07 00 C4 07 00 9C 07 00 79 07 00 79 07 00 86 07 00 8C 00 00 00 00 00 07 00 02 07 00 C2 07 00 C4 07 00 9C 00 00 34 FF 00 23 00 12 07 00 02 07 00 C2 07 00 C4 07 00 9C 07 00 79 07 00 79 07 00 86 07 00 8C 00 00 00 00 00 07 00 02 07 00 C2 07 00 C4 07 00 9C 07 00 56 00 05 07 00 02 07 00 C2 07 00 C4 07 00 9C 07 00 CA FF 00 01 00 12 07 00 02 07 00 C2 07 00 C4 07 00 9C 07 00 79 07 00 79 07 00 86 07 00 8C 00 00 00 00 00 07 00 02 07 00 C2 07 00 C4 07 00 9C 07 00 56 00 05 07 00 02 07 00 C2 07 00 C4 07 00 9C 01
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
    public void addColoredInfo(@NotNull final String name, @NotNull final EnumDyeColor color, @NotNull final BoundingRectangle highlight, final int index) {
        Intrinsics.checkParameterIsNotNull((Object)name, "name");
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)highlight, "highlight");
        this.addColoredInfo(new ColoredItemHandlerInfo(name, color, highlight, index));
    }
    
    @Override
    public void addColoredInfo(@NotNull final ColoredItemHandlerInfo info) {
        Intrinsics.checkParameterIsNotNull((Object)info, "info");
        this.information.add(info);
    }
    
    @NotNull
    @Override
    public List<EnumFacing> getSidesForColor(@NotNull final EnumDyeColor color) {
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        List list;
        if (this.facesConfig.containsKey(color)) {
            if ((list = this.facesConfig.get(color)) == null) {
                list = CollectionsKt.emptyList();
            }
        }
        else {
            list = CollectionsKt.emptyList();
        }
        return list;
    }
    
    @Override
    public void setSidesForColor(@NotNull final EnumDyeColor color, @NotNull final List<? extends EnumFacing> sides) {
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)sides, "sides");
        this.facesConfig.put(color, CollectionsKt.toMutableList((Collection)sides));
        this.updated();
    }
    
    @NotNull
    public NBTTagList serializeNBT() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   net/minecraft/nbt/NBTTagList.<init>:()V
        //     7: astore_1        /* list */
        //     8: aload_0         /* this */
        //     9: getfield        net/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig.facesConfig:Ljava/util/HashMap;
        //    12: invokevirtual   java/util/HashMap.keySet:()Ljava/util/Set;
        //    15: dup            
        //    16: ldc             "this.facesConfig.keys"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: checkcast       Ljava/util/Collection;
        //    24: astore_3        /* $receiver$iv */
        //    25: aload_3         /* $receiver$iv */
        //    26: dup            
        //    27: ifnonnull       40
        //    30: new             Lkotlin/TypeCastException;
        //    33: dup            
        //    34: ldc             "null cannot be cast to non-null type java.util.Collection<T>"
        //    36: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    39: athrow         
        //    40: astore          thisCollection$iv
        //    42: aload           thisCollection$iv
        //    44: iconst_0       
        //    45: anewarray       Lnet/minecraft/item/EnumDyeColor;
        //    48: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //    53: dup            
        //    54: ifnonnull       68
        //    57: new             Lkotlin/TypeCastException;
        //    60: dup            
        //    61: ldc_w           "null cannot be cast to non-null type kotlin.Array<T>"
        //    64: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    67: athrow         
        //    68: checkcast       [Lnet/minecraft/item/EnumDyeColor;
        //    71: astore_2        /* keys */
        //    72: iconst_0       
        //    73: istore_3       
        //    74: aload_2         /* keys */
        //    75: arraylength    
        //    76: istore          4
        //    78: iload_3        
        //    79: iload           4
        //    81: if_icmpge       221
        //    84: new             Lnet/minecraft/nbt/NBTTagCompound;
        //    87: dup            
        //    88: invokespecial   net/minecraft/nbt/NBTTagCompound.<init>:()V
        //    91: astore          nbt
        //    93: aload           nbt
        //    95: ldc             "color"
        //    97: aload_2         /* keys */
        //    98: iload_3         /* k */
        //    99: aaload         
        //   100: dup            
        //   101: ldc_w           "keys[k]"
        //   104: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   107: invokevirtual   net/minecraft/item/EnumDyeColor.func_176765_a:()I
        //   110: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74768_a:(Ljava/lang/String;I)V
        //   113: new             Lnet/minecraft/nbt/NBTTagList;
        //   116: dup            
        //   117: invokespecial   net/minecraft/nbt/NBTTagList.<init>:()V
        //   120: astore          sides
        //   122: aload_0         /* this */
        //   123: getfield        net/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig.facesConfig:Ljava/util/HashMap;
        //   126: aload_2         /* keys */
        //   127: iload_3         /* k */
        //   128: aaload         
        //   129: invokevirtual   java/util/HashMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   132: dup            
        //   133: ifnonnull       139
        //   136: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   139: checkcast       Ljava/util/List;
        //   142: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   147: astore          8
        //   149: aload           8
        //   151: invokeinterface java/util/Iterator.hasNext:()Z
        //   156: ifeq            194
        //   159: aload           8
        //   161: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   166: checkcast       Lnet/minecraft/util/EnumFacing;
        //   169: astore          facing
        //   171: aload           sides
        //   173: new             Lnet/minecraft/nbt/NBTTagInt;
        //   176: dup            
        //   177: aload           facing
        //   179: invokevirtual   net/minecraft/util/EnumFacing.func_176745_a:()I
        //   182: invokespecial   net/minecraft/nbt/NBTTagInt.<init>:(I)V
        //   185: checkcast       Lnet/minecraft/nbt/NBTBase;
        //   188: invokevirtual   net/minecraft/nbt/NBTTagList.func_74742_a:(Lnet/minecraft/nbt/NBTBase;)V
        //   191: goto            149
        //   194: aload           nbt
        //   196: ldc             "sides"
        //   198: aload           sides
        //   200: checkcast       Lnet/minecraft/nbt/NBTBase;
        //   203: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74782_a:(Ljava/lang/String;Lnet/minecraft/nbt/NBTBase;)V
        //   206: aload_1         /* list */
        //   207: aload           nbt
        //   209: checkcast       Lnet/minecraft/nbt/NBTBase;
        //   212: invokevirtual   net/minecraft/nbt/NBTTagList.func_74742_a:(Lnet/minecraft/nbt/NBTBase;)V
        //   215: iinc            k, 1
        //   218: goto            78
        //   221: aload_1         /* list */
        //   222: areturn        
        //    StackMapTable: 00 07 FF 00 28 00 04 07 00 02 07 00 F3 00 07 00 86 00 01 07 00 86 FF 00 1B 00 05 07 00 02 07 00 F3 00 07 00 86 07 00 86 00 01 07 01 09 FF 00 09 00 05 07 00 02 07 00 F3 07 01 0B 01 01 00 00 FF 00 3C 00 07 07 00 02 07 00 F3 07 01 0B 01 01 07 01 0D 07 00 F3 00 01 07 00 05 FD 00 09 00 07 00 8C 2C FF 00 1A 00 05 07 00 02 07 00 F3 07 01 0B 01 01 00 00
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
    
    public void deserializeNBT(@NotNull final NBTTagList nbt) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "nbt"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: getfield        net/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig.facesConfig:Ljava/util/HashMap;
        //    11: invokevirtual   java/util/HashMap.clear:()V
        //    14: iconst_0       
        //    15: istore_2       
        //    16: aload_1         /* nbt */
        //    17: invokevirtual   net/minecraft/nbt/NBTTagList.func_74745_c:()I
        //    20: istore_3       
        //    21: iload_2        
        //    22: iload_3        
        //    23: if_icmpge       164
        //    26: aload_1         /* nbt */
        //    27: iload_2         /* i */
        //    28: invokevirtual   net/minecraft/nbt/NBTTagList.func_150305_b:(I)Lnet/minecraft/nbt/NBTTagCompound;
        //    31: astore          item
        //    33: aload           item
        //    35: ldc             "color"
        //    37: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74762_e:(Ljava/lang/String;)I
        //    40: invokestatic    net/minecraft/item/EnumDyeColor.func_176764_b:(I)Lnet/minecraft/item/EnumDyeColor;
        //    43: astore          color
        //    45: invokestatic    com/google/common/collect/Lists.newArrayList:()Ljava/util/ArrayList;
        //    48: astore          sides
        //    50: aload           item
        //    52: ldc             "sides"
        //    54: iconst_3       
        //    55: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_150295_c:(Ljava/lang/String;I)Lnet/minecraft/nbt/NBTTagList;
        //    58: astore          list
        //    60: iconst_0       
        //    61: aload           list
        //    63: invokevirtual   net/minecraft/nbt/NBTTagList.func_74745_c:()I
        //    66: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    69: checkcast       Ljava/lang/Iterable;
        //    72: astore          8
        //    74: nop            
        //    75: aload           $receiver$iv
        //    77: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    82: astore          9
        //    84: aload           9
        //    86: invokeinterface java/util/Iterator.hasNext:()Z
        //    91: ifeq            140
        //    94: aload           9
        //    96: checkcast       Lkotlin/collections/IntIterator;
        //    99: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //   102: istore          item$iv
        //   104: aload           sides
        //   106: checkcast       Ljava/util/Collection;
        //   109: iload           item$iv
        //   111: istore          11
        //   113: astore          14
        //   115: aload           list
        //   117: iload           it
        //   119: invokevirtual   net/minecraft/nbt/NBTTagList.func_186858_c:(I)I
        //   122: invokestatic    net/minecraft/util/EnumFacing.func_82600_a:(I)Lnet/minecraft/util/EnumFacing;
        //   125: astore          15
        //   127: aload           14
        //   129: aload           15
        //   131: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   136: pop            
        //   137: goto            84
        //   140: aload           sides
        //   142: checkcast       Ljava/util/Collection;
        //   145: pop            
        //   146: aload_0         /* this */
        //   147: getfield        net/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig.facesConfig:Ljava/util/HashMap;
        //   150: aload           color
        //   152: aload           sides
        //   154: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   157: pop            
        //   158: iinc            i, 1
        //   161: goto            21
        //   164: aload_0         /* this */
        //   165: invokevirtual   net/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig.updated:()V
        //   168: return         
        //    StackMapTable: 00 04 FD 00 15 01 01 FF 00 3E 00 0A 07 00 02 07 00 F3 01 01 07 01 0D 07 00 C4 07 00 81 07 00 F3 07 00 79 07 00 8C 00 00 37 FF 00 17 00 04 07 00 02 07 00 F3 01 01 00 00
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
    
    protected void updated() {
    }
    
    @Override
    public void removeColoredInfo(@NotNull final EnumDyeColor color) {
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        this.information.removeIf((Predicate<? super Object>)new SidedItemHandlerConfig$removeColoredInfo.SidedItemHandlerConfig$removeColoredInfo$1(color));
        this.facesConfig.remove(color);
        this.updated();
    }
    
    public final void setColorIndex(@NotNull final EnumDyeColor color, final int index) {
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        final Iterable $receiver$iv = this.information;
        for (final Object element$iv : $receiver$iv) {
            final ColoredItemHandlerInfo it = (ColoredItemHandlerInfo)element$iv;
            if (it.getColor() == color) {
                it.setIndex(index);
            }
        }
    }
    
    public SidedItemHandlerConfig() {
        this.facesConfig = new HashMap<EnumDyeColor, List<EnumFacing>>();
        this.information = new ArrayList<ColoredItemHandlerInfo>();
    }
}
