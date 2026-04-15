// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.components;

import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import java.lang.reflect.Method;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import kotlin.jvm.JvmClassMappingKt;
import java.lang.reflect.Field;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c2\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001c\u0010\t\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001c\u0010\f\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001c\u0010\r\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0001H\u0002J$\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002J\u001a\u0010\u0018\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0019\u001a\u00020\u001a*\u0006\u0012\u0002\b\u00030\u0006H\u0002¨\u0006\u001b" }, d2 = { "Lkotlin/reflect/jvm/internal/components/ReflectClassStructure;", "", "()V", "loadClassAnnotations", "", "klass", "Ljava/lang/Class;", "visitor", "Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$AnnotationVisitor;", "loadConstructorAnnotations", "memberVisitor", "Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$MemberVisitor;", "loadFieldAnnotations", "loadMethodAnnotations", "processAnnotation", "annotation", "", "processAnnotationArgumentValue", "Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$AnnotationArgumentVisitor;", "name", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "value", "processAnnotationArguments", "annotationType", "visitMembers", "classLiteralValue", "Lkotlin/reflect/jvm/internal/impl/resolve/constants/ClassLiteralValue;", "descriptors.runtime" })
final class ReflectClassStructure
{
    public static final ReflectClassStructure INSTANCE;
    
    public final void loadClassAnnotations(@NotNull final Class<?> klass, @NotNull final KotlinJvmBinaryClass.AnnotationVisitor visitor) {
        Intrinsics.checkParameterIsNotNull(klass, "klass");
        Intrinsics.checkParameterIsNotNull(visitor, "visitor");
        for (final Annotation annotation2 : klass.getDeclaredAnnotations()) {
            final Annotation annotation = annotation2;
            Intrinsics.checkExpressionValueIsNotNull(annotation2, "annotation");
            this.processAnnotation(visitor, annotation2);
        }
        visitor.visitEnd();
    }
    
    public final void visitMembers(@NotNull final Class<?> klass, @NotNull final KotlinJvmBinaryClass.MemberVisitor memberVisitor) {
        Intrinsics.checkParameterIsNotNull(klass, "klass");
        Intrinsics.checkParameterIsNotNull(memberVisitor, "memberVisitor");
        this.loadMethodAnnotations(klass, memberVisitor);
        this.loadConstructorAnnotations(klass, memberVisitor);
        this.loadFieldAnnotations(klass, memberVisitor);
    }
    
    private final void loadMethodAnnotations(final Class<?> klass, final KotlinJvmBinaryClass.MemberVisitor memberVisitor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   java/lang/Class.getDeclaredMethods:()[Ljava/lang/reflect/Method;
        //     4: astore          5
        //     6: aload           5
        //     8: arraylength    
        //     9: istore          6
        //    11: iconst_0       
        //    12: istore          4
        //    14: iload           4
        //    16: iload           6
        //    18: if_icmpge       286
        //    21: aload           5
        //    23: iload           4
        //    25: aaload         
        //    26: astore_3        /* method */
        //    27: aload_2         /* memberVisitor */
        //    28: aload_3         /* method */
        //    29: dup            
        //    30: ldc             "method"
        //    32: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    35: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //    38: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    41: dup            
        //    42: ldc             "Name.identifier(method.name)"
        //    44: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    47: getstatic       kotlin/reflect/jvm/internal/components/SignatureSerializer.INSTANCE:Lkotlin/reflect/jvm/internal/components/SignatureSerializer;
        //    50: aload_3         /* method */
        //    51: invokevirtual   kotlin/reflect/jvm/internal/components/SignatureSerializer.methodDesc:(Ljava/lang/reflect/Method;)Ljava/lang/String;
        //    54: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$MemberVisitor.visitMethod:(Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$MethodAnnotationVisitor;
        //    59: dup            
        //    60: ifnull          66
        //    63: goto            70
        //    66: pop            
        //    67: goto            280
        //    70: astore          visitor
        //    72: aload_3         /* method */
        //    73: invokevirtual   java/lang/reflect/Method.getDeclaredAnnotations:()[Ljava/lang/annotation/Annotation;
        //    76: astore          10
        //    78: aload           10
        //    80: arraylength    
        //    81: istore          11
        //    83: iconst_0       
        //    84: istore          9
        //    86: iload           9
        //    88: iload           11
        //    90: if_icmpge       123
        //    93: aload           10
        //    95: iload           9
        //    97: aaload         
        //    98: astore          annotation
        //   100: aload_0         /* this */
        //   101: aload           visitor
        //   103: checkcast       Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$AnnotationVisitor;
        //   106: aload           annotation
        //   108: dup            
        //   109: ldc             "annotation"
        //   111: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   114: invokespecial   kotlin/reflect/jvm/internal/components/ReflectClassStructure.processAnnotation:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$AnnotationVisitor;Ljava/lang/annotation/Annotation;)V
        //   117: iinc            9, 1
        //   120: goto            86
        //   123: aload_3         /* method */
        //   124: invokevirtual   java/lang/reflect/Method.getParameterAnnotations:()[[Ljava/lang/annotation/Annotation;
        //   127: dup            
        //   128: ldc             "method.parameterAnnotations"
        //   130: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   133: astore          10
        //   135: aload           10
        //   137: arraylength    
        //   138: istore          11
        //   140: iconst_0       
        //   141: istore          8
        //   143: iload           8
        //   145: iload           11
        //   147: if_icmpge       273
        //   150: aload           10
        //   152: iload           8
        //   154: aaload         
        //   155: astore          annotations
        //   157: aload           annotations
        //   159: astore          14
        //   161: aload           14
        //   163: arraylength    
        //   164: istore          15
        //   166: iconst_0       
        //   167: istore          13
        //   169: iload           13
        //   171: iload           15
        //   173: if_icmpge       267
        //   176: aload           14
        //   178: iload           13
        //   180: aaload         
        //   181: astore          annotation
        //   183: aload           annotation
        //   185: invokestatic    kotlin/jvm/JvmClassMappingKt.getAnnotationClass:(Ljava/lang/annotation/Annotation;)Lkotlin/reflect/KClass;
        //   188: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //   191: astore          annotationType
        //   193: aload           visitor
        //   195: iload           parameterIndex
        //   197: aload           annotationType
        //   199: invokestatic    kotlin/reflect/jvm/internal/structure/ReflectClassUtilKt.getClassId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   202: new             Lkotlin/reflect/jvm/internal/components/ReflectAnnotationSource;
        //   205: dup            
        //   206: aload           annotation
        //   208: dup            
        //   209: ldc             "annotation"
        //   211: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   214: invokespecial   kotlin/reflect/jvm/internal/components/ReflectAnnotationSource.<init>:(Ljava/lang/annotation/Annotation;)V
        //   217: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   220: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$MethodAnnotationVisitor.visitParameterAnnotation:(ILkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$AnnotationArgumentVisitor;
        //   225: dup            
        //   226: ifnull          260
        //   229: astore          17
        //   231: iconst_0       
        //   232: istore          18
        //   234: iconst_0       
        //   235: istore          19
        //   237: aload           17
        //   239: astore          it
        //   241: iconst_0       
        //   242: istore          $i$a$-let-ReflectClassStructure$loadMethodAnnotations$1
        //   244: getstatic       kotlin/reflect/jvm/internal/components/ReflectClassStructure.INSTANCE:Lkotlin/reflect/jvm/internal/components/ReflectClassStructure;
        //   247: aload           it
        //   249: aload           annotation
        //   251: aload           annotationType
        //   253: invokespecial   kotlin/reflect/jvm/internal/components/ReflectClassStructure.processAnnotationArguments:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$AnnotationArgumentVisitor;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V
        //   256: nop            
        //   257: goto            261
        //   260: pop            
        //   261: iinc            13, 1
        //   264: goto            169
        //   267: iinc            parameterIndex, 1
        //   270: goto            143
        //   273: aload           visitor
        //   275: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$MethodAnnotationVisitor.visitEnd:()V
        //   280: iinc            4, 1
        //   283: goto            14
        //   286: return         
        //    Signature:
        //  (Ljava/lang/Class<*>;Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$MemberVisitor;)V
        //    StackMapTable: 00 0D FF 00 0E 00 07 07 00 02 00 07 00 59 00 01 07 00 5B 01 00 00 73 07 00 7A FF 00 03 00 07 07 00 02 00 07 00 59 07 00 5F 01 07 00 5B 01 00 01 07 00 7A FF 00 0F 00 0C 07 00 02 00 07 00 59 07 00 5F 01 07 00 5B 01 07 00 7A 00 01 07 00 3F 01 00 00 FF 00 24 00 08 07 00 02 00 07 00 59 07 00 5F 01 07 00 5B 01 07 00 7A 00 00 FF 00 13 00 0C 07 00 02 00 07 00 59 00 01 07 00 5B 01 07 00 7A 01 00 07 00 83 01 00 00 FF 00 19 00 10 07 00 02 00 07 00 59 00 01 07 00 5B 01 07 00 7A 01 00 07 00 83 01 00 01 07 00 3F 01 00 00 F7 00 5A 07 00 A6 00 FF 00 05 00 0C 07 00 02 00 07 00 59 00 01 07 00 5B 01 07 00 7A 01 00 07 00 83 01 00 00 FF 00 05 00 08 07 00 02 00 07 00 59 00 01 07 00 5B 01 07 00 7A 00 00 FA 00 06 FF 00 05 00 00 00 00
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
    
    private final void loadConstructorAnnotations(final Class<?> klass, final KotlinJvmBinaryClass.MemberVisitor memberVisitor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   java/lang/Class.getDeclaredConstructors:()[Ljava/lang/reflect/Constructor;
        //     4: astore          5
        //     6: aload           5
        //     8: arraylength    
        //     9: istore          6
        //    11: iconst_0       
        //    12: istore          4
        //    14: iload           4
        //    16: iload           6
        //    18: if_icmpge       344
        //    21: aload           5
        //    23: iload           4
        //    25: aaload         
        //    26: astore_3        /* constructor */
        //    27: aload_2         /* memberVisitor */
        //    28: ldc             "<init>"
        //    30: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.special:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    33: dup            
        //    34: ldc             "Name.special(\"<init>\")"
        //    36: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    39: getstatic       kotlin/reflect/jvm/internal/components/SignatureSerializer.INSTANCE:Lkotlin/reflect/jvm/internal/components/SignatureSerializer;
        //    42: aload_3         /* constructor */
        //    43: dup            
        //    44: ldc             "constructor"
        //    46: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    49: invokevirtual   kotlin/reflect/jvm/internal/components/SignatureSerializer.constructorDesc:(Ljava/lang/reflect/Constructor;)Ljava/lang/String;
        //    52: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$MemberVisitor.visitMethod:(Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$MethodAnnotationVisitor;
        //    57: dup            
        //    58: ifnull          64
        //    61: goto            68
        //    64: pop            
        //    65: goto            338
        //    68: astore          visitor
        //    70: aload_3         /* constructor */
        //    71: invokevirtual   java/lang/reflect/Constructor.getDeclaredAnnotations:()[Ljava/lang/annotation/Annotation;
        //    74: astore          10
        //    76: aload           10
        //    78: arraylength    
        //    79: istore          11
        //    81: iconst_0       
        //    82: istore          9
        //    84: iload           9
        //    86: iload           11
        //    88: if_icmpge       121
        //    91: aload           10
        //    93: iload           9
        //    95: aaload         
        //    96: astore          annotation
        //    98: aload_0         /* this */
        //    99: aload           visitor
        //   101: checkcast       Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$AnnotationVisitor;
        //   104: aload           annotation
        //   106: dup            
        //   107: ldc             "annotation"
        //   109: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   112: invokespecial   kotlin/reflect/jvm/internal/components/ReflectClassStructure.processAnnotation:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$AnnotationVisitor;Ljava/lang/annotation/Annotation;)V
        //   115: iinc            9, 1
        //   118: goto            84
        //   121: aload_3         /* constructor */
        //   122: invokevirtual   java/lang/reflect/Constructor.getParameterAnnotations:()[[Ljava/lang/annotation/Annotation;
        //   125: astore          parameterAnnotations
        //   127: aload           parameterAnnotations
        //   129: dup            
        //   130: ldc             "parameterAnnotations"
        //   132: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   135: checkcast       [Ljava/lang/Object;
        //   138: astore          9
        //   140: iconst_0       
        //   141: istore          10
        //   143: aload           9
        //   145: astore          11
        //   147: iconst_0       
        //   148: istore          12
        //   150: aload           11
        //   152: arraylength    
        //   153: ifne            160
        //   156: iconst_1       
        //   157: goto            161
        //   160: iconst_0       
        //   161: ifne            168
        //   164: iconst_1       
        //   165: goto            169
        //   168: iconst_0       
        //   169: ifeq            331
        //   172: aload_3         /* constructor */
        //   173: invokevirtual   java/lang/reflect/Constructor.getParameterTypes:()[Ljava/lang/Class;
        //   176: arraylength    
        //   177: aload           parameterAnnotations
        //   179: checkcast       [Ljava/lang/Object;
        //   182: arraylength    
        //   183: isub           
        //   184: istore          shift
        //   186: aload           parameterAnnotations
        //   188: astore          12
        //   190: aload           12
        //   192: arraylength    
        //   193: istore          13
        //   195: iconst_0       
        //   196: istore          10
        //   198: iload           10
        //   200: iload           13
        //   202: if_icmpge       331
        //   205: aload           12
        //   207: iload           10
        //   209: aaload         
        //   210: astore          annotations
        //   212: aload           annotations
        //   214: astore          16
        //   216: aload           16
        //   218: arraylength    
        //   219: istore          17
        //   221: iconst_0       
        //   222: istore          15
        //   224: iload           15
        //   226: iload           17
        //   228: if_icmpge       325
        //   231: aload           16
        //   233: iload           15
        //   235: aaload         
        //   236: astore          annotation
        //   238: aload           annotation
        //   240: invokestatic    kotlin/jvm/JvmClassMappingKt.getAnnotationClass:(Ljava/lang/annotation/Annotation;)Lkotlin/reflect/KClass;
        //   243: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //   246: astore          annotationType
        //   248: aload           visitor
        //   250: iload           parameterIndex
        //   252: iload           shift
        //   254: iadd           
        //   255: aload           annotationType
        //   257: invokestatic    kotlin/reflect/jvm/internal/structure/ReflectClassUtilKt.getClassId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   260: new             Lkotlin/reflect/jvm/internal/components/ReflectAnnotationSource;
        //   263: dup            
        //   264: aload           annotation
        //   266: dup            
        //   267: ldc             "annotation"
        //   269: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   272: invokespecial   kotlin/reflect/jvm/internal/components/ReflectAnnotationSource.<init>:(Ljava/lang/annotation/Annotation;)V
        //   275: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   278: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$MethodAnnotationVisitor.visitParameterAnnotation:(ILkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$AnnotationArgumentVisitor;
        //   283: dup            
        //   284: ifnull          318
        //   287: astore          19
        //   289: iconst_0       
        //   290: istore          20
        //   292: iconst_0       
        //   293: istore          21
        //   295: aload           19
        //   297: astore          it
        //   299: iconst_0       
        //   300: istore          $i$a$-let-ReflectClassStructure$loadConstructorAnnotations$1
        //   302: getstatic       kotlin/reflect/jvm/internal/components/ReflectClassStructure.INSTANCE:Lkotlin/reflect/jvm/internal/components/ReflectClassStructure;
        //   305: aload           it
        //   307: aload           annotation
        //   309: aload           annotationType
        //   311: invokespecial   kotlin/reflect/jvm/internal/components/ReflectClassStructure.processAnnotationArguments:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$AnnotationArgumentVisitor;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V
        //   314: nop            
        //   315: goto            319
        //   318: pop            
        //   319: iinc            15, 1
        //   322: goto            224
        //   325: iinc            parameterIndex, 1
        //   328: goto            198
        //   331: aload           visitor
        //   333: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$MethodAnnotationVisitor.visitEnd:()V
        //   338: iinc            4, 1
        //   341: goto            14
        //   344: return         
        //    Signature:
        //  (Ljava/lang/Class<*>;Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass$MemberVisitor;)V
        //    StackMapTable: 00 11 FF 00 0E 00 07 07 00 02 00 07 00 59 00 01 07 00 B4 01 00 00 71 07 00 7A FF 00 03 00 07 07 00 02 00 07 00 59 07 00 C2 01 07 00 B4 01 00 01 07 00 7A FF 00 0F 00 0C 07 00 02 00 07 00 59 07 00 C2 01 07 00 B4 01 07 00 7A 00 01 07 00 3F 01 00 00 FF 00 24 00 08 07 00 02 00 07 00 59 07 00 C2 01 07 00 B4 01 07 00 7A 00 00 FC 00 26 07 00 83 40 01 06 40 01 FF 00 1C 00 0E 07 00 02 00 07 00 59 00 01 07 00 B4 01 07 00 7A 00 01 01 00 07 00 83 01 00 00 FF 00 19 00 12 07 00 02 00 07 00 59 00 01 07 00 B4 01 07 00 7A 00 01 01 00 07 00 83 01 00 01 07 00 3F 01 00 00 F7 00 5D 07 00 A6 00 FF 00 05 00 0E 07 00 02 00 07 00 59 00 01 07 00 B4 01 07 00 7A 00 01 01 00 07 00 83 01 00 00 FF 00 05 00 08 07 00 02 00 07 00 59 00 01 07 00 B4 01 07 00 7A 00 00 FA 00 06 FF 00 05 00 00 00 00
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
    
    private final void loadFieldAnnotations(final Class<?> klass, final KotlinJvmBinaryClass.MemberVisitor memberVisitor) {
        for (final Field value : klass.getDeclaredFields()) {
            final Field field = value;
            Intrinsics.checkExpressionValueIsNotNull(value, "field");
            final Name identifier = Name.identifier(value.getName());
            Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(field.name)");
            final KotlinJvmBinaryClass.AnnotationVisitor visitField = memberVisitor.visitField(identifier, SignatureSerializer.INSTANCE.fieldDesc(field), null);
            if (visitField != null) {
                final KotlinJvmBinaryClass.AnnotationVisitor visitor = visitField;
                for (final Annotation annotation : field.getDeclaredAnnotations()) {
                    final KotlinJvmBinaryClass.AnnotationVisitor visitor2 = visitor;
                    final Annotation annotation2 = annotation;
                    Intrinsics.checkExpressionValueIsNotNull(annotation2, "annotation");
                    this.processAnnotation(visitor2, annotation2);
                }
                visitor.visitEnd();
            }
        }
    }
    
    private final void processAnnotation(final KotlinJvmBinaryClass.AnnotationVisitor visitor, final Annotation annotation) {
        final Class annotationType = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(annotation));
        final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation = visitor.visitAnnotation(ReflectClassUtilKt.getClassId(annotationType), new ReflectAnnotationSource(annotation));
        if (visitAnnotation != null) {
            final KotlinJvmBinaryClass.AnnotationArgumentVisitor it = visitAnnotation;
            final int n = 0;
            ReflectClassStructure.INSTANCE.processAnnotationArguments(it, annotation, annotationType);
        }
    }
    
    private final void processAnnotationArguments(final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitor, final Annotation annotation, final Class<?> annotationType) {
        for (final Method method : annotationType.getDeclaredMethods()) {
            Label_0087: {
                Object o;
                try {
                    final Object invoke = method.invoke(annotation, new Object[0]);
                    if (invoke == null) {
                        Intrinsics.throwNpe();
                    }
                    o = invoke;
                }
                catch (final IllegalAccessException e) {
                    break Label_0087;
                }
                final Object value = o;
                final Method value2 = method;
                Intrinsics.checkExpressionValueIsNotNull(value2, "method");
                final Name identifier = Name.identifier(value2.getName());
                Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(method.name)");
                this.processAnnotationArgumentValue(visitor, identifier, value);
            }
        }
        visitor.visitEnd();
    }
    
    private final ClassLiteralValue classLiteralValue(@NotNull final Class<?> $this$classLiteralValue) {
        Class currentClass = $this$classLiteralValue;
        int dimensions = 0;
        while (currentClass.isArray()) {
            ++dimensions;
            final Class componentType = currentClass.getComponentType();
            Intrinsics.checkExpressionValueIsNotNull(componentType, "currentClass.componentType");
            currentClass = componentType;
        }
        if (!currentClass.isPrimitive()) {
            final ClassId javaClassId = ReflectClassUtilKt.getClassId(currentClass);
            final JavaToKotlinClassMap instance = JavaToKotlinClassMap.INSTANCE;
            final FqName singleFqName = javaClassId.asSingleFqName();
            Intrinsics.checkExpressionValueIsNotNull(singleFqName, "javaClassId.asSingleFqName()");
            ClassId mapJavaToKotlin;
            if ((mapJavaToKotlin = instance.mapJavaToKotlin(singleFqName)) == null) {
                mapJavaToKotlin = javaClassId;
            }
            final ClassId kotlinClassId = mapJavaToKotlin;
            return new ClassLiteralValue(kotlinClassId, dimensions);
        }
        if (Intrinsics.areEqual(currentClass, Void.TYPE)) {
            final ClassId topLevel = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.unit.toSafe());
            Intrinsics.checkExpressionValueIsNotNull(topLevel, "ClassId.topLevel(KotlinB\u2026s.FQ_NAMES.unit.toSafe())");
            return new ClassLiteralValue(topLevel, dimensions);
        }
        final JvmPrimitiveType value = JvmPrimitiveType.get(currentClass.getName());
        Intrinsics.checkExpressionValueIsNotNull(value, "JvmPrimitiveType.get(currentClass.name)");
        final PrimitiveType primitiveType2 = value.getPrimitiveType();
        Intrinsics.checkExpressionValueIsNotNull(primitiveType2, "JvmPrimitiveType.get(cur\u2026Class.name).primitiveType");
        final PrimitiveType primitiveType = primitiveType2;
        if (dimensions > 0) {
            final ClassId topLevel2 = ClassId.topLevel(primitiveType.getArrayTypeFqName());
            Intrinsics.checkExpressionValueIsNotNull(topLevel2, "ClassId.topLevel(primitiveType.arrayTypeFqName)");
            return new ClassLiteralValue(topLevel2, dimensions - 1);
        }
        final ClassId topLevel3 = ClassId.topLevel(primitiveType.getTypeFqName());
        Intrinsics.checkExpressionValueIsNotNull(topLevel3, "ClassId.topLevel(primitiveType.typeFqName)");
        return new ClassLiteralValue(topLevel3, dimensions);
    }
    
    private final void processAnnotationArgumentValue(final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitor, final Name name, final Object value) {
        final Class clazz = value.getClass();
        if (Intrinsics.areEqual(clazz, Class.class)) {
            if (value == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<*>");
            }
            visitor.visitClassLiteral(name, this.classLiteralValue((Class<?>)value));
        }
        else if (ReflectKotlinClassKt.access$getTYPES_ELIGIBLE_FOR_SIMPLE_VISIT$p().contains(clazz)) {
            visitor.visit(name, value);
        }
        else if (ReflectClassUtilKt.isEnumClassOrSpecializedEnumEntryClass(clazz)) {
            final Class clazz2 = clazz.isEnum() ? clazz : clazz.getEnclosingClass();
            Intrinsics.checkExpressionValueIsNotNull(clazz2, "(if (clazz.isEnum) clazz\u2026lse clazz.enclosingClass)");
            final ClassId classId2;
            final ClassId classId = classId2 = ReflectClassUtilKt.getClassId(clazz2);
            if (value == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Enum<*>");
            }
            final Name identifier = Name.identifier(((Enum)value).name());
            Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier((value as Enum<*>).name)");
            visitor.visitEnum(name, classId2, identifier);
        }
        else if (Annotation.class.isAssignableFrom(clazz)) {
            final Class[] interfaces = clazz.getInterfaces();
            Intrinsics.checkExpressionValueIsNotNull(interfaces, "clazz.interfaces");
            final Class clazz3;
            final Class annotationClass = clazz3 = ArraysKt___ArraysKt.single(interfaces);
            Intrinsics.checkExpressionValueIsNotNull(clazz3, "annotationClass");
            final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation = visitor.visitAnnotation(name, ReflectClassUtilKt.getClassId(clazz3));
            if (visitAnnotation == null) {
                return;
            }
            final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitor2;
            final KotlinJvmBinaryClass.AnnotationArgumentVisitor v = visitor2 = visitAnnotation;
            if (value == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Annotation");
            }
            this.processAnnotationArguments(visitor2, (Annotation)value, annotationClass);
        }
        else {
            if (!clazz.isArray()) {
                throw new UnsupportedOperationException("Unsupported annotation argument value (" + clazz + "): " + value);
            }
            final KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray = visitor.visitArray(name);
            if (visitArray == null) {
                return;
            }
            final KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor v2 = visitArray;
            final Class componentType2;
            final Class componentType = componentType2 = clazz.getComponentType();
            Intrinsics.checkExpressionValueIsNotNull(componentType2, "componentType");
            if (componentType2.isEnum()) {
                final ClassId enumClassId = ReflectClassUtilKt.getClassId(componentType);
                if (value == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<*>");
                }
                for (final Object element : (Object[])value) {
                    final KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor annotationArrayArgumentVisitor = v2;
                    final ClassId classId3 = enumClassId;
                    final Object o = element;
                    if (o == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Enum<*>");
                    }
                    final Name identifier2 = Name.identifier(((Enum)o).name());
                    Intrinsics.checkExpressionValueIsNotNull(identifier2, "Name.identifier((element as Enum<*>).name)");
                    annotationArrayArgumentVisitor.visitEnum(classId3, identifier2);
                }
            }
            else if (Intrinsics.areEqual(componentType, Class.class)) {
                if (value == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<*>");
                }
                for (final Object element2 : (Object[])value) {
                    final KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor annotationArrayArgumentVisitor2 = v2;
                    final Object o2 = element2;
                    if (o2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<*>");
                    }
                    annotationArrayArgumentVisitor2.visitClassLiteral(this.classLiteralValue((Class<?>)o2));
                }
            }
            else {
                if (value == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<*>");
                }
                for (final Object element2 : (Object[])value) {
                    v2.visit(element2);
                }
            }
            v2.visitEnd();
        }
    }
    
    private ReflectClassStructure() {
    }
    
    static {
        INSTANCE = new ReflectClassStructure();
    }
}
