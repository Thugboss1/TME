// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;

public final class JvmBuiltInClassDescriptorFactory implements ClassDescriptorFactory
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final NotNullLazyValue cloneable$delegate;
    private final ModuleDescriptor moduleDescriptor;
    private final Function1<ModuleDescriptor, DeclarationDescriptor> computeContainingDeclaration;
    private static final FqName KOTLIN_FQ_NAME;
    private static final Name CLONEABLE_NAME;
    @NotNull
    private static final ClassId CLONEABLE_CLASS_ID;
    public static final Companion Companion;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JvmBuiltInClassDescriptorFactory.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;")) };
        Companion = new Companion(null);
        KOTLIN_FQ_NAME = KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME;
        final Name shortName = KotlinBuiltIns.FQ_NAMES.cloneable.shortName();
        Intrinsics.checkExpressionValueIsNotNull(shortName, "KotlinBuiltIns.FQ_NAMES.cloneable.shortName()");
        CLONEABLE_NAME = shortName;
        final ClassId topLevel = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.cloneable.toSafe());
        Intrinsics.checkExpressionValueIsNotNull(topLevel, "ClassId.topLevel(KotlinB\u2026NAMES.cloneable.toSafe())");
        CLONEABLE_CLASS_ID = topLevel;
    }
    
    private final ClassDescriptorImpl getCloneable() {
        return StorageKt.getValue((NotNullLazyValue<? extends ClassDescriptorImpl>)this.cloneable$delegate, (Object)this, (KProperty<?>)JvmBuiltInClassDescriptorFactory.$$delegatedProperties[0]);
    }
    
    @Override
    public boolean shouldCreateClass(@NotNull final FqName packageFqName, @NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(packageFqName, "packageFqName");
        Intrinsics.checkParameterIsNotNull(name, "name");
        return Intrinsics.areEqual(name, JvmBuiltInClassDescriptorFactory.CLONEABLE_NAME) && Intrinsics.areEqual(packageFqName, JvmBuiltInClassDescriptorFactory.KOTLIN_FQ_NAME);
    }
    
    @Nullable
    @Override
    public ClassDescriptor createClass(@NotNull final ClassId classId) {
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        return Intrinsics.areEqual(classId, JvmBuiltInClassDescriptorFactory.CLONEABLE_CLASS_ID) ? ((ClassDescriptor)this.getCloneable()) : null;
    }
    
    @NotNull
    @Override
    public Collection<ClassDescriptor> getAllContributedClassesIfPossible(@NotNull final FqName packageFqName) {
        Intrinsics.checkParameterIsNotNull(packageFqName, "packageFqName");
        return (Collection<ClassDescriptor>)(Intrinsics.areEqual(packageFqName, JvmBuiltInClassDescriptorFactory.KOTLIN_FQ_NAME) ? SetsKt__SetsJVMKt.setOf(this.getCloneable()) : ((Collection)SetsKt__SetsKt.emptySet()));
    }
    
    public JvmBuiltInClassDescriptorFactory(@NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor moduleDescriptor, @NotNull final Function1<? super ModuleDescriptor, ? extends DeclarationDescriptor> computeContainingDeclaration) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkParameterIsNotNull(computeContainingDeclaration, "computeContainingDeclaration");
        this.moduleDescriptor = moduleDescriptor;
        this.computeContainingDeclaration = (Function1<ModuleDescriptor, DeclarationDescriptor>)computeContainingDeclaration;
        this.cloneable$delegate = storageManager.createLazyValue((Function0<?>)new JvmBuiltInClassDescriptorFactory$cloneable.JvmBuiltInClassDescriptorFactory$cloneable$2(this, storageManager));
    }
    
    public static final /* synthetic */ ClassId access$getCLONEABLE_CLASS_ID$cp() {
        return JvmBuiltInClassDescriptorFactory.CLONEABLE_CLASS_ID;
    }
    
    public static final class Companion
    {
        @NotNull
        public final ClassId getCLONEABLE_CLASS_ID() {
            return JvmBuiltInClassDescriptorFactory.access$getCLONEABLE_CLASS_ID$cp();
        }
        
        private Companion() {
        }
    }
}
