// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.functions.Function0;
import kotlin.LazyThreadSafetyMode;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import org.jetbrains.annotations.NotNull;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

public final class ReflectionTypes
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final Lazy kotlinReflectScope$delegate;
    @NotNull
    private final ClassLookup kClass$delegate;
    @NotNull
    private final ClassLookup kProperty$delegate;
    @NotNull
    private final ClassLookup kProperty0$delegate;
    @NotNull
    private final ClassLookup kProperty1$delegate;
    @NotNull
    private final ClassLookup kProperty2$delegate;
    @NotNull
    private final ClassLookup kMutableProperty0$delegate;
    @NotNull
    private final ClassLookup kMutableProperty1$delegate;
    @NotNull
    private final ClassLookup kMutableProperty2$delegate;
    private final NotFoundClasses notFoundClasses;
    public static final Companion Companion;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ReflectionTypes.class), "kotlinReflectScope", "getKotlinReflectScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ReflectionTypes.class), "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ReflectionTypes.class), "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ReflectionTypes.class), "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ReflectionTypes.class), "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ReflectionTypes.class), "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ReflectionTypes.class), "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ReflectionTypes.class), "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ReflectionTypes.class), "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")) };
        Companion = new Companion(null);
    }
    
    private final MemberScope getKotlinReflectScope() {
        final Lazy kotlinReflectScope$delegate = this.kotlinReflectScope$delegate;
        final KProperty kProperty = ReflectionTypes.$$delegatedProperties[0];
        return (MemberScope)kotlinReflectScope$delegate.getValue();
    }
    
    private final ClassDescriptor find(final String className, final int numberOfTypeParameters) {
        final Name identifier = Name.identifier(className);
        Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(className)");
        final Name name = identifier;
        ClassifierDescriptor contributedClassifier;
        if (!((contributedClassifier = this.getKotlinReflectScope().getContributedClassifier(name, NoLookupLocation.FROM_REFLECTION)) instanceof ClassDescriptor)) {
            contributedClassifier = null;
        }
        ClassDescriptor class1;
        if ((class1 = (ClassDescriptor)contributedClassifier) == null) {
            class1 = this.notFoundClasses.getClass(new ClassId(ReflectionTypesKt.getKOTLIN_REFLECT_FQ_NAME(), name), CollectionsKt__CollectionsJVMKt.listOf(numberOfTypeParameters));
        }
        return class1;
    }
    
    @NotNull
    public final ClassDescriptor getKClass() {
        return this.kClass$delegate.getValue(this, ReflectionTypes.$$delegatedProperties[1]);
    }
    
    public ReflectionTypes(@NotNull final ModuleDescriptor module, @NotNull final NotFoundClasses notFoundClasses) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        Intrinsics.checkParameterIsNotNull(notFoundClasses, "notFoundClasses");
        this.notFoundClasses = notFoundClasses;
        this.kotlinReflectScope$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new ReflectionTypes$kotlinReflectScope.ReflectionTypes$kotlinReflectScope$2(module));
        this.kClass$delegate = new ClassLookup(1);
        this.kProperty$delegate = new ClassLookup(1);
        this.kProperty0$delegate = new ClassLookup(1);
        this.kProperty1$delegate = new ClassLookup(2);
        this.kProperty2$delegate = new ClassLookup(3);
        this.kMutableProperty0$delegate = new ClassLookup(1);
        this.kMutableProperty1$delegate = new ClassLookup(2);
        this.kMutableProperty2$delegate = new ClassLookup(3);
    }
    
    private static final class ClassLookup
    {
        private final int numberOfTypeParameters;
        
        @NotNull
        public final ClassDescriptor getValue(@NotNull final ReflectionTypes types, @NotNull final KProperty<?> property) {
            Intrinsics.checkParameterIsNotNull(types, "types");
            Intrinsics.checkParameterIsNotNull(property, "property");
            return types.find(StringsKt__StringsJVMKt.capitalize(property.getName()), this.numberOfTypeParameters);
        }
        
        public ClassLookup(final int numberOfTypeParameters) {
            this.numberOfTypeParameters = numberOfTypeParameters;
        }
    }
    
    public static final class Companion
    {
        @Nullable
        public final KotlinType createKPropertyStarType(@NotNull final ModuleDescriptor module) {
            Intrinsics.checkParameterIsNotNull(module, "module");
            final ClassId kProperty = KotlinBuiltIns.FQ_NAMES.kProperty;
            Intrinsics.checkExpressionValueIsNotNull(kProperty, "KotlinBuiltIns.FQ_NAMES.kProperty");
            final ClassDescriptor classAcrossModuleDependencies = FindClassInModuleKt.findClassAcrossModuleDependencies(module, kProperty);
            if (classAcrossModuleDependencies != null) {
                final ClassDescriptor kPropertyClass = classAcrossModuleDependencies;
                final Annotations empty = Annotations.Companion.getEMPTY();
                final ClassDescriptor descriptor = kPropertyClass;
                final TypeConstructor typeConstructor = kPropertyClass.getTypeConstructor();
                Intrinsics.checkExpressionValueIsNotNull(typeConstructor, "kPropertyClass.typeConstructor");
                final List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
                Intrinsics.checkExpressionValueIsNotNull(parameters, "kPropertyClass.typeConstructor.parameters");
                final Object single = CollectionsKt___CollectionsKt.single((List<?>)parameters);
                Intrinsics.checkExpressionValueIsNotNull(single, "kPropertyClass.typeConstructor.parameters.single()");
                return KotlinTypeFactory.simpleNotNullType(empty, descriptor, CollectionsKt__CollectionsJVMKt.listOf(new StarProjectionImpl((TypeParameterDescriptor)single)));
            }
            return null;
        }
        
        private Companion() {
        }
    }
}
