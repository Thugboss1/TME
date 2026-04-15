// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import java.lang.reflect.Member;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0002\u0010\u0005R\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f¨\u0006\u0010" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/ReflectJavaConstructor;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaMember;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaConstructor;", "member", "Ljava/lang/reflect/Constructor;", "(Ljava/lang/reflect/Constructor;)V", "getMember", "()Ljava/lang/reflect/Constructor;", "typeParameters", "", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaTypeParameter;", "getTypeParameters", "()Ljava/util/List;", "valueParameters", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter;", "getValueParameters", "descriptors.runtime" })
public final class ReflectJavaConstructor extends ReflectJavaMember implements JavaConstructor
{
    @NotNull
    private final Constructor<?> member;
    
    @NotNull
    @Override
    public List<JavaValueParameter> getValueParameters() {
        final Type[] genericParameterTypes;
        final Type[] types = genericParameterTypes = this.getMember().getGenericParameterTypes();
        Intrinsics.checkExpressionValueIsNotNull(genericParameterTypes, "types");
        if (genericParameterTypes.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        final Class<?> declaringClass;
        final Class klass = declaringClass = this.getMember().getDeclaringClass();
        Intrinsics.checkExpressionValueIsNotNull(declaringClass, "klass");
        final Type[] realTypes = (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(klass.getModifiers())) ? ArraysKt___ArraysJvmKt.copyOfRange(types, 1, types.length) : types;
        final Annotation[][] annotations = this.getMember().getParameterAnnotations();
        if (annotations.length < realTypes.length) {
            throw new IllegalStateException("Illegal generic signature: " + this.getMember());
        }
        Annotation[][] array;
        if (annotations.length > realTypes.length) {
            final Annotation[][] value = annotations;
            Intrinsics.checkExpressionValueIsNotNull(value, "annotations");
            array = ArraysKt___ArraysJvmKt.copyOfRange(value, annotations.length - realTypes.length, annotations.length);
        }
        else {
            array = annotations;
        }
        final Annotation[][] realAnnotations = array;
        final Type[] array2 = realTypes;
        Intrinsics.checkExpressionValueIsNotNull(array2, "realTypes");
        final Annotation[][] array3 = realAnnotations;
        Intrinsics.checkExpressionValueIsNotNull(array3, "realAnnotations");
        return this.getValueParameters(array2, array3, this.getMember().isVarArgs());
    }
    
    @NotNull
    @Override
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/structure/ReflectJavaConstructor.getMember:()Ljava/lang/reflect/Constructor;
        //     4: invokevirtual   java/lang/reflect/Constructor.getTypeParameters:()[Ljava/lang/reflect/TypeVariable;
        //     7: dup            
        //     8: ldc             "member.typeParameters"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: astore_1        /* $this$map$iv */
        //    14: iconst_0       
        //    15: istore_2        /* $i$f$map */
        //    16: aload_1         /* $this$map$iv */
        //    17: astore_3       
        //    18: new             Ljava/util/ArrayList;
        //    21: dup            
        //    22: aload_1         /* $this$map$iv */
        //    23: arraylength    
        //    24: invokespecial   java/util/ArrayList.<init>:(I)V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$mapTo
        //    35: aload_3         /* $this$mapTo$iv$iv */
        //    36: astore          6
        //    38: aload           6
        //    40: arraylength    
        //    41: istore          7
        //    43: iconst_0       
        //    44: istore          8
        //    46: iload           8
        //    48: iload           7
        //    50: if_icmpge       98
        //    53: aload           6
        //    55: iload           8
        //    57: aaload         
        //    58: astore          item$iv$iv
        //    60: aload           destination$iv$iv
        //    62: aload           item$iv$iv
        //    64: astore          10
        //    66: astore          12
        //    68: iconst_0       
        //    69: istore          $i$a$-unknown-ReflectJavaConstructor$typeParameters$1
        //    71: new             Lkotlin/reflect/jvm/internal/structure/ReflectJavaTypeParameter;
        //    74: dup            
        //    75: aload           p1
        //    77: invokespecial   kotlin/reflect/jvm/internal/structure/ReflectJavaTypeParameter.<init>:(Ljava/lang/reflect/TypeVariable;)V
        //    80: astore          13
        //    82: aload           12
        //    84: aload           13
        //    86: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    91: pop            
        //    92: iinc            8, 1
        //    95: goto            46
        //    98: aload           destination$iv$iv
        //   100: checkcast       Ljava/util/List;
        //   103: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lkotlin/reflect/jvm/internal/structure/ReflectJavaTypeParameter;>;
        //    StackMapTable: 00 02 FF 00 2E 00 09 00 00 00 00 07 00 92 00 07 00 94 01 01 00 00 FF 00 33 00 05 00 00 00 00 07 00 92 00 00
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
    public Constructor<?> getMember() {
        return this.member;
    }
    
    public ReflectJavaConstructor(@NotNull final Constructor<?> member) {
        Intrinsics.checkParameterIsNotNull(member, "member");
        this.member = member;
    }
}
