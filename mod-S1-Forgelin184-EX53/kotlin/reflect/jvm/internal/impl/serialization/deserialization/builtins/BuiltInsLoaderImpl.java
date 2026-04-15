// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Set;
import java.io.InputStream;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader;

public final class BuiltInsLoaderImpl implements BuiltInsLoader
{
    private final BuiltInsResourceLoader resourceLoader;
    
    @NotNull
    @Override
    public PackageFragmentProvider createPackageFragmentProvider(@NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor builtInsModule, @NotNull final Iterable<? extends ClassDescriptorFactory> classDescriptorFactories, @NotNull final PlatformDependentDeclarationFilter platformDependentDeclarationFilter, @NotNull final AdditionalClassPartsProvider additionalClassPartsProvider, final boolean isFallback) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(builtInsModule, "builtInsModule");
        Intrinsics.checkParameterIsNotNull(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.checkParameterIsNotNull(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkParameterIsNotNull(additionalClassPartsProvider, "additionalClassPartsProvider");
        final Set<FqName> built_INS_PACKAGE_FQ_NAMES = KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAMES;
        Intrinsics.checkExpressionValueIsNotNull(built_INS_PACKAGE_FQ_NAMES, "KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAMES");
        return this.createBuiltInPackageFragmentProvider(storageManager, builtInsModule, built_INS_PACKAGE_FQ_NAMES, classDescriptorFactories, platformDependentDeclarationFilter, additionalClassPartsProvider, isFallback, (Function1<? super String, ? extends InputStream>)new BuiltInsLoaderImpl$createPackageFragmentProvider.BuiltInsLoaderImpl$createPackageFragmentProvider$1(this.resourceLoader));
    }
    
    @NotNull
    public final PackageFragmentProvider createBuiltInPackageFragmentProvider(@NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor module, @NotNull final Set<FqName> packageFqNames, @NotNull final Iterable<? extends ClassDescriptorFactory> classDescriptorFactories, @NotNull final PlatformDependentDeclarationFilter platformDependentDeclarationFilter, @NotNull final AdditionalClassPartsProvider additionalClassPartsProvider, final boolean isFallback, @NotNull final Function1<? super String, ? extends InputStream> loadResource) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "storageManager"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* module */
        //     7: ldc             "module"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* packageFqNames */
        //    13: ldc             "packageFqNames"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           classDescriptorFactories
        //    20: ldc             "classDescriptorFactories"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload           platformDependentDeclarationFilter
        //    27: ldc             "platformDependentDeclarationFilter"
        //    29: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: aload           additionalClassPartsProvider
        //    34: ldc             "additionalClassPartsProvider"
        //    36: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    39: aload           loadResource
        //    41: ldc             "loadResource"
        //    43: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    46: aload_3         /* packageFqNames */
        //    47: checkcast       Ljava/lang/Iterable;
        //    50: astore          $this$map$iv
        //    52: iconst_0       
        //    53: istore          $i$f$map
        //    55: aload           $this$map$iv
        //    57: astore          12
        //    59: new             Ljava/util/ArrayList;
        //    62: dup            
        //    63: aload           $this$map$iv
        //    65: bipush          10
        //    67: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    70: invokespecial   java/util/ArrayList.<init>:(I)V
        //    73: checkcast       Ljava/util/Collection;
        //    76: astore          destination$iv$iv
        //    78: iconst_0       
        //    79: istore          $i$f$mapTo
        //    81: aload           $this$mapTo$iv$iv
        //    83: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    88: astore          15
        //    90: aload           15
        //    92: invokeinterface java/util/Iterator.hasNext:()Z
        //    97: ifeq            216
        //   100: aload           15
        //   102: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   107: astore          item$iv$iv
        //   109: aload           destination$iv$iv
        //   111: aload           item$iv$iv
        //   113: checkcast       Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   116: astore          17
        //   118: astore          21
        //   120: iconst_0       
        //   121: istore          $i$a$-map-BuiltInsLoaderImpl$createBuiltInPackageFragmentProvider$packageFragments$1
        //   123: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol;
        //   126: aload           fqName
        //   128: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol.getBuiltInsFilePath:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Ljava/lang/String;
        //   131: astore          resourcePath
        //   133: aload           loadResource
        //   135: aload           resourcePath
        //   137: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   142: checkcast       Ljava/io/InputStream;
        //   145: dup            
        //   146: ifnull          152
        //   149: goto            184
        //   152: pop            
        //   153: new             Ljava/lang/IllegalStateException;
        //   156: dup            
        //   157: new             Ljava/lang/StringBuilder;
        //   160: dup            
        //   161: invokespecial   java/lang/StringBuilder.<init>:()V
        //   164: ldc             "Resource not found in classpath: "
        //   166: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   169: aload           resourcePath
        //   171: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   174: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   177: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   180: checkcast       Ljava/lang/Throwable;
        //   183: athrow         
        //   184: astore          inputStream
        //   186: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl.Companion:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl$Companion;
        //   189: aload           fqName
        //   191: aload_1         /* storageManager */
        //   192: aload_2         /* module */
        //   193: aload           inputStream
        //   195: iload           isFallback
        //   197: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl$Companion.create:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Ljava/io/InputStream;Z)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl;
        //   200: nop            
        //   201: astore          22
        //   203: aload           21
        //   205: aload           22
        //   207: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   212: pop            
        //   213: goto            90
        //   216: aload           destination$iv$iv
        //   218: checkcast       Ljava/util/List;
        //   221: astore          packageFragments
        //   223: new             Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProviderImpl;
        //   226: dup            
        //   227: aload           packageFragments
        //   229: checkcast       Ljava/util/Collection;
        //   232: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProviderImpl.<init>:(Ljava/util/Collection;)V
        //   235: astore          provider
        //   237: new             Lkotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses;
        //   240: dup            
        //   241: aload_1         /* storageManager */
        //   242: aload_2         /* module */
        //   243: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;)V
        //   246: astore          notFoundClasses
        //   248: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   251: dup            
        //   252: aload_1         /* storageManager */
        //   253: aload_2         /* module */
        //   254: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration$Default.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration$Default;
        //   257: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration;
        //   260: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializedClassDataFinder;
        //   263: dup            
        //   264: aload           provider
        //   266: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;
        //   269: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializedClassDataFinder.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;)V
        //   272: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDataFinder;
        //   275: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl;
        //   278: dup            
        //   279: aload_2         /* module */
        //   280: aload           notFoundClasses
        //   282: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol;
        //   285: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //   288: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses;Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;)V
        //   291: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoader;
        //   294: aload           provider
        //   296: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;
        //   299: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/LocalClassifierTypeSettings$Default.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/LocalClassifierTypeSettings$Default;
        //   302: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/LocalClassifierTypeSettings;
        //   305: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter.DO_NOTHING:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
        //   308: dup            
        //   309: ldc             "ErrorReporter.DO_NOTHING"
        //   311: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   314: getstatic       kotlin/reflect/jvm/internal/impl/incremental/components/LookupTracker$DO_NOTHING.INSTANCE:Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupTracker$DO_NOTHING;
        //   317: checkcast       Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupTracker;
        //   320: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/FlexibleTypeDeserializer$ThrowException.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/FlexibleTypeDeserializer$ThrowException;
        //   323: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/FlexibleTypeDeserializer;
        //   326: aload           classDescriptorFactories
        //   328: aload           notFoundClasses
        //   330: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/ContractDeserializer.Companion:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ContractDeserializer$Companion;
        //   333: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ContractDeserializer$Companion.getDEFAULT:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ContractDeserializer;
        //   336: aload           additionalClassPartsProvider
        //   338: aload           platformDependentDeclarationFilter
        //   340: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol;
        //   343: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol.getExtensionRegistry:()Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;
        //   346: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDataFinder;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoader;Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/LocalClassifierTypeSettings;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupTracker;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/FlexibleTypeDeserializer;Ljava/lang/Iterable;Lkotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ContractDeserializer;Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/AdditionalClassPartsProvider;Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/PlatformDependentDeclarationFilter;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)V
        //   349: astore          components
        //   351: aload           packageFragments
        //   353: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   358: astore          14
        //   360: aload           14
        //   362: invokeinterface java/util/Iterator.hasNext:()Z
        //   367: ifeq            392
        //   370: aload           14
        //   372: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   377: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl;
        //   380: astore          packageFragment
        //   382: aload           packageFragment
        //   384: aload           components
        //   386: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl.initialize:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;)V
        //   389: goto            360
        //   392: aload           provider
        //   394: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;
        //   397: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/FqName;>;Ljava/lang/Iterable<+Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/ClassDescriptorFactory;>;Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/PlatformDependentDeclarationFilter;Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/AdditionalClassPartsProvider;ZLkotlin/jvm/functions/Function1<-Ljava/lang/String;+Ljava/io/InputStream;>;)Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;
        //    StackMapTable: 00 06 FF 00 5A 00 10 00 07 00 59 07 00 5B 00 07 00 46 07 00 5D 07 00 5F 01 07 00 31 00 00 00 00 07 00 53 00 07 00 61 00 00 FF 00 3D 00 14 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 7D 00 01 07 00 7B FF 00 1F 00 16 00 07 00 59 07 00 5B 00 07 00 46 07 00 5D 07 00 5F 01 07 00 31 00 00 00 00 07 00 53 00 07 00 61 00 07 00 6B 00 00 00 07 00 53 00 01 07 00 7B FF 00 1F 00 0E 00 07 00 59 07 00 5B 00 07 00 46 07 00 5D 07 00 5F 00 00 00 00 00 00 07 00 53 00 00 FF 00 8F 00 0F 00 00 00 00 00 00 00 00 00 00 07 00 A7 00 07 00 B1 00 07 00 61 00 00 FF 00 1F 00 0B 00 00 00 00 00 00 00 00 00 00 07 00 A7 00 00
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
    
    public BuiltInsLoaderImpl() {
        this.resourceLoader = new BuiltInsResourceLoader();
    }
}
