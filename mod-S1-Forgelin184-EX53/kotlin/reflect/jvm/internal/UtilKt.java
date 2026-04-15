// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.jvm.internal.PropertyReference;
import kotlin.reflect.KCallable;
import kotlin.jvm.internal.FunctionReference;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.KVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.components.ReflectJavaClassFinderKt;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.structure.ReflectJavaElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.components.RuntimeSourceElementFactory;
import kotlin.reflect.jvm.internal.components.ReflectKotlinClass;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinarySourceElement;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000ª\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001an\u0010\t\u001a\u0004\u0018\u0001H\n\"\b\b\u0000\u0010\u000b*\u00020\f\"\b\b\u0001\u0010\n*\u00020\u00062\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u000f\u001a\u0002H\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u001d\u0010\u0016\u001a\u0019\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u0002H\n0\u0017¢\u0006\u0002\b\u0019H\u0000¢\u0006\u0002\u0010\u001a\u001a.\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002\u001a(\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010!\u001a\u00020\"H\u0002\u001a\"\u0010%\u001a\u0002H&\"\u0004\b\u0000\u0010&2\f\u0010'\u001a\b\u0012\u0004\u0012\u0002H&0(H\u0080\b¢\u0006\u0002\u0010)\u001a\u0014\u0010*\u001a\b\u0012\u0002\b\u0003\u0018\u00010+*\u0004\u0018\u00010,H\u0000\u001a\u0010\u0010-\u001a\u0004\u0018\u00010.*\u0004\u0018\u00010,H\u0000\u001a\u0014\u0010/\u001a\b\u0012\u0002\b\u0003\u0018\u000100*\u0004\u0018\u00010,H\u0000\u001a\u0012\u00101\u001a\b\u0012\u0004\u0012\u00020302*\u000204H\u0000\u001a\u000e\u00105\u001a\u0004\u0018\u000103*\u000206H\u0002\u001a\u0012\u00107\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e*\u000208H\u0000\u001a\u000e\u00109\u001a\u0004\u0018\u00010:*\u00020;H\u0000\u001a\u001a\u0010<\u001a\u0004\u0018\u00010,*\u0006\u0012\u0002\b\u00030=2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006>" }, d2 = { "JVM_STATIC", "Lkotlin/reflect/jvm/internal/impl/name/FqName;", "getJVM_STATIC", "()Lorg/jetbrains/kotlin/name/FqName;", "instanceReceiverParameter", "Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;", "getInstanceReceiverParameter", "(Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;)Lorg/jetbrains/kotlin/descriptors/ReceiverParameterDescriptor;", "deserializeToDescriptor", "D", "M", "Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;", "moduleAnchor", "Ljava/lang/Class;", "proto", "nameResolver", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;", "typeTable", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;", "metadataVersion", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;", "createDescriptor", "Lkotlin/Function2;", "Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Class;Lorg/jetbrains/kotlin/protobuf/MessageLite;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;Lorg/jetbrains/kotlin/metadata/deserialization/BinaryVersion;Lkotlin/jvm/functions/Function2;)Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;", "loadClass", "classLoader", "Ljava/lang/ClassLoader;", "packageName", "", "className", "arrayDimensions", "", "kotlinClassId", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "reflectionCall", "R", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "asKCallableImpl", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "", "asKFunctionImpl", "Lkotlin/reflect/jvm/internal/KFunctionImpl;", "asKPropertyImpl", "Lkotlin/reflect/jvm/internal/KPropertyImpl;", "computeAnnotations", "", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;", "toAnnotationInstance", "Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;", "toJavaClass", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "toKVisibility", "Lkotlin/reflect/KVisibility;", "Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;", "toRuntimeValue", "Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;", "kotlin-reflection" })
public final class UtilKt
{
    @NotNull
    private static final FqName JVM_STATIC;
    
    @NotNull
    public static final FqName getJVM_STATIC() {
        return UtilKt.JVM_STATIC;
    }
    
    @Nullable
    public static final Class<?> toJavaClass(@NotNull final ClassDescriptor $this$toJavaClass) {
        Intrinsics.checkParameterIsNotNull($this$toJavaClass, "$this$toJavaClass");
        final SourceElement source2 = $this$toJavaClass.getSource();
        Intrinsics.checkExpressionValueIsNotNull(source2, "source");
        final SourceElement sourceElement;
        final SourceElement source = sourceElement = source2;
        Class<?> clazz;
        if (sourceElement instanceof KotlinJvmBinarySourceElement) {
            final KotlinJvmBinaryClass binaryClass = ((KotlinJvmBinarySourceElement)source).getBinaryClass();
            if (binaryClass == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.reflect.jvm.internal.components.ReflectKotlinClass");
            }
            clazz = ((ReflectKotlinClass)binaryClass).getKlass();
        }
        else if (sourceElement instanceof RuntimeSourceElementFactory.RuntimeSourceElement) {
            final ReflectJavaElement javaElement = ((RuntimeSourceElementFactory.RuntimeSourceElement)source).getJavaElement();
            if (javaElement == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.reflect.jvm.internal.structure.ReflectJavaClass");
            }
            clazz = ((ReflectJavaClass)javaElement).getElement();
        }
        else {
            final ClassId classId2 = DescriptorUtilsKt.getClassId($this$toJavaClass);
            if (classId2 == null) {
                return null;
            }
            final ClassId classId = classId2;
            clazz = loadClass(ReflectClassUtilKt.getSafeClassLoader($this$toJavaClass.getClass()), classId, 0);
        }
        return clazz;
    }
    
    private static final Class<?> loadClass(final ClassLoader classLoader, final ClassId kotlinClassId, final int arrayDimensions) {
        final JavaToKotlinClassMap instance = JavaToKotlinClassMap.INSTANCE;
        final FqNameUnsafe unsafe = kotlinClassId.asSingleFqName().toUnsafe();
        Intrinsics.checkExpressionValueIsNotNull(unsafe, "kotlinClassId.asSingleFqName().toUnsafe()");
        ClassId mapKotlinToJava;
        if ((mapKotlinToJava = instance.mapKotlinToJava(unsafe)) == null) {
            mapKotlinToJava = kotlinClassId;
        }
        final ClassId javaClassId = mapKotlinToJava;
        final String string = javaClassId.getPackageFqName().asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "javaClassId.packageFqName.asString()");
        final String string2 = javaClassId.getRelativeClassName().asString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "javaClassId.relativeClassName.asString()");
        return loadClass(classLoader, string, string2, arrayDimensions);
    }
    
    private static final Class<?> loadClass(final ClassLoader classLoader, final String packageName, final String className, final int arrayDimensions) {
        if (Intrinsics.areEqual(packageName, "kotlin")) {
            switch (className.hashCode()) {
                case 63537721: {
                    if (className.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                }
                case 2104330525: {
                    if (className.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
                }
                case -755911549: {
                    if (className.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                }
                case 948852093: {
                    if (className.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                }
                case 601811914: {
                    if (className.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                }
                case -74930671: {
                    if (className.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                }
                case -763279523: {
                    if (className.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                }
                case 22374632: {
                    if (className.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                }
                case -901856463: {
                    if (className.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                }
            }
        }
        String fqName = packageName + '.' + StringsKt__StringsJVMKt.replace$default(className, '.', '$', false, 4, null);
        if (arrayDimensions > 0) {
            fqName = StringsKt__StringsJVMKt.repeat("[", arrayDimensions) + 'L' + fqName + ';';
        }
        return ReflectJavaClassFinderKt.tryLoadClass(classLoader, fqName);
    }
    
    @Nullable
    public static final KVisibility toKVisibility(@NotNull final Visibility $this$toKVisibility) {
        Intrinsics.checkParameterIsNotNull($this$toKVisibility, "$this$toKVisibility");
        KVisibility kVisibility;
        if (Intrinsics.areEqual($this$toKVisibility, Visibilities.PUBLIC)) {
            kVisibility = KVisibility.PUBLIC;
        }
        else if (Intrinsics.areEqual($this$toKVisibility, Visibilities.PROTECTED)) {
            kVisibility = KVisibility.PROTECTED;
        }
        else if (Intrinsics.areEqual($this$toKVisibility, Visibilities.INTERNAL)) {
            kVisibility = KVisibility.INTERNAL;
        }
        else {
            if (!Intrinsics.areEqual($this$toKVisibility, Visibilities.PRIVATE)) {
                if (!Intrinsics.areEqual($this$toKVisibility, Visibilities.PRIVATE_TO_THIS)) {
                    kVisibility = null;
                    return kVisibility;
                }
            }
            kVisibility = KVisibility.PRIVATE;
        }
        return kVisibility;
    }
    
    @NotNull
    public static final List<Annotation> computeAnnotations(@NotNull final Annotated $this$computeAnnotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$computeAnnotations"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$computeAnnotations */
        //     8: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore_1        /* $this$mapNotNull$iv */
        //    17: iconst_0       
        //    18: istore_2        /* $i$f$mapNotNull */
        //    19: aload_1         /* $this$mapNotNull$iv */
        //    20: astore_3       
        //    21: new             Ljava/util/ArrayList;
        //    24: dup            
        //    25: invokespecial   java/util/ArrayList.<init>:()V
        //    28: checkcast       Ljava/util/Collection;
        //    31: astore          destination$iv$iv
        //    33: iconst_0       
        //    34: istore          $i$f$mapNotNullTo
        //    36: aload_3         /* $this$mapNotNullTo$iv$iv */
        //    37: astore          $this$forEach$iv$iv$iv
        //    39: iconst_0       
        //    40: istore          $i$f$forEach
        //    42: aload           $this$forEach$iv$iv$iv
        //    44: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    49: astore          8
        //    51: aload           8
        //    53: invokeinterface java/util/Iterator.hasNext:()Z
        //    58: ifeq            205
        //    61: aload           8
        //    63: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    68: astore          element$iv$iv$iv
        //    70: aload           element$iv$iv$iv
        //    72: astore          element$iv$iv
        //    74: iconst_0       
        //    75: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    77: aload           element$iv$iv
        //    79: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //    82: astore          it
        //    84: iconst_0       
        //    85: istore          $i$a$-mapNotNull-UtilKt$computeAnnotations$1
        //    87: aload           it
        //    89: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor.getSource:()Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    94: astore          source
        //    96: aload           source
        //    98: astore          15
        //   100: aload           15
        //   102: instanceof      Lkotlin/reflect/jvm/internal/components/ReflectAnnotationSource;
        //   105: ifeq            119
        //   108: aload           source
        //   110: checkcast       Lkotlin/reflect/jvm/internal/components/ReflectAnnotationSource;
        //   113: invokevirtual   kotlin/reflect/jvm/internal/components/ReflectAnnotationSource.getAnnotation:()Ljava/lang/annotation/Annotation;
        //   116: goto            167
        //   119: aload           15
        //   121: instanceof      Lkotlin/reflect/jvm/internal/components/RuntimeSourceElementFactory$RuntimeSourceElement;
        //   124: ifeq            162
        //   127: aload           source
        //   129: checkcast       Lkotlin/reflect/jvm/internal/components/RuntimeSourceElementFactory$RuntimeSourceElement;
        //   132: invokevirtual   kotlin/reflect/jvm/internal/components/RuntimeSourceElementFactory$RuntimeSourceElement.getJavaElement:()Lkotlin/reflect/jvm/internal/structure/ReflectJavaElement;
        //   135: dup            
        //   136: instanceof      Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotation;
        //   139: ifne            144
        //   142: pop            
        //   143: aconst_null    
        //   144: checkcast       Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotation;
        //   147: dup            
        //   148: ifnull          157
        //   151: invokevirtual   kotlin/reflect/jvm/internal/structure/ReflectJavaAnnotation.getAnnotation:()Ljava/lang/annotation/Annotation;
        //   154: goto            167
        //   157: pop            
        //   158: aconst_null    
        //   159: goto            167
        //   162: aload           it
        //   164: invokestatic    kotlin/reflect/jvm/internal/UtilKt.toAnnotationInstance:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Ljava/lang/annotation/Annotation;
        //   167: nop            
        //   168: dup            
        //   169: ifnull          200
        //   172: astore          16
        //   174: iconst_0       
        //   175: istore          17
        //   177: iconst_0       
        //   178: istore          18
        //   180: aload           16
        //   182: astore          it$iv$iv
        //   184: iconst_0       
        //   185: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   187: aload           destination$iv$iv
        //   189: aload           it$iv$iv
        //   191: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   196: pop            
        //   197: goto            201
        //   200: pop            
        //   201: nop            
        //   202: goto            51
        //   205: nop            
        //   206: aload           destination$iv$iv
        //   208: checkcast       Ljava/util/List;
        //   211: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;)Ljava/util/List<Ljava/lang/annotation/Annotation;>;
        //    StackMapTable: 00 09 FF 00 33 00 09 00 00 00 00 07 01 5B 00 00 00 07 01 61 00 00 FF 00 43 00 10 00 00 00 00 07 01 5B 00 00 00 07 01 61 00 00 00 07 01 6B 00 07 00 7D 07 00 7D 00 00 FF 00 18 00 09 00 00 00 00 07 01 5B 00 00 00 07 01 61 00 01 07 00 87 4C 07 01 74 FF 00 04 00 0D 00 00 00 00 07 01 5B 00 00 00 07 01 61 00 00 00 07 01 6B 00 00 FF 00 04 00 09 00 00 00 00 07 01 5B 00 00 00 07 01 61 00 01 07 01 7A 60 07 01 7A 00 FF 00 03 00 05 00 00 00 00 07 01 5B 00 00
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
    
    private static final Annotation toAnnotationInstance(@NotNull final AnnotationDescriptor $this$toAnnotationInstance) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getAnnotationClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //     4: dup            
        //     5: ifnull          14
        //     8: invokestatic    kotlin/reflect/jvm/internal/UtilKt.toJavaClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/lang/Class;
        //    11: goto            16
        //    14: pop            
        //    15: aconst_null    
        //    16: dup            
        //    17: instanceof      Ljava/lang/Class;
        //    20: ifne            25
        //    23: pop            
        //    24: aconst_null    
        //    25: dup            
        //    26: ifnull          32
        //    29: goto            35
        //    32: pop            
        //    33: aconst_null    
        //    34: areturn        
        //    35: astore_1        /* annotationClass */
        //    36: aload_1         /* annotationClass */
        //    37: aload_0         /* $this$toAnnotationInstance */
        //    38: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor.getAllValueArguments:()Ljava/util/Map;
        //    43: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    48: checkcast       Ljava/lang/Iterable;
        //    51: astore_2       
        //    52: astore          28
        //    54: iconst_0       
        //    55: istore_3        /* $i$f$mapNotNull */
        //    56: aload_2         /* $this$mapNotNull$iv */
        //    57: astore          4
        //    59: new             Ljava/util/ArrayList;
        //    62: dup            
        //    63: invokespecial   java/util/ArrayList.<init>:()V
        //    66: checkcast       Ljava/util/Collection;
        //    69: astore          destination$iv$iv
        //    71: iconst_0       
        //    72: istore          $i$f$mapNotNullTo
        //    74: aload           $this$mapNotNullTo$iv$iv
        //    76: astore          $this$forEach$iv$iv$iv
        //    78: iconst_0       
        //    79: istore          $i$f$forEach
        //    81: aload           $this$forEach$iv$iv$iv
        //    83: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    88: astore          9
        //    90: aload           9
        //    92: invokeinterface java/util/Iterator.hasNext:()Z
        //    97: ifeq            255
        //   100: aload           9
        //   102: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   107: astore          element$iv$iv$iv
        //   109: aload           element$iv$iv$iv
        //   111: astore          element$iv$iv
        //   113: iconst_0       
        //   114: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   116: aload           element$iv$iv
        //   118: checkcast       Ljava/util/Map$Entry;
        //   121: astore          $dstr$name$value
        //   123: iconst_0       
        //   124: istore          $i$a$-mapNotNull-UtilKt$toAnnotationInstance$1
        //   126: aload           $dstr$name$value
        //   128: astore          15
        //   130: iconst_0       
        //   131: istore          16
        //   133: aload           15
        //   135: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   140: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   143: astore          name
        //   145: aload           $dstr$name$value
        //   147: astore          15
        //   149: iconst_0       
        //   150: istore          16
        //   152: aload           15
        //   154: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   159: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   162: astore          value
        //   164: aload           value
        //   166: aload_1         /* annotationClass */
        //   167: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
        //   170: dup            
        //   171: ldc_w           "annotationClass.classLoader"
        //   174: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   177: invokestatic    kotlin/reflect/jvm/internal/UtilKt.toRuntimeValue:(Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;Ljava/lang/ClassLoader;)Ljava/lang/Object;
        //   180: dup            
        //   181: ifnull          216
        //   184: astore          15
        //   186: aload           name
        //   188: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   191: astore          16
        //   193: iconst_0       
        //   194: istore          19
        //   196: iconst_0       
        //   197: istore          20
        //   199: aload           15
        //   201: astore          p1
        //   203: iconst_0       
        //   204: istore          $i$a$-unknown-UtilKt$toAnnotationInstance$1$1
        //   206: aload           16
        //   208: aload           p1
        //   210: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   213: goto            218
        //   216: pop            
        //   217: aconst_null    
        //   218: dup            
        //   219: ifnull          250
        //   222: astore          23
        //   224: iconst_0       
        //   225: istore          24
        //   227: iconst_0       
        //   228: istore          25
        //   230: aload           23
        //   232: astore          it$iv$iv
        //   234: iconst_0       
        //   235: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   237: aload           destination$iv$iv
        //   239: aload           it$iv$iv
        //   241: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   246: pop            
        //   247: goto            251
        //   250: pop            
        //   251: nop            
        //   252: goto            90
        //   255: nop            
        //   256: aload           destination$iv$iv
        //   258: checkcast       Ljava/util/List;
        //   261: astore          29
        //   263: aload           28
        //   265: aload           29
        //   267: checkcast       Ljava/lang/Iterable;
        //   270: invokestatic    kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   273: aconst_null    
        //   274: iconst_4       
        //   275: aconst_null    
        //   276: invokestatic    kotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt.createAnnotationInstance$default:(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;ILjava/lang/Object;)Ljava/lang/Object;
        //   279: checkcast       Ljava/lang/annotation/Annotation;
        //   282: areturn        
        //    StackMapTable: 00 0B 4E 07 00 5C 41 07 00 A4 48 07 00 A4 FF 00 06 00 00 00 01 07 00 A4 FF 00 02 00 01 07 01 6B 00 01 07 00 A4 FF 00 36 00 1D 00 07 00 A4 00 00 00 07 01 5B 00 00 00 07 01 61 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 A4 00 00 F7 00 7D 07 00 04 41 07 01 BE 5F 07 01 BE 00 FF 00 03 00 1D 00 00 00 00 00 07 01 5B 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 A4 00 00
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
    
    private static final Object toRuntimeValue(@NotNull final ConstantValue<?> $this$toRuntimeValue, final ClassLoader classLoader) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2       
        //     2: aload_2        
        //     3: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/AnnotationValue;
        //     6: ifeq            25
        //     9: aload_0         /* $this$toRuntimeValue */
        //    10: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/AnnotationValue;
        //    13: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/AnnotationValue.getValue:()Ljava/lang/Object;
        //    16: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //    19: invokestatic    kotlin/reflect/jvm/internal/UtilKt.toAnnotationInstance:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Ljava/lang/annotation/Annotation;
        //    22: goto            403
        //    25: aload_2        
        //    26: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //    29: ifeq            177
        //    32: aload_0         /* $this$toRuntimeValue */
        //    33: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //    36: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //    39: checkcast       Ljava/lang/Iterable;
        //    42: astore_3        /* $this$map$iv */
        //    43: iconst_0       
        //    44: istore          $i$f$map
        //    46: aload_3         /* $this$map$iv */
        //    47: astore          5
        //    49: new             Ljava/util/ArrayList;
        //    52: dup            
        //    53: aload_3         /* $this$map$iv */
        //    54: bipush          10
        //    56: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    59: invokespecial   java/util/ArrayList.<init>:(I)V
        //    62: checkcast       Ljava/util/Collection;
        //    65: astore          destination$iv$iv
        //    67: iconst_0       
        //    68: istore          $i$f$mapTo
        //    70: aload           $this$mapTo$iv$iv
        //    72: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    77: astore          8
        //    79: aload           8
        //    81: invokeinterface java/util/Iterator.hasNext:()Z
        //    86: ifeq            133
        //    89: aload           8
        //    91: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    96: astore          item$iv$iv
        //    98: aload           destination$iv$iv
        //   100: aload           item$iv$iv
        //   102: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   105: astore          10
        //   107: astore          12
        //   109: iconst_0       
        //   110: istore          $i$a$-map-UtilKt$toRuntimeValue$1
        //   112: aload           it
        //   114: aload_1         /* classLoader */
        //   115: invokestatic    kotlin/reflect/jvm/internal/UtilKt.toRuntimeValue:(Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;Ljava/lang/ClassLoader;)Ljava/lang/Object;
        //   118: astore          13
        //   120: aload           12
        //   122: aload           13
        //   124: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   129: pop            
        //   130: goto            79
        //   133: aload           destination$iv$iv
        //   135: checkcast       Ljava/util/List;
        //   138: checkcast       Ljava/util/Collection;
        //   141: astore_3        /* $this$toTypedArray$iv */
        //   142: iconst_0       
        //   143: istore          $i$f$toTypedArray
        //   145: aload_3         /* $this$toTypedArray$iv */
        //   146: astore          thisCollection$iv
        //   148: aload           thisCollection$iv
        //   150: iconst_0       
        //   151: anewarray       Ljava/lang/Object;
        //   154: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   159: dup            
        //   160: ifnonnull       174
        //   163: new             Lkotlin/TypeCastException;
        //   166: dup            
        //   167: ldc_w           "null cannot be cast to non-null type kotlin.Array<T>"
        //   170: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   173: athrow         
        //   174: goto            403
        //   177: aload_2        
        //   178: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue;
        //   181: ifeq            275
        //   184: aload_0         /* $this$toRuntimeValue */
        //   185: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue;
        //   188: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue.getValue:()Ljava/lang/Object;
        //   191: checkcast       Lkotlin/Pair;
        //   194: astore          5
        //   196: aload           5
        //   198: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   201: checkcast       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   204: astore_3       
        //   205: aload           5
        //   207: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   210: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   213: astore          entryName
        //   215: aload_1         /* classLoader */
        //   216: aload_3         /* enumClassId */
        //   217: iconst_0       
        //   218: iconst_4       
        //   219: aconst_null    
        //   220: invokestatic    kotlin/reflect/jvm/internal/UtilKt.loadClass$default:(Ljava/lang/ClassLoader;Lkotlin/reflect/jvm/internal/impl/name/ClassId;IILjava/lang/Object;)Ljava/lang/Class;
        //   223: dup            
        //   224: ifnull          270
        //   227: astore          5
        //   229: iconst_0       
        //   230: istore          6
        //   232: iconst_0       
        //   233: istore          7
        //   235: aload           5
        //   237: astore          enumClass
        //   239: iconst_0       
        //   240: istore          $i$a$-let-UtilKt$toRuntimeValue$2
        //   242: aload           enumClass
        //   244: dup            
        //   245: ifnonnull       259
        //   248: new             Lkotlin/TypeCastException;
        //   251: dup            
        //   252: ldc_w           "null cannot be cast to non-null type java.lang.Class<out kotlin.Enum<*>>"
        //   255: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   258: athrow         
        //   259: aload           entryName
        //   261: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   264: invokestatic    kotlin/reflect/jvm/internal/Util.getEnumConstantByName:(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;
        //   267: goto            403
        //   270: pop            
        //   271: aconst_null    
        //   272: goto            403
        //   275: aload_2        
        //   276: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue;
        //   279: ifeq            378
        //   282: aload_0         /* $this$toRuntimeValue */
        //   283: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue;
        //   286: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue.getValue:()Ljava/lang/Object;
        //   289: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value;
        //   292: astore_3        /* classValue */
        //   293: aload_3         /* classValue */
        //   294: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass;
        //   297: ifeq            321
        //   300: aload_1         /* classLoader */
        //   301: aload_3         /* classValue */
        //   302: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass;
        //   305: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass.getClassId:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   308: aload_3         /* classValue */
        //   309: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass;
        //   312: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass.getArrayDimensions:()I
        //   315: invokestatic    kotlin/reflect/jvm/internal/UtilKt.loadClass:(Ljava/lang/ClassLoader;Lkotlin/reflect/jvm/internal/impl/name/ClassId;I)Ljava/lang/Class;
        //   318: goto            403
        //   321: aload_3         /* classValue */
        //   322: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$LocalClass;
        //   325: ifeq            370
        //   328: aload_3         /* classValue */
        //   329: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$LocalClass;
        //   332: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$LocalClass.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   335: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   338: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   343: dup            
        //   344: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   347: ifne            352
        //   350: pop            
        //   351: aconst_null    
        //   352: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   355: dup            
        //   356: ifnull          365
        //   359: invokestatic    kotlin/reflect/jvm/internal/UtilKt.toJavaClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/lang/Class;
        //   362: goto            403
        //   365: pop            
        //   366: aconst_null    
        //   367: goto            403
        //   370: new             Lkotlin/NoWhenBranchMatchedException;
        //   373: dup            
        //   374: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   377: athrow         
        //   378: aload_2        
        //   379: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/ErrorValue;
        //   382: ifeq            388
        //   385: goto            395
        //   388: aload_2        
        //   389: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/NullValue;
        //   392: ifeq            399
        //   395: aconst_null    
        //   396: goto            403
        //   399: aload_0         /* $this$toRuntimeValue */
        //   400: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue.getValue:()Ljava/lang/Object;
        //   403: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue<*>;Ljava/lang/ClassLoader;)Ljava/lang/Object;
        //    StackMapTable: 00 11 FC 00 19 07 01 AC FF 00 35 00 09 00 07 00 BD 00 00 00 00 07 01 5B 00 07 01 61 00 00 FF 00 35 00 07 00 00 00 00 00 00 07 01 5B 00 00 FF 00 28 00 00 00 01 07 00 F6 FE 00 02 07 01 AC 07 00 BD 07 01 AC FF 00 51 00 05 00 00 00 00 07 01 A7 00 01 07 00 A4 FF 00 0A 00 00 00 01 07 00 A4 FE 00 04 07 01 AC 07 00 BD 07 01 AC FF 00 2D 00 04 00 00 00 07 02 01 00 00 FF 00 1E 00 00 00 01 07 00 8E 4C 07 00 5C 04 FE 00 07 07 01 AC 00 07 01 AC 09 F8 00 06 FC 00 03 07 01 AC FF 00 03 00 00 00 01 07 00 04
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
    public static final KFunctionImpl asKFunctionImpl(@Nullable final Object $this$asKFunctionImpl) {
        Object o = $this$asKFunctionImpl;
        if (!($this$asKFunctionImpl instanceof KFunctionImpl)) {
            o = null;
        }
        KFunctionImpl kFunctionImpl;
        if ((kFunctionImpl = (KFunctionImpl)o) == null) {
            Object o2 = $this$asKFunctionImpl;
            if (!($this$asKFunctionImpl instanceof FunctionReference)) {
                o2 = null;
            }
            final FunctionReference functionReference = (FunctionReference)o2;
            KCallable kCallable = (functionReference != null) ? functionReference.compute() : null;
            if (!(kCallable instanceof KFunctionImpl)) {
                kCallable = null;
            }
            kFunctionImpl = (KFunctionImpl)kCallable;
        }
        return kFunctionImpl;
    }
    
    @Nullable
    public static final KPropertyImpl<?> asKPropertyImpl(@Nullable final Object $this$asKPropertyImpl) {
        Object o = $this$asKPropertyImpl;
        if (!($this$asKPropertyImpl instanceof KPropertyImpl)) {
            o = null;
        }
        KPropertyImpl kPropertyImpl;
        if ((kPropertyImpl = (KPropertyImpl)o) == null) {
            Object o2 = $this$asKPropertyImpl;
            if (!($this$asKPropertyImpl instanceof PropertyReference)) {
                o2 = null;
            }
            final PropertyReference propertyReference = (PropertyReference)o2;
            KCallable kCallable = (propertyReference != null) ? propertyReference.compute() : null;
            if (!(kCallable instanceof KPropertyImpl)) {
                kCallable = null;
            }
            kPropertyImpl = (KPropertyImpl)kCallable;
        }
        return kPropertyImpl;
    }
    
    @Nullable
    public static final KCallableImpl<?> asKCallableImpl(@Nullable final Object $this$asKCallableImpl) {
        Object o = $this$asKCallableImpl;
        if (!($this$asKCallableImpl instanceof KCallableImpl)) {
            o = null;
        }
        KCallableImpl kCallableImpl2;
        KCallableImpl kCallableImpl;
        if ((kCallableImpl = (kCallableImpl2 = (KCallableImpl)o)) == null) {
            kCallableImpl2 = (kCallableImpl = asKFunctionImpl($this$asKCallableImpl));
        }
        if (kCallableImpl == null) {
            kCallableImpl2 = asKPropertyImpl($this$asKCallableImpl);
        }
        return kCallableImpl2;
    }
    
    @Nullable
    public static final ReceiverParameterDescriptor getInstanceReceiverParameter(@NotNull final CallableDescriptor $this$instanceReceiverParameter) {
        Intrinsics.checkParameterIsNotNull($this$instanceReceiverParameter, "$this$instanceReceiverParameter");
        ReceiverParameterDescriptor thisAsReceiverParameter;
        if ($this$instanceReceiverParameter.getDispatchReceiverParameter() != null) {
            final DeclarationDescriptor containingDeclaration = $this$instanceReceiverParameter.getContainingDeclaration();
            if (containingDeclaration == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            }
            thisAsReceiverParameter = ((ClassDescriptor)containingDeclaration).getThisAsReceiverParameter();
        }
        else {
            thisAsReceiverParameter = null;
        }
        return thisAsReceiverParameter;
    }
    
    @Nullable
    public static final <M extends MessageLite, D extends CallableDescriptor> D deserializeToDescriptor(@NotNull final Class<?> moduleAnchor, @NotNull final M proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @NotNull final BinaryVersion metadataVersion, @NotNull final Function2<? super MemberDeserializer, ? super M, ? extends D> createDescriptor) {
        Intrinsics.checkParameterIsNotNull(moduleAnchor, "moduleAnchor");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        Intrinsics.checkParameterIsNotNull(metadataVersion, "metadataVersion");
        Intrinsics.checkParameterIsNotNull(createDescriptor, "createDescriptor");
        final RuntimeModuleData moduleData = ModuleByClassLoaderKt.getOrCreateModule(moduleAnchor);
        List<ProtoBuf.TypeParameter> list;
        if (proto instanceof ProtoBuf.Function) {
            list = ((ProtoBuf.Function)proto).getTypeParameterList();
        }
        else {
            if (!(proto instanceof ProtoBuf.Property)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            list = ((ProtoBuf.Property)proto).getTypeParameterList();
        }
        final List typeParameters = list;
        final DeserializationComponents deserialization = moduleData.getDeserialization();
        final DeclarationDescriptor containingDeclaration = moduleData.getModule();
        final VersionRequirementTable empty = VersionRequirementTable.Companion.getEMPTY();
        final DeserializedContainerSource containerSource = null;
        final TypeDeserializer parentTypeDeserializer = null;
        final List list2 = typeParameters;
        Intrinsics.checkExpressionValueIsNotNull(list2, "typeParameters");
        final DeserializationContext context = new DeserializationContext(deserialization, nameResolver, containingDeclaration, typeTable, empty, metadataVersion, containerSource, parentTypeDeserializer, list2);
        return (D)createDescriptor.invoke(new MemberDeserializer(context), proto);
    }
    
    static {
        JVM_STATIC = new FqName("kotlin.jvm.JvmStatic");
    }
}
