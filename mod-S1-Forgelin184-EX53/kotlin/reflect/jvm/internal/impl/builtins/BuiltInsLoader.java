// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.functions.Function0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.Lazy;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public interface BuiltInsLoader
{
    public static final Companion Companion = BuiltInsLoader.Companion.$$INSTANCE;
    
    @NotNull
    PackageFragmentProvider createPackageFragmentProvider(@NotNull final StorageManager p0, @NotNull final ModuleDescriptor p1, @NotNull final Iterable<? extends ClassDescriptorFactory> p2, @NotNull final PlatformDependentDeclarationFilter p3, @NotNull final AdditionalClassPartsProvider p4, final boolean p5);
    
    public static final class Companion
    {
        static final /* synthetic */ KProperty[] $$delegatedProperties;
        @NotNull
        private static final Lazy Instance$delegate;
        static final /* synthetic */ Companion $$INSTANCE;
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "Instance", "getInstance()Lorg/jetbrains/kotlin/builtins/BuiltInsLoader;")) };
            $$INSTANCE = new Companion();
            Instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)BuiltInsLoader$Companion$Instance.BuiltInsLoader$Companion$Instance$2.INSTANCE);
        }
        
        @NotNull
        public final BuiltInsLoader getInstance() {
            final Lazy instance$delegate = Companion.Instance$delegate;
            final KProperty kProperty = Companion.$$delegatedProperties[0];
            return (BuiltInsLoader)instance$delegate.getValue();
        }
        
        private Companion() {
        }
    }
}
