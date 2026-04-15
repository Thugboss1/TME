// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface ResolutionScope
{
    @Nullable
    ClassifierDescriptor getContributedClassifier(@NotNull final Name p0, @NotNull final LookupLocation p1);
    
    @NotNull
    Collection<? extends FunctionDescriptor> getContributedFunctions(@NotNull final Name p0, @NotNull final LookupLocation p1);
    
    @NotNull
    Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter p0, @NotNull final Function1<? super Name, Boolean> p1);
    
    public static final class DefaultImpls
    {
        public static void recordLookup(final ResolutionScope $this, @NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(location, "location");
            $this.getContributedFunctions(name, location);
        }
    }
}
