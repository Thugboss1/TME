// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public final class ConstantValueFactory
{
    public static final ConstantValueFactory INSTANCE;
    
    @NotNull
    public final ArrayValue createArrayValue(@NotNull final List<? extends ConstantValue<?>> value, @NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        Intrinsics.checkParameterIsNotNull(type, "type");
        return new ArrayValue(value, (Function1<? super ModuleDescriptor, ? extends KotlinType>)new ConstantValueFactory$createArrayValue.ConstantValueFactory$createArrayValue$1(type));
    }
    
    @Nullable
    public final ConstantValue<?> createConstantValue(@Nullable final Object value) {
        return (value instanceof Byte) ? new ByteValue(((Number)value).byteValue()) : ((value instanceof Short) ? new ShortValue(((Number)value).shortValue()) : ((value instanceof Integer) ? new IntValue(((Number)value).intValue()) : ((value instanceof Long) ? new LongValue(((Number)value).longValue()) : ((value instanceof Character) ? new CharValue((char)value) : ((value instanceof Float) ? new FloatValue(((Number)value).floatValue()) : ((value instanceof Double) ? new DoubleValue(((Number)value).doubleValue()) : ((value instanceof Boolean) ? new BooleanValue((boolean)value) : ((value instanceof String) ? new StringValue((String)value) : ((value instanceof byte[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((byte[])value), PrimitiveType.BYTE) : ((value instanceof short[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((short[])value), PrimitiveType.SHORT) : ((value instanceof int[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((int[])value), PrimitiveType.INT) : ((value instanceof long[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((long[])value), PrimitiveType.LONG) : ((value instanceof char[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((char[])value), PrimitiveType.CHAR) : ((value instanceof float[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((float[])value), PrimitiveType.FLOAT) : ((value instanceof double[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((double[])value), PrimitiveType.DOUBLE) : ((value instanceof boolean[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((boolean[])value), PrimitiveType.BOOLEAN) : ((value == null) ? ((ConstantValue)new NullValue()) : null)))))))))))))))));
    }
    
    private final ArrayValue createArrayValue(final List<?> value, final PrimitiveType componentType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //     7: checkcast       Ljava/lang/Iterable;
        //    10: astore_3       
        //    11: aload_0         /* this */
        //    12: astore          4
        //    14: iconst_0       
        //    15: istore          $i$f$mapNotNull
        //    17: aload_3         /* $this$mapNotNull$iv */
        //    18: astore          6
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: invokespecial   java/util/ArrayList.<init>:()V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$mapNotNullTo
        //    35: aload           $this$mapNotNullTo$iv$iv
        //    37: astore          $this$forEach$iv$iv$iv
        //    39: iconst_0       
        //    40: istore          $i$f$forEach
        //    42: aload           $this$forEach$iv$iv$iv
        //    44: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    49: astore          11
        //    51: aload           11
        //    53: invokeinterface java/util/Iterator.hasNext:()Z
        //    58: ifeq            131
        //    61: aload           11
        //    63: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    68: astore          element$iv$iv$iv
        //    70: aload           element$iv$iv$iv
        //    72: astore          element$iv$iv
        //    74: iconst_0       
        //    75: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    77: aload           element$iv$iv
        //    79: astore          p1
        //    81: iconst_0       
        //    82: istore          $i$a$-unknown-ConstantValueFactory$createArrayValue$2
        //    84: aload           4
        //    86: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory;
        //    89: aload           p1
        //    91: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory.createConstantValue:(Ljava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //    94: dup            
        //    95: ifnull          126
        //    98: astore          17
        //   100: iconst_0       
        //   101: istore          18
        //   103: iconst_0       
        //   104: istore          19
        //   106: aload           17
        //   108: astore          it$iv$iv
        //   110: iconst_0       
        //   111: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   113: aload           destination$iv$iv
        //   115: aload           it$iv$iv
        //   117: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   122: pop            
        //   123: goto            127
        //   126: pop            
        //   127: nop            
        //   128: goto            51
        //   131: nop            
        //   132: aload           destination$iv$iv
        //   134: checkcast       Ljava/util/List;
        //   137: astore          24
        //   139: aload           24
        //   141: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory$createArrayValue$3;
        //   144: dup            
        //   145: aload_2         /* componentType */
        //   146: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory$createArrayValue$3.<init>:(Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;)V
        //   149: checkcast       Lkotlin/jvm/functions/Function1;
        //   152: astore          25
        //   154: astore          26
        //   156: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //   159: dup            
        //   160: aload           26
        //   162: aload           25
        //   164: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.<init>:(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
        //   167: areturn        
        //    Signature:
        //  (Ljava/util/List<*>;Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;)Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //    StackMapTable: 00 04 FF 00 33 00 0C 00 00 07 00 96 00 07 00 02 00 00 07 00 E7 00 00 00 07 00 ED 00 00 F7 00 4A 07 00 38 00 FF 00 03 00 08 00 00 07 00 96 00 00 00 00 07 00 E7 00 00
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
    
    private ConstantValueFactory() {
    }
    
    static {
        INSTANCE = new ConstantValueFactory();
    }
}
