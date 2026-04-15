// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractScopeAdapter implements MemberScope
{
    @NotNull
    protected abstract MemberScope getWorkerScope();
    
    @NotNull
    @Override
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return (Collection<SimpleFunctionDescriptor>)this.getWorkerScope().getContributedFunctions(name, location);
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return this.getWorkerScope().getContributedClassifier(name, location);
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return (Collection<PropertyDescriptor>)this.getWorkerScope().getContributedVariables(name, location);
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        return this.getWorkerScope().getContributedDescriptors(kindFilter, nameFilter);
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionNames() {
        return this.getWorkerScope().getFunctionNames();
    }
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        return this.getWorkerScope().getVariableNames();
    }
}
