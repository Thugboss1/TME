// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.utils;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import kotlin.collections.CollectionsKt;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000,\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a5\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0004\"\u0002H\u0002¢\u0006\u0002\u0010\u0005\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\b\u001a\u0012\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e" }, d2 = { "alsoAdd", "", "E", "thing", "", "(Ljava/util/List;[Ljava/lang/Object;)Ljava/util/List;", "getHeldItem", "Lnet/minecraft/item/ItemStack;", "Lnet/minecraft/entity/player/EntityPlayer;", "hasPath", "", "Lnet/minecraft/nbt/NBTTagCompound;", "path", "", "tesla-core-lib" })
public final class KotlinmagicKt
{
    @NotNull
    public static final <E> List<E> alsoAdd(@NotNull final List<E> $receiver, @NotNull final E... thing) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)thing, "thing");
        final List it = $receiver;
        CollectionsKt.addAll((Collection)it, (Object[])thing);
        return $receiver;
    }
    
    @NotNull
    public static final ItemStack getHeldItem(@NotNull final EntityPlayer $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        final EnumHand func_184600_cs = $receiver.func_184600_cs();
        if (func_184600_cs != null) {
            switch (KotlinmagicKt$WhenMappings.$EnumSwitchMapping$0[func_184600_cs.ordinal()]) {
                case 1: {
                    final ItemStack itemStack;
                    Intrinsics.checkExpressionValueIsNotNull((Object)(itemStack = $receiver.func_184592_cb()), "this.heldItemOffhand");
                    return itemStack;
                }
            }
        }
        ItemStack itemStack;
        Intrinsics.checkExpressionValueIsNotNull((Object)(itemStack = $receiver.func_184614_ca()), "this.heldItemMainhand");
        return itemStack;
    }
    
    public static final boolean hasPath(@NotNull final NBTTagCompound $receiver, @NotNull final String path) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$receiver"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* path */
        //     7: ldc             "path"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* path */
        //    13: checkcast       Ljava/lang/CharSequence;
        //    16: iconst_1       
        //    17: newarray        C
        //    19: dup            
        //    20: iconst_0       
        //    21: bipush          46
        //    23: castore        
        //    24: iconst_0       
        //    25: iconst_0       
        //    26: bipush          6
        //    28: aconst_null    
        //    29: invokestatic    kotlin/text/StringsKt.split$default:(Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;
        //    32: checkcast       Ljava/lang/Iterable;
        //    35: astore_2       
        //    36: nop            
        //    37: aload_0         /* $receiver */
        //    38: astore_3        /* accumulator$iv */
        //    39: aload_2         /* $receiver$iv */
        //    40: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    45: astore          4
        //    47: aload           4
        //    49: invokeinterface java/util/Iterator.hasNext:()Z
        //    54: ifeq            123
        //    57: aload           4
        //    59: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    64: astore          element$iv
        //    66: aload_3         /* accumulator$iv */
        //    67: aload           element$iv
        //    69: checkcast       Ljava/lang/String;
        //    72: astore          6
        //    74: checkcast       Lnet/minecraft/nbt/NBTBase;
        //    77: astore          nbt
        //    79: aload           nbt
        //    81: ifnull          118
        //    84: aload           nbt
        //    86: instanceof      Lnet/minecraft/nbt/NBTTagCompound;
        //    89: ifeq            118
        //    92: aload           nbt
        //    94: checkcast       Lnet/minecraft/nbt/NBTTagCompound;
        //    97: aload           item
        //    99: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74764_b:(Ljava/lang/String;)Z
        //   102: ifeq            118
        //   105: aload           nbt
        //   107: checkcast       Lnet/minecraft/nbt/NBTTagCompound;
        //   110: aload           item
        //   112: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74781_a:(Ljava/lang/String;)Lnet/minecraft/nbt/NBTBase;
        //   115: goto            119
        //   118: aconst_null    
        //   119: astore_3        /* accumulator$iv */
        //   120: goto            47
        //   123: aload_3         /* accumulator$iv */
        //   124: ifnull          131
        //   127: iconst_1       
        //   128: goto            132
        //   131: iconst_0       
        //   132: ireturn        
        //    StackMapTable: 00 06 FE 00 2F 07 00 62 07 00 04 07 00 68 FE 00 46 07 00 04 07 00 72 07 00 74 40 07 00 74 F8 00 03 07 40 01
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
}
