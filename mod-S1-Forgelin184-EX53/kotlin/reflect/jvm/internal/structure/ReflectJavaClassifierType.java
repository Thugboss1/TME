// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import kotlin.TypeCastException;
import java.lang.reflect.ParameterizedType;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import java.util.List;
import java.lang.reflect.TypeVariable;
import kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010 \u001a\u0004\u0018\u00010\b2\u0006\u0010!\u001a\u00020\"H\u0016R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006#" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/ReflectJavaClassifierType;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;", "reflectType", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Type;)V", "annotations", "", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotation;", "getAnnotations", "()Ljava/util/Collection;", "classifier", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifier;", "getClassifier", "()Lorg/jetbrains/kotlin/load/java/structure/JavaClassifier;", "classifierQualifiedName", "", "getClassifierQualifiedName", "()Ljava/lang/String;", "isDeprecatedInJavaDoc", "", "()Z", "isRaw", "presentableText", "getPresentableText", "getReflectType", "()Ljava/lang/reflect/Type;", "typeArguments", "", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;", "getTypeArguments", "()Ljava/util/List;", "findAnnotation", "fqName", "Lkotlin/reflect/jvm/internal/impl/name/FqName;", "descriptors.runtime" })
public final class ReflectJavaClassifierType extends ReflectJavaType implements JavaClassifierType
{
    @NotNull
    private final JavaClassifier classifier;
    @NotNull
    private final Type reflectType;
    
    @NotNull
    @Override
    public JavaClassifier getClassifier() {
        return this.classifier;
    }
    
    @NotNull
    @Override
    public String getClassifierQualifiedName() {
        throw new UnsupportedOperationException("Type not found: " + this.getReflectType());
    }
    
    @NotNull
    @Override
    public String getPresentableText() {
        return this.getReflectType().toString();
    }
    
    @Override
    public boolean isRaw() {
        final Type $this$with = this.getReflectType();
        final int n = 0;
        if ($this$with instanceof Class) {
            final TypeVariable[] typeParameters = ((Class)$this$with).getTypeParameters();
            Intrinsics.checkExpressionValueIsNotNull(typeParameters, "getTypeParameters()");
            if (typeParameters.length != 0) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    @Override
    public List<JavaType> getTypeArguments() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/structure/ReflectJavaClassifierType.getReflectType:()Ljava/lang/reflect/Type;
        //     4: invokestatic    kotlin/reflect/jvm/internal/structure/ReflectClassUtilKt.getParameterizedTypeArguments:(Ljava/lang/reflect/Type;)Ljava/util/List;
        //     7: checkcast       Ljava/lang/Iterable;
        //    10: astore_1       
        //    11: getstatic       kotlin/reflect/jvm/internal/structure/ReflectJavaType.Factory:Lkotlin/reflect/jvm/internal/structure/ReflectJavaType$Factory;
        //    14: astore_2       
        //    15: iconst_0       
        //    16: istore_3        /* $i$f$map */
        //    17: aload_1         /* $this$map$iv */
        //    18: astore          4
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: aload_1         /* $this$map$iv */
        //    25: bipush          10
        //    27: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    30: invokespecial   java/util/ArrayList.<init>:(I)V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore          destination$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$mapTo
        //    41: aload           $this$mapTo$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          7
        //    50: aload           7
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            104
        //    60: aload           7
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          item$iv$iv
        //    69: aload           destination$iv$iv
        //    71: aload           item$iv$iv
        //    73: checkcast       Ljava/lang/reflect/Type;
        //    76: astore          9
        //    78: astore          11
        //    80: iconst_0       
        //    81: istore          $i$a$-unknown-ReflectJavaClassifierType$typeArguments$1
        //    83: aload_2        
        //    84: aload           p1
        //    86: invokevirtual   kotlin/reflect/jvm/internal/structure/ReflectJavaType$Factory.create:(Ljava/lang/reflect/Type;)Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;
        //    89: astore          12
        //    91: aload           11
        //    93: aload           12
        //    95: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   100: pop            
        //   101: goto            50
        //   104: aload           destination$iv$iv
        //   106: checkcast       Ljava/util/List;
        //   109: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;>;
        //    StackMapTable: 00 02 FF 00 32 00 08 00 00 07 00 86 00 00 07 00 80 00 07 00 88 00 00 FF 00 35 00 06 00 00 00 00 00 07 00 80 00 00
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
    @Override
    public Collection<JavaAnnotation> getAnnotations() {
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @Nullable
    @Override
    public JavaAnnotation findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return null;
    }
    
    @Override
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }
    
    @NotNull
    public Type getReflectType() {
        return this.reflectType;
    }
    
    public ReflectJavaClassifierType(@NotNull final Type reflectType) {
        Intrinsics.checkParameterIsNotNull(reflectType, "reflectType");
        this.reflectType = reflectType;
        final ReflectJavaClassifierType $this$run = this;
        final int n = 0;
        final Type reflectType2;
        final Type type = reflectType2 = $this$run.getReflectType();
        JavaClassifier javaClassifier;
        if (reflectType2 instanceof Class) {
            javaClassifier = new ReflectJavaClass((Class<?>)type);
        }
        else if (reflectType2 instanceof TypeVariable) {
            javaClassifier = new ReflectJavaTypeParameter((TypeVariable<?>)type);
        }
        else {
            if (!(reflectType2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + type.getClass() + "): " + type);
            }
            final Type rawType = ((ParameterizedType)type).getRawType();
            if (rawType == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<*>");
            }
            javaClassifier = new ReflectJavaClass((Class<?>)rawType);
        }
        final JavaClassifier classifier = javaClassifier;
        this.classifier = classifier;
    }
}
