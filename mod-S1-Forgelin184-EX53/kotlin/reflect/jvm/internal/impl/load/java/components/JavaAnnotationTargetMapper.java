// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.TuplesKt;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import java.util.EnumSet;
import java.util.Map;

public final class JavaAnnotationTargetMapper
{
    private static final Map<String, EnumSet<KotlinTarget>> targetNameLists;
    private static final Map<String, KotlinRetention> retentionNameList;
    public static final JavaAnnotationTargetMapper INSTANCE;
    
    @NotNull
    public final Set<KotlinTarget> mapJavaTargetArgumentByName(@Nullable final String argumentName) {
        final EnumSet set = JavaAnnotationTargetMapper.targetNameLists.get(argumentName);
        return (Set<KotlinTarget>)((set != null) ? set : SetsKt__SetsKt.emptySet());
    }
    
    @NotNull
    public final ConstantValue<?> mapJavaTargetArguments$descriptors_jvm(@NotNull final List<? extends JavaAnnotationArgument> arguments) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "arguments"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* arguments */
        //     7: checkcast       Ljava/lang/Iterable;
        //    10: astore_3        /* $this$filterIsInstance$iv */
        //    11: iconst_0       
        //    12: istore          $i$f$filterIsInstance
        //    14: aload_3         /* $this$filterIsInstance$iv */
        //    15: astore          5
        //    17: new             Ljava/util/ArrayList;
        //    20: dup            
        //    21: invokespecial   java/util/ArrayList.<init>:()V
        //    24: checkcast       Ljava/util/Collection;
        //    27: astore          destination$iv$iv
        //    29: iconst_0       
        //    30: istore          $i$f$filterIsInstanceTo
        //    32: aload           $this$filterIsInstanceTo$iv$iv
        //    34: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    39: astore          8
        //    41: aload           8
        //    43: invokeinterface java/util/Iterator.hasNext:()Z
        //    48: ifeq            81
        //    51: aload           8
        //    53: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    58: astore          element$iv$iv
        //    60: aload           element$iv$iv
        //    62: instanceof      Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaEnumValueAnnotationArgument;
        //    65: ifeq            41
        //    68: aload           destination$iv$iv
        //    70: aload           element$iv$iv
        //    72: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    77: pop            
        //    78: goto            41
        //    81: aload           destination$iv$iv
        //    83: checkcast       Ljava/util/List;
        //    86: checkcast       Ljava/lang/Iterable;
        //    89: astore_3        /* $this$flatMap$iv */
        //    90: iconst_0       
        //    91: istore          $i$f$flatMap
        //    93: aload_3         /* $this$flatMap$iv */
        //    94: astore          5
        //    96: new             Ljava/util/ArrayList;
        //    99: dup            
        //   100: invokespecial   java/util/ArrayList.<init>:()V
        //   103: checkcast       Ljava/util/Collection;
        //   106: astore          destination$iv$iv
        //   108: iconst_0       
        //   109: istore          $i$f$flatMapTo
        //   111: aload           $this$flatMapTo$iv$iv
        //   113: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   118: astore          8
        //   120: aload           8
        //   122: invokeinterface java/util/Iterator.hasNext:()Z
        //   127: ifeq            190
        //   130: aload           8
        //   132: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   137: astore          element$iv$iv
        //   139: aload           element$iv$iv
        //   141: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaEnumValueAnnotationArgument;
        //   144: astore          it
        //   146: iconst_0       
        //   147: istore          $i$a$-flatMap-JavaAnnotationTargetMapper$mapJavaTargetArguments$kotlinTargets$1
        //   149: getstatic       kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationTargetMapper.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationTargetMapper;
        //   152: aload           it
        //   154: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaEnumValueAnnotationArgument.getEntryName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   159: dup            
        //   160: ifnull          169
        //   163: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   166: goto            171
        //   169: pop            
        //   170: aconst_null    
        //   171: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationTargetMapper.mapJavaTargetArgumentByName:(Ljava/lang/String;)Ljava/util/Set;
        //   174: checkcast       Ljava/lang/Iterable;
        //   177: astore          list$iv$iv
        //   179: aload           destination$iv$iv
        //   181: aload           list$iv$iv
        //   183: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   186: pop            
        //   187: goto            120
        //   190: aload           destination$iv$iv
        //   192: checkcast       Ljava/util/List;
        //   195: checkcast       Ljava/lang/Iterable;
        //   198: astore_3        /* $this$map$iv */
        //   199: iconst_0       
        //   200: istore          $i$f$map
        //   202: aload_3         /* $this$map$iv */
        //   203: astore          5
        //   205: new             Ljava/util/ArrayList;
        //   208: dup            
        //   209: aload_3         /* $this$map$iv */
        //   210: bipush          10
        //   212: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   215: invokespecial   java/util/ArrayList.<init>:(I)V
        //   218: checkcast       Ljava/util/Collection;
        //   221: astore          destination$iv$iv
        //   223: iconst_0       
        //   224: istore          $i$f$mapTo
        //   226: aload           $this$mapTo$iv$iv
        //   228: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   233: astore          8
        //   235: aload           8
        //   237: invokeinterface java/util/Iterator.hasNext:()Z
        //   242: ifeq            319
        //   245: aload           8
        //   247: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   252: astore          item$iv$iv
        //   254: aload           destination$iv$iv
        //   256: aload           item$iv$iv
        //   258: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   261: astore          10
        //   263: astore          12
        //   265: iconst_0       
        //   266: istore          $i$a$-map-JavaAnnotationTargetMapper$mapJavaTargetArguments$kotlinTargets$2
        //   268: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue;
        //   271: dup            
        //   272: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   275: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.annotationTarget:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   278: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   281: dup            
        //   282: ldc             "ClassId.topLevel(KotlinB\u2026Q_NAMES.annotationTarget)"
        //   284: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   287: aload           kotlinTarget
        //   289: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.name:()Ljava/lang/String;
        //   292: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   295: dup            
        //   296: ldc             "Name.identifier(kotlinTarget.name)"
        //   298: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   301: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/Name;)V
        //   304: astore          13
        //   306: aload           12
        //   308: aload           13
        //   310: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   315: pop            
        //   316: goto            235
        //   319: aload           destination$iv$iv
        //   321: checkcast       Ljava/util/List;
        //   324: astore_2        /* kotlinTargets */
        //   325: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //   328: dup            
        //   329: aload_2         /* kotlinTargets */
        //   330: getstatic       kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationTargetMapper$mapJavaTargetArguments$1.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationTargetMapper$mapJavaTargetArguments$1;
        //   333: checkcast       Lkotlin/jvm/functions/Function1;
        //   336: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.<init>:(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
        //   339: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   342: areturn        
        //    Signature:
        //  (Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;>;)Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue<*>;
        //    StackMapTable: 00 08 FF 00 29 00 09 00 00 00 00 00 00 07 00 3B 00 07 00 41 00 00 F9 00 27 FD 00 26 00 07 00 41 FF 00 30 00 09 00 00 00 00 00 00 07 00 3B 00 07 00 41 00 02 07 00 02 07 00 59 FF 00 01 00 09 00 00 00 00 00 00 07 00 3B 00 07 00 41 00 02 07 00 02 07 00 5F F9 00 12 FD 00 2C 00 07 00 41 F9 00 53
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
    public final ConstantValue<?> mapJavaRetentionArgument$descriptors_jvm(@Nullable final JavaAnnotationArgument element) {
        JavaAnnotationArgument javaAnnotationArgument = element;
        if (!(element instanceof JavaEnumValueAnnotationArgument)) {
            javaAnnotationArgument = null;
        }
        final JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument = (JavaEnumValueAnnotationArgument)javaAnnotationArgument;
        EnumValue enumValue;
        if (javaEnumValueAnnotationArgument != null) {
            final JavaEnumValueAnnotationArgument it = javaEnumValueAnnotationArgument;
            final int n = 0;
            final Map<String, KotlinRetention> retentionNameList = JavaAnnotationTargetMapper.retentionNameList;
            final Name entryName = it.getEntryName();
            final KotlinRetention kotlinRetention = retentionNameList.get((entryName != null) ? entryName.asString() : null);
            if (kotlinRetention != null) {
                final KotlinRetention retention = kotlinRetention;
                final int n2 = 0;
                final ClassId topLevel;
                final Name identifier;
                enumValue = new EnumValue(topLevel, identifier);
                topLevel = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.annotationRetention);
                Intrinsics.checkExpressionValueIsNotNull(topLevel, "ClassId.topLevel(KotlinB\u2026AMES.annotationRetention)");
                identifier = Name.identifier(retention.name());
                Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(retention.name)");
            }
            else {
                enumValue = null;
            }
        }
        else {
            enumValue = null;
        }
        return enumValue;
    }
    
    private JavaAnnotationTargetMapper() {
    }
    
    static {
        INSTANCE = new JavaAnnotationTargetMapper();
        targetNameLists = MapsKt__MapsKt.mapOf(TuplesKt.to("PACKAGE", EnumSet.noneOf(KotlinTarget.class)), TuplesKt.to("TYPE", EnumSet.of((Enum)KotlinTarget.CLASS, (Enum)KotlinTarget.FILE)), TuplesKt.to("ANNOTATION_TYPE", EnumSet.of((Enum)KotlinTarget.ANNOTATION_CLASS)), TuplesKt.to("TYPE_PARAMETER", EnumSet.of((Enum)KotlinTarget.TYPE_PARAMETER)), TuplesKt.to("FIELD", EnumSet.of((Enum)KotlinTarget.FIELD)), TuplesKt.to("LOCAL_VARIABLE", EnumSet.of((Enum)KotlinTarget.LOCAL_VARIABLE)), TuplesKt.to("PARAMETER", EnumSet.of((Enum)KotlinTarget.VALUE_PARAMETER)), TuplesKt.to("CONSTRUCTOR", EnumSet.of((Enum)KotlinTarget.CONSTRUCTOR)), TuplesKt.to("METHOD", EnumSet.of(KotlinTarget.FUNCTION, KotlinTarget.PROPERTY_GETTER, (Enum)KotlinTarget.PROPERTY_SETTER)), TuplesKt.to("TYPE_USE", EnumSet.of((Enum)KotlinTarget.TYPE)));
        retentionNameList = MapsKt__MapsKt.mapOf(TuplesKt.to("RUNTIME", KotlinRetention.RUNTIME), TuplesKt.to("CLASS", KotlinRetention.BINARY), TuplesKt.to("SOURCE", KotlinRetention.SOURCE));
    }
}
