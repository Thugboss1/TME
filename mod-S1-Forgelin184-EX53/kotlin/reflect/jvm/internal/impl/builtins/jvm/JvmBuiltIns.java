// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;

public final class JvmBuiltIns extends KotlinBuiltIns
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private ModuleDescriptor ownerModuleDescriptor;
    private boolean isAdditionalBuiltInsFeatureSupported;
    @NotNull
    private final NotNullLazyValue settings$delegate;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JvmBuiltIns.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsSettings;")) };
    }
    
    public final void initialize(@NotNull final ModuleDescriptor moduleDescriptor, final boolean isAdditionalBuiltInsFeatureSupported) {
        Intrinsics.checkParameterIsNotNull(moduleDescriptor, "moduleDescriptor");
        final boolean b = this.ownerModuleDescriptor == null;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)"JvmBuiltins repeated initialization");
        }
        this.ownerModuleDescriptor = moduleDescriptor;
        this.isAdditionalBuiltInsFeatureSupported = isAdditionalBuiltInsFeatureSupported;
    }
    
    @NotNull
    public final JvmBuiltInsSettings getSettings() {
        return StorageKt.getValue((NotNullLazyValue<? extends JvmBuiltInsSettings>)this.settings$delegate, (Object)this, (KProperty<?>)JvmBuiltIns.$$delegatedProperties[0]);
    }
    
    @NotNull
    @Override
    protected PlatformDependentDeclarationFilter getPlatformDependentDeclarationFilter() {
        return this.getSettings();
    }
    
    @NotNull
    @Override
    protected AdditionalClassPartsProvider getAdditionalClassPartsProvider() {
        return this.getSettings();
    }
    
    @NotNull
    @Override
    protected List<ClassDescriptorFactory> getClassDescriptorFactories() {
        final Iterable<ClassDescriptorFactory> classDescriptorFactories = super.getClassDescriptorFactories();
        Intrinsics.checkExpressionValueIsNotNull(classDescriptorFactories, "super.getClassDescriptorFactories()");
        final StorageManager storageManager = this.getStorageManager();
        Intrinsics.checkExpressionValueIsNotNull(storageManager, "storageManager");
        final ModuleDescriptorImpl builtInsModule = this.getBuiltInsModule();
        Intrinsics.checkExpressionValueIsNotNull(builtInsModule, "builtInsModule");
        return (List<ClassDescriptorFactory>)CollectionsKt___CollectionsKt.plus((Iterable<? extends JvmBuiltInClassDescriptorFactory>)classDescriptorFactories, new JvmBuiltInClassDescriptorFactory(storageManager, builtInsModule, null, 4, null));
    }
    
    public JvmBuiltIns(@NotNull final StorageManager storageManager, @NotNull final Kind kind) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        super(storageManager);
        this.isAdditionalBuiltInsFeatureSupported = true;
        this.settings$delegate = storageManager.createLazyValue((Function0<?>)new JvmBuiltIns$settings.JvmBuiltIns$settings$2(this, storageManager));
        switch (JvmBuiltIns$WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 2: {
                this.createBuiltInsModule(false);
                break;
            }
            case 3: {
                this.createBuiltInsModule(true);
                break;
            }
        }
    }
    
    public enum Kind
    {
        FROM_DEPENDENCIES, 
        FROM_CLASS_LOADER, 
        FALLBACK;
    }
}
