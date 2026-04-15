// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.AnnotatedElement;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.TypeVariable;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0011\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006 " }, d2 = { "Lkotlin/reflect/jvm/internal/structure/ReflectJavaTypeParameter;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaElement;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotationOwner;", "typeVariable", "Ljava/lang/reflect/TypeVariable;", "(Ljava/lang/reflect/TypeVariable;)V", "element", "Ljava/lang/reflect/AnnotatedElement;", "element$annotations", "()V", "getElement", "()Ljava/lang/reflect/AnnotatedElement;", "name", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "getName", "()Lorg/jetbrains/kotlin/name/Name;", "getTypeVariable", "()Ljava/lang/reflect/TypeVariable;", "upperBounds", "", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaClassifierType;", "getUpperBounds", "()Ljava/util/List;", "equals", "", "other", "", "hashCode", "", "toString", "", "descriptors.runtime" })
public final class ReflectJavaTypeParameter extends ReflectJavaElement implements JavaTypeParameter, ReflectJavaAnnotationOwner
{
    @NotNull
    private final TypeVariable<?> typeVariable;
    
    @NotNull
    @Override
    public List<ReflectJavaClassifierType> getUpperBounds() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/structure/ReflectJavaTypeParameter.typeVariable:Ljava/lang/reflect/TypeVariable;
        //     4: invokeinterface java/lang/reflect/TypeVariable.getBounds:()[Ljava/lang/reflect/Type;
        //     9: dup            
        //    10: ldc             "typeVariable.bounds"
        //    12: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    15: astore_2        /* $this$map$iv */
        //    16: iconst_0       
        //    17: istore_3        /* $i$f$map */
        //    18: aload_2         /* $this$map$iv */
        //    19: astore          4
        //    21: new             Ljava/util/ArrayList;
        //    24: dup            
        //    25: aload_2         /* $this$map$iv */
        //    26: arraylength    
        //    27: invokespecial   java/util/ArrayList.<init>:(I)V
        //    30: checkcast       Ljava/util/Collection;
        //    33: astore          destination$iv$iv
        //    35: iconst_0       
        //    36: istore          $i$f$mapTo
        //    38: aload           $this$mapTo$iv$iv
        //    40: astore          7
        //    42: aload           7
        //    44: arraylength    
        //    45: istore          8
        //    47: iconst_0       
        //    48: istore          9
        //    50: iload           9
        //    52: iload           8
        //    54: if_icmpge       102
        //    57: aload           7
        //    59: iload           9
        //    61: aaload         
        //    62: astore          item$iv$iv
        //    64: aload           destination$iv$iv
        //    66: aload           item$iv$iv
        //    68: astore          11
        //    70: astore          13
        //    72: iconst_0       
        //    73: istore          $i$a$-unknown-ReflectJavaTypeParameter$upperBounds$bounds$1
        //    75: new             Lkotlin/reflect/jvm/internal/structure/ReflectJavaClassifierType;
        //    78: dup            
        //    79: aload           p1
        //    81: invokespecial   kotlin/reflect/jvm/internal/structure/ReflectJavaClassifierType.<init>:(Ljava/lang/reflect/Type;)V
        //    84: astore          14
        //    86: aload           13
        //    88: aload           14
        //    90: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    95: pop            
        //    96: iinc            9, 1
        //    99: goto            50
        //   102: aload           destination$iv$iv
        //   104: checkcast       Ljava/util/List;
        //   107: astore_1        /* bounds */
        //   108: aload_1         /* bounds */
        //   109: invokestatic    kotlin/collections/CollectionsKt.singleOrNull:(Ljava/util/List;)Ljava/lang/Object;
        //   112: checkcast       Lkotlin/reflect/jvm/internal/structure/ReflectJavaClassifierType;
        //   115: dup            
        //   116: ifnull          125
        //   119: invokevirtual   kotlin/reflect/jvm/internal/structure/ReflectJavaClassifierType.getReflectType:()Ljava/lang/reflect/Type;
        //   122: goto            127
        //   125: pop            
        //   126: aconst_null    
        //   127: ldc             Ljava/lang/Object;.class
        //   129: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   132: ifeq            139
        //   135: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   138: areturn        
        //   139: aload_1         /* bounds */
        //   140: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lkotlin/reflect/jvm/internal/structure/ReflectJavaClassifierType;>;
        //    StackMapTable: 00 05 FF 00 32 00 0A 00 00 00 00 00 07 00 4B 00 07 00 4D 01 01 00 00 FF 00 33 00 06 00 00 00 00 00 07 00 4B 00 00 FF 00 16 00 02 00 07 00 58 00 01 07 00 4F 41 07 00 64 0B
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
    
    @Nullable
    @Override
    public AnnotatedElement getElement() {
        TypeVariable<?> typeVariable;
        if (!((typeVariable = this.typeVariable) instanceof AnnotatedElement)) {
            typeVariable = null;
        }
        return typeVariable;
    }
    
    @NotNull
    @Override
    public Name getName() {
        final Name identifier = Name.identifier(this.typeVariable.getName());
        Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(typeVariable.name)");
        return identifier;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ReflectJavaTypeParameter && Intrinsics.areEqual(this.typeVariable, ((ReflectJavaTypeParameter)other).typeVariable);
    }
    
    @Override
    public int hashCode() {
        return this.typeVariable.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getName() + ": " + this.typeVariable;
    }
    
    public ReflectJavaTypeParameter(@NotNull final TypeVariable<?> typeVariable) {
        Intrinsics.checkParameterIsNotNull(typeVariable, "typeVariable");
        this.typeVariable = typeVariable;
    }
    
    @NotNull
    @Override
    public List<ReflectJavaAnnotation> getAnnotations() {
        return DefaultImpls.getAnnotations(this);
    }
    
    @Override
    public boolean isDeprecatedInJavaDoc() {
        return DefaultImpls.isDeprecatedInJavaDoc(this);
    }
    
    @Nullable
    @Override
    public ReflectJavaAnnotation findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return DefaultImpls.findAnnotation(this, fqName);
    }
}
