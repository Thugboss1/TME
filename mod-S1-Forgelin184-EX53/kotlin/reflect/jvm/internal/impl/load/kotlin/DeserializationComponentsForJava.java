// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsSettings;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;

public final class DeserializationComponentsForJava
{
    @NotNull
    private final DeserializationComponents components;
    
    @NotNull
    public final DeserializationComponents getComponents() {
        return this.components;
    }
    
    public DeserializationComponentsForJava(@NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor moduleDescriptor, @NotNull final DeserializationConfiguration configuration, @NotNull final JavaClassDataFinder classDataFinder, @NotNull final BinaryClassAnnotationAndConstantLoaderImpl annotationAndConstantLoader, @NotNull final LazyJavaPackageFragmentProvider packageFragmentProvider, @NotNull final NotFoundClasses notFoundClasses, @NotNull final ErrorReporter errorReporter, @NotNull final LookupTracker lookupTracker, @NotNull final ContractDeserializer contractDeserializer) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkParameterIsNotNull(configuration, "configuration");
        Intrinsics.checkParameterIsNotNull(classDataFinder, "classDataFinder");
        Intrinsics.checkParameterIsNotNull(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.checkParameterIsNotNull(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkParameterIsNotNull(notFoundClasses, "notFoundClasses");
        Intrinsics.checkParameterIsNotNull(errorReporter, "errorReporter");
        Intrinsics.checkParameterIsNotNull(lookupTracker, "lookupTracker");
        Intrinsics.checkParameterIsNotNull(contractDeserializer, "contractDeserializer");
        KotlinBuiltIns builtIns;
        if (!((builtIns = moduleDescriptor.getBuiltIns()) instanceof JvmBuiltIns)) {
            builtIns = null;
        }
        final JvmBuiltIns jvmBuiltIns = (JvmBuiltIns)builtIns;
        final ClassDataFinder classDataFinder2 = classDataFinder;
        final AnnotationAndConstantLoader annotationAndConstantLoader2 = annotationAndConstantLoader;
        final PackageFragmentProvider packageFragmentProvider2 = packageFragmentProvider;
        final LocalClassifierTypeSettings localClassifierTypeSettings = LocalClassifierTypeSettings.Default.INSTANCE;
        final FlexibleTypeDeserializer flexibleTypeDeserializer = JavaFlexibleTypeDeserializer.INSTANCE;
        final Iterable fictitiousClassDescriptorFactories = CollectionsKt__CollectionsKt.emptyList();
        final JvmBuiltIns jvmBuiltIns2 = jvmBuiltIns;
        AdditionalClassPartsProvider additionalClassPartsProvider = null;
        Label_0166: {
            if (jvmBuiltIns2 != null) {
                final JvmBuiltInsSettings settings = jvmBuiltIns2.getSettings();
                if (settings != null) {
                    additionalClassPartsProvider = settings;
                    break Label_0166;
                }
            }
            additionalClassPartsProvider = AdditionalClassPartsProvider.None.INSTANCE;
        }
        final JvmBuiltIns jvmBuiltIns3 = jvmBuiltIns;
        PlatformDependentDeclarationFilter platformDependentDeclarationFilter = null;
        Label_0192: {
            if (jvmBuiltIns3 != null) {
                final JvmBuiltInsSettings settings2 = jvmBuiltIns3.getSettings();
                if (settings2 != null) {
                    platformDependentDeclarationFilter = settings2;
                    break Label_0192;
                }
            }
            platformDependentDeclarationFilter = PlatformDependentDeclarationFilter.NoPlatformDependent.INSTANCE;
        }
        this.components = new DeserializationComponents(storageManager, moduleDescriptor, configuration, classDataFinder2, annotationAndConstantLoader2, packageFragmentProvider2, localClassifierTypeSettings, errorReporter, lookupTracker, flexibleTypeDeserializer, fictitiousClassDescriptorFactories, notFoundClasses, contractDeserializer, additionalClassPartsProvider, platformDependentDeclarationFilter, JvmProtoBufUtil.INSTANCE.getEXTENSION_REGISTRY());
    }
}
