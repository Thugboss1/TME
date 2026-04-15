// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.lang.reflect.Method;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Collection;
import kotlin.sequences.Sequence;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.List;
import java.lang.reflect.AnnotatedElement;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0011\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0002\u0010\u0007J\u0013\u00108\u001a\u00020\u001b2\b\u00109\u001a\u0004\u0018\u00010:H\u0096\u0002J\u0012\u0010;\u001a\u0004\u0018\u00010\u00002\u0006\u0010*\u001a\u00020\u0018H\u0016J\b\u0010<\u001a\u00020'H\u0016J\u0010\u0010=\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u00020AH\u0016R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\fR\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0012\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\u0004\u0018\u00010 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\fR\u0014\u0010&\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0016\u0010-\u001a\u0004\u0018\u00010\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001a\u00100\u001a\b\u0012\u0004\u0012\u000202018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002060\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\f¨\u0006B" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/ReflectJavaClass;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaElement;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotationOwner;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaModifierListOwner;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;", "klass", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "constructors", "", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaConstructor;", "getConstructors", "()Ljava/util/List;", "element", "getElement", "()Ljava/lang/Class;", "fields", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaField;", "getFields", "fqName", "Lkotlin/reflect/jvm/internal/impl/name/FqName;", "getFqName", "()Lorg/jetbrains/kotlin/name/FqName;", "innerClassNames", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "getInnerClassNames", "isAnnotationType", "", "()Z", "isEnum", "isInterface", "lightClassOriginKind", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/LightClassOriginKind;", "getLightClassOriginKind", "()Lorg/jetbrains/kotlin/load/java/structure/LightClassOriginKind;", "methods", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaMethod;", "getMethods", "modifiers", "", "getModifiers", "()I", "name", "getName", "()Lorg/jetbrains/kotlin/name/Name;", "outerClass", "getOuterClass", "()Lkotlin/reflect/jvm/internal/structure/ReflectJavaClass;", "supertypes", "", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;", "getSupertypes", "()Ljava/util/Collection;", "typeParameters", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaTypeParameter;", "getTypeParameters", "equals", "other", "", "findInnerClass", "hashCode", "isEnumValuesOrValueOf", "method", "Ljava/lang/reflect/Method;", "toString", "", "descriptors.runtime" })
public final class ReflectJavaClass extends ReflectJavaElement implements JavaClass, ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner
{
    private final Class<?> klass;
    
    @NotNull
    @Override
    public Class<?> getElement() {
        return this.klass;
    }
    
    @Override
    public int getModifiers() {
        return this.klass.getModifiers();
    }
    
    @NotNull
    @Override
    public List<Name> getInnerClassNames() {
        final Class<?>[] declaredClasses = this.klass.getDeclaredClasses();
        Intrinsics.checkExpressionValueIsNotNull(declaredClasses, "klass.declaredClasses");
        return (List<Name>)SequencesKt___SequencesKt.toList((Sequence<?>)SequencesKt___SequencesKt.mapNotNull((Sequence<?>)SequencesKt___SequencesKt.filterNot((Sequence<?>)ArraysKt___ArraysKt.asSequence(declaredClasses), (Function1<? super Object, Boolean>)ReflectJavaClass$innerClassNames.ReflectJavaClass$innerClassNames$1.INSTANCE), (Function1<? super Object, ?>)ReflectJavaClass$innerClassNames.ReflectJavaClass$innerClassNames$2.INSTANCE));
    }
    
    @NotNull
    @Override
    public FqName getFqName() {
        final FqName singleFqName = ReflectClassUtilKt.getClassId(this.klass).asSingleFqName();
        Intrinsics.checkExpressionValueIsNotNull(singleFqName, "klass.classId.asSingleFqName()");
        return singleFqName;
    }
    
    @Nullable
    @Override
    public ReflectJavaClass getOuterClass() {
        final Class<?> declaringClass = this.klass.getDeclaringClass();
        ReflectJavaClass reflectJavaClass;
        if (declaringClass != null) {
            final Class p1 = declaringClass;
            final int n = 0;
            reflectJavaClass = new ReflectJavaClass(p1);
        }
        else {
            reflectJavaClass = null;
        }
        return reflectJavaClass;
    }
    
    @NotNull
    @Override
    public Collection<JavaClassifierType> getSupertypes() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/structure/ReflectJavaClass.klass:Ljava/lang/Class;
        //     4: ldc             Ljava/lang/Object;.class
        //     6: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //     9: ifeq            19
        //    12: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    15: checkcast       Ljava/util/Collection;
        //    18: areturn        
        //    19: new             Lkotlin/jvm/internal/SpreadBuilder;
        //    22: dup            
        //    23: iconst_2       
        //    24: invokespecial   kotlin/jvm/internal/SpreadBuilder.<init>:(I)V
        //    27: dup            
        //    28: aload_0         /* this */
        //    29: getfield        kotlin/reflect/jvm/internal/structure/ReflectJavaClass.klass:Ljava/lang/Class;
        //    32: invokevirtual   java/lang/Class.getGenericSuperclass:()Ljava/lang/reflect/Type;
        //    35: dup            
        //    36: ifnull          42
        //    39: goto            48
        //    42: pop            
        //    43: ldc             Ljava/lang/Object;.class
        //    45: checkcast       Ljava/lang/reflect/Type;
        //    48: invokevirtual   kotlin/jvm/internal/SpreadBuilder.add:(Ljava/lang/Object;)V
        //    51: dup            
        //    52: aload_0         /* this */
        //    53: getfield        kotlin/reflect/jvm/internal/structure/ReflectJavaClass.klass:Ljava/lang/Class;
        //    56: invokevirtual   java/lang/Class.getGenericInterfaces:()[Ljava/lang/reflect/Type;
        //    59: dup            
        //    60: ldc             "klass.genericInterfaces"
        //    62: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    65: invokevirtual   kotlin/jvm/internal/SpreadBuilder.addSpread:(Ljava/lang/Object;)V
        //    68: dup            
        //    69: invokevirtual   kotlin/jvm/internal/SpreadBuilder.size:()I
        //    72: anewarray       Ljava/lang/reflect/Type;
        //    75: invokevirtual   kotlin/jvm/internal/SpreadBuilder.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //    78: checkcast       [Ljava/lang/reflect/Type;
        //    81: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //    84: checkcast       Ljava/lang/Iterable;
        //    87: astore_1        /* $this$map$iv */
        //    88: iconst_0       
        //    89: istore_2        /* $i$f$map */
        //    90: aload_1         /* $this$map$iv */
        //    91: astore_3       
        //    92: new             Ljava/util/ArrayList;
        //    95: dup            
        //    96: aload_1         /* $this$map$iv */
        //    97: bipush          10
        //    99: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   102: invokespecial   java/util/ArrayList.<init>:(I)V
        //   105: checkcast       Ljava/util/Collection;
        //   108: astore          destination$iv$iv
        //   110: iconst_0       
        //   111: istore          $i$f$mapTo
        //   113: aload_3         /* $this$mapTo$iv$iv */
        //   114: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   119: astore          6
        //   121: aload           6
        //   123: invokeinterface java/util/Iterator.hasNext:()Z
        //   128: ifeq            178
        //   131: aload           6
        //   133: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   138: astore          item$iv$iv
        //   140: aload           destination$iv$iv
        //   142: aload           item$iv$iv
        //   144: checkcast       Ljava/lang/reflect/Type;
        //   147: astore          8
        //   149: astore          10
        //   151: iconst_0       
        //   152: istore          $i$a$-unknown-ReflectJavaClass$supertypes$1
        //   154: new             Lkotlin/reflect/jvm/internal/structure/ReflectJavaClassifierType;
        //   157: dup            
        //   158: aload           p1
        //   160: invokespecial   kotlin/reflect/jvm/internal/structure/ReflectJavaClassifierType.<init>:(Ljava/lang/reflect/Type;)V
        //   163: astore          11
        //   165: aload           10
        //   167: aload           11
        //   169: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   174: pop            
        //   175: goto            121
        //   178: aload           destination$iv$iv
        //   180: checkcast       Ljava/util/List;
        //   183: checkcast       Ljava/util/Collection;
        //   186: areturn        
        //    Signature:
        //  ()Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;>;
        //    StackMapTable: 00 05 13 FF 00 16 00 01 07 00 02 00 03 07 00 C6 07 00 C6 07 00 CF FF 00 05 00 01 07 00 02 00 03 07 00 C6 07 00 C6 07 00 CF FF 00 48 00 07 00 00 00 00 07 00 9E 00 07 00 F8 00 00 F9 00 38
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
    public List<ReflectJavaMethod> getMethods() {
        final Method[] declaredMethods = this.klass.getDeclaredMethods();
        Intrinsics.checkExpressionValueIsNotNull(declaredMethods, "klass.declaredMethods");
        return (List<ReflectJavaMethod>)SequencesKt___SequencesKt.toList((Sequence<?>)SequencesKt___SequencesKt.map((Sequence<?>)SequencesKt___SequencesKt.filter((Sequence<?>)ArraysKt___ArraysKt.asSequence(declaredMethods), (Function1<? super Object, Boolean>)new ReflectJavaClass$methods.ReflectJavaClass$methods$1(this)), (Function1<? super Object, ?>)ReflectJavaClass$methods.ReflectJavaClass$methods$2.INSTANCE));
    }
    
    private final boolean isEnumValuesOrValueOf(final Method method) {
        final String name = method.getName();
        if (name != null) {
            final String s = name;
            switch (s.hashCode()) {
                case 231605032: {
                    if (s.equals("valueOf")) {
                        return Arrays.equals(method.getParameterTypes(), new Class[] { String.class });
                    }
                    break;
                }
                case -823812830: {
                    if (s.equals("values")) {
                        final Class<?>[] parameterTypes = method.getParameterTypes();
                        Intrinsics.checkExpressionValueIsNotNull(parameterTypes, "method.parameterTypes");
                        return parameterTypes.length == 0;
                    }
                    break;
                }
            }
        }
        return false;
    }
    
    @NotNull
    @Override
    public List<ReflectJavaField> getFields() {
        final Field[] declaredFields = this.klass.getDeclaredFields();
        Intrinsics.checkExpressionValueIsNotNull(declaredFields, "klass.declaredFields");
        return (List<ReflectJavaField>)SequencesKt___SequencesKt.toList((Sequence<?>)SequencesKt___SequencesKt.map((Sequence<?>)SequencesKt___SequencesKt.filterNot((Sequence<?>)ArraysKt___ArraysKt.asSequence(declaredFields), (Function1<? super Object, Boolean>)ReflectJavaClass$fields.ReflectJavaClass$fields$1.INSTANCE), (Function1<? super Object, ?>)ReflectJavaClass$fields.ReflectJavaClass$fields$2.INSTANCE));
    }
    
    @NotNull
    @Override
    public List<ReflectJavaConstructor> getConstructors() {
        final Constructor<?>[] declaredConstructors = this.klass.getDeclaredConstructors();
        Intrinsics.checkExpressionValueIsNotNull(declaredConstructors, "klass.declaredConstructors");
        return (List<ReflectJavaConstructor>)SequencesKt___SequencesKt.toList((Sequence<?>)SequencesKt___SequencesKt.map((Sequence<?>)SequencesKt___SequencesKt.filterNot((Sequence<?>)ArraysKt___ArraysKt.asSequence(declaredConstructors), (Function1<? super Object, Boolean>)ReflectJavaClass$constructors.ReflectJavaClass$constructors$1.INSTANCE), (Function1<? super Object, ?>)ReflectJavaClass$constructors.ReflectJavaClass$constructors$2.INSTANCE));
    }
    
    @Nullable
    @Override
    public LightClassOriginKind getLightClassOriginKind() {
        return null;
    }
    
    @NotNull
    @Override
    public Name getName() {
        final Name identifier = Name.identifier(this.klass.getSimpleName());
        Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(klass.simpleName)");
        return identifier;
    }
    
    @NotNull
    @Override
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/structure/ReflectJavaClass.klass:Ljava/lang/Class;
        //     4: invokevirtual   java/lang/Class.getTypeParameters:()[Ljava/lang/reflect/TypeVariable;
        //     7: dup            
        //     8: ldc_w           "klass.typeParameters"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: astore_1        /* $this$map$iv */
        //    15: iconst_0       
        //    16: istore_2        /* $i$f$map */
        //    17: aload_1         /* $this$map$iv */
        //    18: astore_3       
        //    19: new             Ljava/util/ArrayList;
        //    22: dup            
        //    23: aload_1         /* $this$map$iv */
        //    24: arraylength    
        //    25: invokespecial   java/util/ArrayList.<init>:(I)V
        //    28: checkcast       Ljava/util/Collection;
        //    31: astore          destination$iv$iv
        //    33: iconst_0       
        //    34: istore          $i$f$mapTo
        //    36: aload_3         /* $this$mapTo$iv$iv */
        //    37: astore          6
        //    39: aload           6
        //    41: arraylength    
        //    42: istore          7
        //    44: iconst_0       
        //    45: istore          8
        //    47: iload           8
        //    49: iload           7
        //    51: if_icmpge       99
        //    54: aload           6
        //    56: iload           8
        //    58: aaload         
        //    59: astore          item$iv$iv
        //    61: aload           destination$iv$iv
        //    63: aload           item$iv$iv
        //    65: astore          10
        //    67: astore          12
        //    69: iconst_0       
        //    70: istore          $i$a$-unknown-ReflectJavaClass$typeParameters$1
        //    72: new             Lkotlin/reflect/jvm/internal/structure/ReflectJavaTypeParameter;
        //    75: dup            
        //    76: aload           p1
        //    78: invokespecial   kotlin/reflect/jvm/internal/structure/ReflectJavaTypeParameter.<init>:(Ljava/lang/reflect/TypeVariable;)V
        //    81: astore          13
        //    83: aload           12
        //    85: aload           13
        //    87: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    92: pop            
        //    93: iinc            8, 1
        //    96: goto            47
        //    99: aload           destination$iv$iv
        //   101: checkcast       Ljava/util/List;
        //   104: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lkotlin/reflect/jvm/internal/structure/ReflectJavaTypeParameter;>;
        //    StackMapTable: 00 02 FF 00 2F 00 09 00 00 00 00 07 00 9E 00 07 01 72 01 01 00 00 FF 00 33 00 05 00 00 00 00 07 00 9E 00 00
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
    public boolean isInterface() {
        return this.klass.isInterface();
    }
    
    @Override
    public boolean isAnnotationType() {
        return this.klass.isAnnotation();
    }
    
    @Override
    public boolean isEnum() {
        return this.klass.isEnum();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ReflectJavaClass && Intrinsics.areEqual(this.klass, ((ReflectJavaClass)other).klass);
    }
    
    @Override
    public int hashCode() {
        return this.klass.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getName() + ": " + this.klass;
    }
    
    public ReflectJavaClass(@NotNull final Class<?> klass) {
        Intrinsics.checkParameterIsNotNull(klass, "klass");
        this.klass = klass;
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
