// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.descriptors.Substitutable;
import kotlin.jvm.internal.Intrinsics;
import java.util.HashMap;
import java.util.Collection;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.Lazy;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.KProperty;

public final class SubstitutingScope implements MemberScope
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final TypeSubstitutor substitutor;
    private Map<DeclarationDescriptor, DeclarationDescriptor> substitutedDescriptors;
    private final Lazy _allDescriptors$delegate;
    private final MemberScope workerScope;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SubstitutingScope.class), "_allDescriptors", "get_allDescriptors()Ljava/util/Collection;")) };
    }
    
    private final Collection<DeclarationDescriptor> get_allDescriptors() {
        final Lazy allDescriptors$delegate = this._allDescriptors$delegate;
        final KProperty kProperty = SubstitutingScope.$$delegatedProperties[0];
        return (Collection<DeclarationDescriptor>)allDescriptors$delegate.getValue();
    }
    
    private final <D extends DeclarationDescriptor> D substitute(final D descriptor) {
        if (this.substitutor.isEmpty()) {
            return descriptor;
        }
        if (this.substitutedDescriptors == null) {
            this.substitutedDescriptors = new HashMap<DeclarationDescriptor, DeclarationDescriptor>();
        }
        final Map<DeclarationDescriptor, DeclarationDescriptor> substitutedDescriptors = this.substitutedDescriptors;
        if (substitutedDescriptors == null) {
            Intrinsics.throwNpe();
        }
        final Map $this$getOrPut$iv = substitutedDescriptors;
        final int $i$f$getOrPut = 0;
        final Object value$iv = $this$getOrPut$iv.get(descriptor);
        Object o2;
        if (value$iv == null) {
            final int n = 0;
            if (!(descriptor instanceof Substitutable)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + descriptor).toString());
            }
            final Object $this$sure$iv = ((Substitutable)descriptor).substitute(this.substitutor);
            final int $i$f$sure = 0;
            final Object o = $this$sure$iv;
            if (o == null) {
                final int n2 = 0;
                throw new AssertionError((Object)("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, " + "but " + descriptor + " substitution fails"));
            }
            final Object answer$iv = o;
            $this$getOrPut$iv.put(descriptor, answer$iv);
            o2 = answer$iv;
        }
        else {
            o2 = value$iv;
        }
        final DeclarationDescriptor declarationDescriptor;
        final DeclarationDescriptor substituted = declarationDescriptor = (D)o2;
        if (declarationDescriptor == null) {
            throw new TypeCastException("null cannot be cast to non-null type D");
        }
        return (D)declarationDescriptor;
    }
    
    private final <D extends DeclarationDescriptor> Collection<D> substitute(final Collection<? extends D> descriptors) {
        if (this.substitutor.isEmpty()) {
            return (Collection<D>)descriptors;
        }
        if (descriptors.isEmpty()) {
            return (Collection<D>)descriptors;
        }
        final LinkedHashSet result = CollectionsKt.newLinkedHashSetWithExpectedSize(descriptors.size());
        for (final DeclarationDescriptor descriptor : descriptors) {
            final DeclarationDescriptor substitute = this.substitute(descriptor);
            result.add(substitute);
        }
        return result;
    }
    
    @NotNull
    @Override
    public Collection<? extends PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return this.substitute(this.workerScope.getContributedVariables(name, location));
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        final ClassifierDescriptor contributedClassifier = this.workerScope.getContributedClassifier(name, location);
        ClassifierDescriptor classifierDescriptor;
        if (contributedClassifier != null) {
            final ClassifierDescriptor it = contributedClassifier;
            final int n = 0;
            classifierDescriptor = this.substitute(it);
        }
        else {
            classifierDescriptor = null;
        }
        return classifierDescriptor;
    }
    
    @NotNull
    @Override
    public Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return this.substitute(this.workerScope.getContributedFunctions(name, location));
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        return this.get_allDescriptors();
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionNames() {
        return this.workerScope.getFunctionNames();
    }
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        return this.workerScope.getVariableNames();
    }
    
    public SubstitutingScope(@NotNull final MemberScope workerScope, @NotNull final TypeSubstitutor givenSubstitutor) {
        Intrinsics.checkParameterIsNotNull(workerScope, "workerScope");
        Intrinsics.checkParameterIsNotNull(givenSubstitutor, "givenSubstitutor");
        this.workerScope = workerScope;
        final TypeSubstitution substitution = givenSubstitutor.getSubstitution();
        Intrinsics.checkExpressionValueIsNotNull(substitution, "givenSubstitutor.substitution");
        this.substitutor = CapturedTypeConstructorKt.wrapWithCapturingSubstitution$default(substitution, false, 1, null).buildSubstitutor();
        this._allDescriptors$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new SubstitutingScope$_allDescriptors.SubstitutingScope$_allDescriptors$2(this));
    }
}
