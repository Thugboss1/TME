// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.components;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rR\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lkotlin/reflect/jvm/internal/components/PackagePartScopeCache;", "", "resolver", "Lkotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver;", "kotlinClassFinder", "Lkotlin/reflect/jvm/internal/components/ReflectKotlinClassFinder;", "(Lorg/jetbrains/kotlin/load/kotlin/DeserializedDescriptorResolver;Lkotlin/reflect/jvm/internal/components/ReflectKotlinClassFinder;)V", "cache", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getPackagePartScope", "fileClass", "Lkotlin/reflect/jvm/internal/components/ReflectKotlinClass;", "descriptors.runtime" })
public final class PackagePartScopeCache
{
    private final ConcurrentHashMap<ClassId, MemberScope> cache;
    private final DeserializedDescriptorResolver resolver;
    private final ReflectKotlinClassFinder kotlinClassFinder;
    
    @NotNull
    public final MemberScope getPackagePartScope(@NotNull final ReflectKotlinClass fileClass) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "fileClass"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        kotlin/reflect/jvm/internal/components/PackagePartScopeCache.cache:Ljava/util/concurrent/ConcurrentHashMap;
        //    10: checkcast       Ljava/util/concurrent/ConcurrentMap;
        //    13: astore_2       
        //    14: aload_1         /* fileClass */
        //    15: invokevirtual   kotlin/reflect/jvm/internal/components/ReflectKotlinClass.getClassId:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //    18: astore_3        /* key$iv */
        //    19: iconst_0       
        //    20: istore          $i$f$getOrPut
        //    22: aload_2         /* $this$getOrPut$iv */
        //    23: aload_3         /* key$iv */
        //    24: invokeinterface java/util/concurrent/ConcurrentMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    29: dup            
        //    30: ifnull          36
        //    33: goto            488
        //    36: pop            
        //    37: iconst_0       
        //    38: istore          $i$a$-getOrPut-PackagePartScopeCache$getPackagePartScope$1
        //    40: aload_1         /* fileClass */
        //    41: invokevirtual   kotlin/reflect/jvm/internal/components/ReflectKotlinClass.getClassId:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //    44: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    47: dup            
        //    48: ldc             "fileClass.classId.packageFqName"
        //    50: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    53: astore          fqName
        //    55: aload_1         /* fileClass */
        //    56: invokevirtual   kotlin/reflect/jvm/internal/components/ReflectKotlinClass.getClassHeader:()Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader;
        //    59: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader.getKind:()Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
        //    62: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.MULTIFILE_CLASS:Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
        //    65: if_acmpne       238
        //    68: aload_1         /* fileClass */
        //    69: invokevirtual   kotlin/reflect/jvm/internal/components/ReflectKotlinClass.getClassHeader:()Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader;
        //    72: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader.getMultifilePartNames:()Ljava/util/List;
        //    75: checkcast       Ljava/lang/Iterable;
        //    78: astore          $this$mapNotNull$iv
        //    80: iconst_0       
        //    81: istore          $i$f$mapNotNull
        //    83: aload           $this$mapNotNull$iv
        //    85: astore          9
        //    87: new             Ljava/util/ArrayList;
        //    90: dup            
        //    91: invokespecial   java/util/ArrayList.<init>:()V
        //    94: checkcast       Ljava/util/Collection;
        //    97: astore          destination$iv$iv
        //    99: iconst_0       
        //   100: istore          $i$f$mapNotNullTo
        //   102: aload           $this$mapNotNullTo$iv$iv
        //   104: astore          $this$forEach$iv$iv$iv
        //   106: iconst_0       
        //   107: istore          $i$f$forEach
        //   109: aload           $this$forEach$iv$iv$iv
        //   111: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   116: astore          14
        //   118: aload           14
        //   120: invokeinterface java/util/Iterator.hasNext:()Z
        //   125: ifeq            229
        //   128: aload           14
        //   130: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   135: astore          element$iv$iv$iv
        //   137: aload           element$iv$iv$iv
        //   139: astore          element$iv$iv
        //   141: iconst_0       
        //   142: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   144: aload           element$iv$iv
        //   146: checkcast       Ljava/lang/String;
        //   149: astore          partName
        //   151: iconst_0       
        //   152: istore          $i$a$-mapNotNull-PackagePartScopeCache$getPackagePartScope$1$parts$1
        //   154: aload           partName
        //   156: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName.byInternalName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName;
        //   159: dup            
        //   160: ldc             "JvmClassName.byInternalName(partName)"
        //   162: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   165: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName.getFqNameForTopLevelClassMaybeWithDollars:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   168: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   171: dup            
        //   172: ldc             "ClassId.topLevel(JvmClas\u2026velClassMaybeWithDollars)"
        //   174: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   177: astore          classId
        //   179: aload_0         /* this */
        //   180: getfield        kotlin/reflect/jvm/internal/components/PackagePartScopeCache.kotlinClassFinder:Lkotlin/reflect/jvm/internal/components/ReflectKotlinClassFinder;
        //   183: checkcast       Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinClassFinder;
        //   186: aload           classId
        //   188: invokestatic    kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinClassFinderKt.findKotlinClass:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinClassFinder;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;
        //   191: nop            
        //   192: dup            
        //   193: ifnull          224
        //   196: astore          21
        //   198: iconst_0       
        //   199: istore          22
        //   201: iconst_0       
        //   202: istore          23
        //   204: aload           21
        //   206: astore          it$iv$iv
        //   208: iconst_0       
        //   209: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   211: aload           destination$iv$iv
        //   213: aload           it$iv$iv
        //   215: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   220: pop            
        //   221: goto            225
        //   224: pop            
        //   225: nop            
        //   226: goto            118
        //   229: nop            
        //   230: aload           destination$iv$iv
        //   232: checkcast       Ljava/util/List;
        //   235: goto            242
        //   238: aload_1         /* fileClass */
        //   239: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   242: astore          parts
        //   244: new             Lkotlin/reflect/jvm/internal/impl/descriptors/impl/EmptyPackageFragmentDescriptor;
        //   247: dup            
        //   248: aload_0         /* this */
        //   249: getfield        kotlin/reflect/jvm/internal/components/PackagePartScopeCache.resolver:Lkotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver;
        //   252: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.getComponents:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   255: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getModuleDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //   258: aload           fqName
        //   260: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/EmptyPackageFragmentDescriptor.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lkotlin/reflect/jvm/internal/impl/name/FqName;)V
        //   263: astore          packageFragment
        //   265: aload           parts
        //   267: checkcast       Ljava/lang/Iterable;
        //   270: astore          $this$mapNotNull$iv
        //   272: iconst_0       
        //   273: istore          $i$f$mapNotNull
        //   275: aload           $this$mapNotNull$iv
        //   277: astore          11
        //   279: new             Ljava/util/ArrayList;
        //   282: dup            
        //   283: invokespecial   java/util/ArrayList.<init>:()V
        //   286: checkcast       Ljava/util/Collection;
        //   289: astore          destination$iv$iv
        //   291: iconst_0       
        //   292: istore          $i$f$mapNotNullTo
        //   294: aload           $this$mapNotNullTo$iv$iv
        //   296: astore          $this$forEach$iv$iv$iv
        //   298: iconst_0       
        //   299: istore          $i$f$forEach
        //   301: aload           $this$forEach$iv$iv$iv
        //   303: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   308: astore          16
        //   310: aload           16
        //   312: invokeinterface java/util/Iterator.hasNext:()Z
        //   317: ifeq            397
        //   320: aload           16
        //   322: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   327: astore          element$iv$iv$iv
        //   329: aload           element$iv$iv$iv
        //   331: astore          element$iv$iv
        //   333: iconst_0       
        //   334: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   336: aload           element$iv$iv
        //   338: checkcast       Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;
        //   341: astore          part
        //   343: iconst_0       
        //   344: istore          $i$a$-mapNotNull-PackagePartScopeCache$getPackagePartScope$1$scopes$1
        //   346: aload_0         /* this */
        //   347: getfield        kotlin/reflect/jvm/internal/components/PackagePartScopeCache.resolver:Lkotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver;
        //   350: aload           packageFragment
        //   352: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //   355: aload           part
        //   357: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.createKotlinPackagePartScope:(Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;)Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   360: dup            
        //   361: ifnull          392
        //   364: astore          22
        //   366: iconst_0       
        //   367: istore          23
        //   369: iconst_0       
        //   370: istore          24
        //   372: aload           22
        //   374: astore          it$iv$iv
        //   376: iconst_0       
        //   377: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   379: aload           destination$iv$iv
        //   381: aload           it$iv$iv
        //   383: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   388: pop            
        //   389: goto            393
        //   392: pop            
        //   393: nop            
        //   394: goto            310
        //   397: nop            
        //   398: aload           destination$iv$iv
        //   400: checkcast       Ljava/util/List;
        //   403: checkcast       Ljava/lang/Iterable;
        //   406: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   409: astore          scopes
        //   411: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope$Companion;
        //   414: new             Ljava/lang/StringBuilder;
        //   417: dup            
        //   418: invokespecial   java/lang/StringBuilder.<init>:()V
        //   421: ldc             "package "
        //   423: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   426: aload           fqName
        //   428: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   431: ldc             " ("
        //   433: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   436: aload_1         /* fileClass */
        //   437: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   440: bipush          41
        //   442: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   445: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   448: aload           scopes
        //   450: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope$Companion.create:(Ljava/lang/String;Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   453: nop            
        //   454: astore          28
        //   456: iconst_0       
        //   457: istore          29
        //   459: iconst_0       
        //   460: istore          30
        //   462: aload           28
        //   464: astore          default$iv
        //   466: iconst_0       
        //   467: istore          $i$a$-let-MapsKt__MapsJVMKt$getOrPut$1$iv
        //   469: aload_2         /* $this$getOrPut$iv */
        //   470: aload_3         /* key$iv */
        //   471: aload           default$iv
        //   473: invokeinterface java/util/concurrent/ConcurrentMap.putIfAbsent:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   478: dup            
        //   479: ifnull          485
        //   482: goto            488
        //   485: pop            
        //   486: aload           default$iv
        //   488: nop            
        //   489: dup            
        //   490: ldc             "cache.getOrPut(fileClass\u2026ileClass)\", scopes)\n    }"
        //   492: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   495: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   498: areturn        
        //    StackMapTable: 00 0D FF 00 24 00 04 07 00 02 07 00 2F 07 00 2D 07 00 39 00 01 07 00 04 FF 00 51 00 0F 07 00 02 07 00 2F 07 00 2D 07 00 39 00 00 07 00 66 00 00 00 07 00 60 00 00 00 07 00 68 00 00 F7 00 69 07 00 93 00 FF 00 03 00 0B 07 00 02 07 00 2F 07 00 2D 07 00 39 00 00 07 00 66 00 00 00 07 00 60 00 00 FF 00 08 00 07 07 00 02 07 00 2F 07 00 2D 07 00 39 00 00 07 00 66 00 00 43 07 00 95 FF 00 43 00 11 07 00 02 07 00 2F 07 00 2D 07 00 39 00 00 07 00 66 07 00 9D 00 00 00 00 07 00 60 00 00 00 07 00 68 00 00 F7 00 51 07 00 B6 00 FF 00 03 00 0D 00 07 00 2F 07 00 2D 07 00 39 00 00 07 00 66 00 00 00 00 00 07 00 60 00 00 FF 00 57 00 20 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 B6 00 01 07 00 04 FF 00 02 00 00 00 01 07 00 04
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
    
    public PackagePartScopeCache(@NotNull final DeserializedDescriptorResolver resolver, @NotNull final ReflectKotlinClassFinder kotlinClassFinder) {
        Intrinsics.checkParameterIsNotNull(resolver, "resolver");
        Intrinsics.checkParameterIsNotNull(kotlinClassFinder, "kotlinClassFinder");
        this.resolver = resolver;
        this.kotlinClassFinder = kotlinClassFinder;
        this.cache = new ConcurrentHashMap<ClassId, MemberScope>();
    }
}
