// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import java.lang.reflect.Member;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u0018" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/ReflectJavaMethod;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaMember;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;", "member", "Ljava/lang/reflect/Method;", "(Ljava/lang/reflect/Method;)V", "annotationParameterDefaultValue", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;", "getAnnotationParameterDefaultValue", "()Lorg/jetbrains/kotlin/load/java/structure/JavaAnnotationArgument;", "getMember", "()Ljava/lang/reflect/Method;", "returnType", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;", "getReturnType", "()Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;", "typeParameters", "", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaTypeParameter;", "getTypeParameters", "()Ljava/util/List;", "valueParameters", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter;", "getValueParameters", "descriptors.runtime" })
public final class ReflectJavaMethod extends ReflectJavaMember implements JavaMethod
{
    @NotNull
    private final Method member;
    
    @NotNull
    @Override
    public List<JavaValueParameter> getValueParameters() {
        final Type[] genericParameterTypes = this.getMember().getGenericParameterTypes();
        Intrinsics.checkExpressionValueIsNotNull(genericParameterTypes, "member.genericParameterTypes");
        final Annotation[][] parameterAnnotations = this.getMember().getParameterAnnotations();
        Intrinsics.checkExpressionValueIsNotNull(parameterAnnotations, "member.parameterAnnotations");
        return this.getValueParameters(genericParameterTypes, parameterAnnotations, this.getMember().isVarArgs());
    }
    
    @NotNull
    @Override
    public ReflectJavaType getReturnType() {
        final ReflectJavaType.Factory factory = ReflectJavaType.Factory;
        final Type genericReturnType = this.getMember().getGenericReturnType();
        Intrinsics.checkExpressionValueIsNotNull(genericReturnType, "member.genericReturnType");
        return factory.create(genericReturnType);
    }
    
    @Nullable
    @Override
    public JavaAnnotationArgument getAnnotationParameterDefaultValue() {
        final Object defaultValue = this.getMember().getDefaultValue();
        ReflectJavaAnnotationArgument create;
        if (defaultValue != null) {
            final Object it = defaultValue;
            final int n = 0;
            create = ReflectJavaAnnotationArgument.Factory.create(it, null);
        }
        else {
            create = null;
        }
        return create;
    }
    
    @NotNull
    @Override
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/structure/ReflectJavaMethod.getMember:()Ljava/lang/reflect/Method;
        //     4: invokevirtual   java/lang/reflect/Method.getTypeParameters:()[Ljava/lang/reflect/TypeVariable;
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
        //    69: istore          $i$a$-unknown-ReflectJavaMethod$typeParameters$1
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
        //    StackMapTable: 00 02 FF 00 2E 00 09 00 00 00 00 07 00 86 00 07 00 88 01 01 00 00 FF 00 33 00 05 00 00 00 00 07 00 86 00 00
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
    public Method getMember() {
        return this.member;
    }
    
    public ReflectJavaMethod(@NotNull final Method member) {
        Intrinsics.checkParameterIsNotNull(member, "member");
        this.member = member;
    }
    
    @Override
    public boolean getHasAnnotationParameterDefaultValue() {
        return JavaMethod.DefaultImpls.getHasAnnotationParameterDefaultValue(this);
    }
}
