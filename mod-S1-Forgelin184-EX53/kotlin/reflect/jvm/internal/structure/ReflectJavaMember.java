// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import java.util.List;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.TypeCastException;
import java.lang.reflect.AnnotatedElement;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Member;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0096\u0002J=\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\"0\"2\u0006\u0010&\u001a\u00020\u001bH\u0004¢\u0006\u0002\u0010'J\b\u0010(\u001a\u00020\u0013H\u0016J\b\u0010)\u001a\u00020*H\u0016R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006+" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/ReflectJavaMember;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaElement;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotationOwner;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaModifierListOwner;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMember;", "()V", "containingClass", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaClass;", "getContainingClass", "()Lkotlin/reflect/jvm/internal/structure/ReflectJavaClass;", "element", "Ljava/lang/reflect/AnnotatedElement;", "getElement", "()Ljava/lang/reflect/AnnotatedElement;", "member", "Ljava/lang/reflect/Member;", "getMember", "()Ljava/lang/reflect/Member;", "modifiers", "", "getModifiers", "()I", "name", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "getName", "()Lorg/jetbrains/kotlin/name/Name;", "equals", "", "other", "", "getValueParameters", "", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter;", "parameterTypes", "", "Ljava/lang/reflect/Type;", "parameterAnnotations", "", "isVararg", "([Ljava/lang/reflect/Type;[[Ljava/lang/annotation/Annotation;Z)Ljava/util/List;", "hashCode", "toString", "", "descriptors.runtime" })
public abstract class ReflectJavaMember extends ReflectJavaElement implements JavaMember, ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner
{
    @NotNull
    public abstract Member getMember();
    
    @NotNull
    @Override
    public AnnotatedElement getElement() {
        final Member member = this.getMember();
        if (member == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        }
        return (AnnotatedElement)member;
    }
    
    @Override
    public int getModifiers() {
        return this.getMember().getModifiers();
    }
    
    @NotNull
    @Override
    public Name getName() {
        final String name = this.getMember().getName();
        if (name != null) {
            final String it = name;
            final int n = 0;
            final Name name2;
            if ((name2 = Name.identifier(it)) != null) {
                return name2;
            }
        }
        Name name2;
        Intrinsics.checkExpressionValueIsNotNull(name2 = SpecialNames.NO_NAME_PROVIDED, "SpecialNames.NO_NAME_PROVIDED");
        return name2;
    }
    
    @NotNull
    @Override
    public ReflectJavaClass getContainingClass() {
        final Class<?> declaringClass = this.getMember().getDeclaringClass();
        Intrinsics.checkExpressionValueIsNotNull(declaringClass, "member.declaringClass");
        return new ReflectJavaClass(declaringClass);
    }
    
    @NotNull
    protected final List<JavaValueParameter> getValueParameters(@NotNull final Type[] parameterTypes, @NotNull final Annotation[][] parameterAnnotations, final boolean isVararg) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "parameterTypes"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* parameterAnnotations */
        //     7: ldc             "parameterAnnotations"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: new             Ljava/util/ArrayList;
        //    15: dup            
        //    16: aload_1         /* parameterTypes */
        //    17: arraylength    
        //    18: invokespecial   java/util/ArrayList.<init>:(I)V
        //    21: astore          result
        //    23: getstatic       kotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader.INSTANCE:Lkotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader;
        //    26: aload_0         /* this */
        //    27: invokevirtual   kotlin/reflect/jvm/internal/structure/ReflectJavaMember.getMember:()Ljava/lang/reflect/Member;
        //    30: invokevirtual   kotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader.loadParameterNames:(Ljava/lang/reflect/Member;)Ljava/util/List;
        //    33: astore          names
        //    35: aload           names
        //    37: dup            
        //    38: ifnull          52
        //    41: invokeinterface java/util/List.size:()I
        //    46: aload_1         /* parameterTypes */
        //    47: arraylength    
        //    48: isub           
        //    49: goto            54
        //    52: pop            
        //    53: iconst_0       
        //    54: istore          shift
        //    56: iconst_0       
        //    57: istore          7
        //    59: aload_1         /* parameterTypes */
        //    60: arraylength    
        //    61: istore          8
        //    63: iload           7
        //    65: iload           8
        //    67: if_icmpge       269
        //    70: getstatic       kotlin/reflect/jvm/internal/structure/ReflectJavaType.Factory:Lkotlin/reflect/jvm/internal/structure/ReflectJavaType$Factory;
        //    73: aload_1         /* parameterTypes */
        //    74: iload           i
        //    76: aaload         
        //    77: invokevirtual   kotlin/reflect/jvm/internal/structure/ReflectJavaType$Factory.create:(Ljava/lang/reflect/Type;)Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;
        //    80: astore          type
        //    82: aload           names
        //    84: dup            
        //    85: ifnull          216
        //    88: astore          11
        //    90: iconst_0       
        //    91: istore          12
        //    93: iconst_0       
        //    94: istore          13
        //    96: aload           11
        //    98: astore          $this$run
        //   100: iconst_0       
        //   101: istore          $i$a$-run-ReflectJavaMember$getValueParameters$name$1
        //   103: aload           $this$run
        //   105: iload           i
        //   107: iload           shift
        //   109: iadd           
        //   110: invokestatic    kotlin/collections/CollectionsKt.getOrNull:(Ljava/util/List;I)Ljava/lang/Object;
        //   113: checkcast       Ljava/lang/String;
        //   116: dup            
        //   117: ifnull          123
        //   120: goto            212
        //   123: pop            
        //   124: new             Ljava/lang/StringBuilder;
        //   127: dup            
        //   128: invokespecial   java/lang/StringBuilder.<init>:()V
        //   131: ldc             "No parameter with index "
        //   133: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   136: iload           i
        //   138: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   141: bipush          43
        //   143: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   146: iload           shift
        //   148: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   151: ldc             " (name="
        //   153: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   156: aload_0         /* this */
        //   157: invokevirtual   kotlin/reflect/jvm/internal/structure/ReflectJavaMember.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   160: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   163: ldc             " type="
        //   165: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   168: aload           type
        //   170: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   173: ldc             ") in "
        //   175: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   178: aload           $this$run
        //   180: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   183: ldc             "@ReflectJavaMember"
        //   185: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   188: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   191: astore          16
        //   193: iconst_0       
        //   194: istore          17
        //   196: new             Ljava/lang/IllegalStateException;
        //   199: dup            
        //   200: aload           16
        //   202: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   205: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   208: checkcast       Ljava/lang/Throwable;
        //   211: athrow         
        //   212: nop            
        //   213: goto            218
        //   216: pop            
        //   217: aconst_null    
        //   218: astore          name
        //   220: iload_3         /* isVararg */
        //   221: ifeq            237
        //   224: iload           i
        //   226: aload_1         /* parameterTypes */
        //   227: invokestatic    kotlin/collections/ArraysKt.getLastIndex:([Ljava/lang/Object;)I
        //   230: if_icmpne       237
        //   233: iconst_1       
        //   234: goto            238
        //   237: iconst_0       
        //   238: istore          isParamVararg
        //   240: aload           result
        //   242: new             Lkotlin/reflect/jvm/internal/structure/ReflectJavaValueParameter;
        //   245: dup            
        //   246: aload           type
        //   248: aload_2         /* parameterAnnotations */
        //   249: iload           i
        //   251: aaload         
        //   252: aload           name
        //   254: iload           isParamVararg
        //   256: invokespecial   kotlin/reflect/jvm/internal/structure/ReflectJavaValueParameter.<init>:(Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;[Ljava/lang/annotation/Annotation;Ljava/lang/String;Z)V
        //   259: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   262: pop            
        //   263: iinc            i, 1
        //   266: goto            63
        //   269: aload           result
        //   271: checkcast       Ljava/util/List;
        //   274: areturn        
        //    Signature:
        //  ([Ljava/lang/reflect/Type;[[Ljava/lang/annotation/Annotation;Z)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter;>;
        //    StackMapTable: 00 0A FF 00 34 00 06 07 00 02 07 00 96 07 00 98 01 07 00 82 07 00 91 00 01 07 00 91 41 01 FE 00 08 01 01 01 FF 00 3B 00 0F 07 00 02 00 00 00 00 00 01 01 00 07 00 9A 00 00 00 00 07 00 91 00 01 07 00 AC FF 00 58 00 0A 07 00 02 07 00 96 07 00 98 01 07 00 82 07 00 91 01 01 01 07 00 9A 00 01 07 00 AC 43 07 00 91 41 07 00 AC FC 00 12 07 00 AC 40 01 FF 00 1E 00 05 00 00 00 00 07 00 82 00 00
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
    public boolean equals(@Nullable final Object other) {
        return other instanceof ReflectJavaMember && Intrinsics.areEqual(this.getMember(), ((ReflectJavaMember)other).getMember());
    }
    
    @Override
    public int hashCode() {
        return this.getMember().hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getName() + ": " + this.getMember();
    }
    
    @NotNull
    @Override
    public List<ReflectJavaAnnotation> getAnnotations() {
        return ReflectJavaAnnotationOwner.DefaultImpls.getAnnotations(this);
    }
    
    @Nullable
    @Override
    public ReflectJavaAnnotation findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return ReflectJavaAnnotationOwner.DefaultImpls.findAnnotation(this, fqName);
    }
    
    @Override
    public boolean isDeprecatedInJavaDoc() {
        return ReflectJavaAnnotationOwner.DefaultImpls.isDeprecatedInJavaDoc(this);
    }
    
    @Override
    public boolean isAbstract() {
        return ReflectJavaModifierListOwner.DefaultImpls.isAbstract(this);
    }
    
    @Override
    public boolean isStatic() {
        return ReflectJavaModifierListOwner.DefaultImpls.isStatic(this);
    }
    
    @Override
    public boolean isFinal() {
        return ReflectJavaModifierListOwner.DefaultImpls.isFinal(this);
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        return ReflectJavaModifierListOwner.DefaultImpls.getVisibility(this);
    }
}
