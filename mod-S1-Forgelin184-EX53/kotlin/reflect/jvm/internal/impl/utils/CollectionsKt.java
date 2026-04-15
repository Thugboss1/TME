// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.utils;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.HashSet;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public final class CollectionsKt
{
    @NotNull
    public static final <K> Map<K, Integer> mapToIndex(@NotNull final Iterable<? extends K> $this$mapToIndex) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$mapToIndex"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: new             Ljava/util/LinkedHashMap;
        //     9: dup            
        //    10: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    13: astore_1        /* map */
        //    14: iconst_0       
        //    15: istore_2       
        //    16: aload_0         /* $this$mapToIndex */
        //    17: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    22: astore          4
        //    24: aload           4
        //    26: invokeinterface java/util/Iterator.hasNext:()Z
        //    31: ifeq            63
        //    34: aload           4
        //    36: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    41: astore_3        /* k */
        //    42: aload_1         /* map */
        //    43: checkcast       Ljava/util/Map;
        //    46: aload_3         /* k */
        //    47: iload_2         /* index */
        //    48: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    51: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    56: pop            
        //    57: iinc            index, 1
        //    60: goto            24
        //    63: aload_1         /* map */
        //    64: checkcast       Ljava/util/Map;
        //    67: areturn        
        //    Signature:
        //  <K:Ljava/lang/Object;>(Ljava/lang/Iterable<+TK;>;)Ljava/util/Map<TK;Ljava/lang/Integer;>;
        //    StackMapTable: 00 02 FF 00 18 00 05 00 07 00 12 01 00 07 00 1E 00 00 F8 00 26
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
    
    public static final <T> void addIfNotNull(@NotNull final Collection<T> $this$addIfNotNull, @Nullable final T t) {
        Intrinsics.checkParameterIsNotNull($this$addIfNotNull, "$this$addIfNotNull");
        if (t != null) {
            $this$addIfNotNull.add(t);
        }
    }
    
    @NotNull
    public static final <K, V> HashMap<K, V> newHashMapWithExpectedSize(final int expectedSize) {
        return new HashMap<K, V>(capacity(expectedSize));
    }
    
    @NotNull
    public static final <E> HashSet<E> newHashSetWithExpectedSize(final int expectedSize) {
        return new HashSet<E>(capacity(expectedSize));
    }
    
    @NotNull
    public static final <E> LinkedHashSet<E> newLinkedHashSetWithExpectedSize(final int expectedSize) {
        return new LinkedHashSet<E>(capacity(expectedSize));
    }
    
    private static final int capacity(final int expectedSize) {
        return (expectedSize < 3) ? 3 : (expectedSize + expectedSize / 3 + 1);
    }
    
    @NotNull
    public static final <T> List<T> compact(@NotNull final ArrayList<T> $this$compact) {
        Intrinsics.checkParameterIsNotNull($this$compact, "$this$compact");
        return switch ($this$compact.size()) {
            case 0 -> CollectionsKt__CollectionsKt.emptyList();
            case 1 -> CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt___CollectionsKt.first((List<? extends T>)$this$compact));
            default -> {
                final ArrayList $this$apply = $this$compact;
                final int n = 0;
                $this$apply.trimToSize();
                yield $this$compact;
            }
        };
    }
}
