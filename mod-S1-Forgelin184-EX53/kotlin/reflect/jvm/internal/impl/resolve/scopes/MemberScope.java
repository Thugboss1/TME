// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function1;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface MemberScope extends ResolutionScope
{
    public static final Companion Companion = MemberScope.Companion.$$INSTANCE;
    
    @NotNull
    Collection<? extends PropertyDescriptor> getContributedVariables(@NotNull final Name p0, @NotNull final LookupLocation p1);
    
    @NotNull
    Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name p0, @NotNull final LookupLocation p1);
    
    @NotNull
    Set<Name> getFunctionNames();
    
    @NotNull
    Set<Name> getVariableNames();
    
    public static final class Empty extends MemberScopeImpl
    {
        public static final Empty INSTANCE;
        
        @NotNull
        @Override
        public Set<Name> getFunctionNames() {
            return SetsKt__SetsKt.emptySet();
        }
        
        @NotNull
        @Override
        public Set<Name> getVariableNames() {
            return SetsKt__SetsKt.emptySet();
        }
        
        private Empty() {
        }
        
        static {
            INSTANCE = new Empty();
        }
    }
    
    public static final class Companion
    {
        @NotNull
        private static final Function1<Name, Boolean> ALL_NAME_FILTER;
        static final /* synthetic */ Companion $$INSTANCE;
        
        @NotNull
        public final Function1<Name, Boolean> getALL_NAME_FILTER() {
            return Companion.ALL_NAME_FILTER;
        }
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
            ALL_NAME_FILTER = (Function1)MemberScope$Companion$ALL_NAME_FILTER.MemberScope$Companion$ALL_NAME_FILTER$1.INSTANCE;
        }
    }
    
    public static final class DefaultImpls
    {
        public static void recordLookup(final MemberScope $this, @NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(location, "location");
            ResolutionScope.DefaultImpls.recordLookup($this, name, location);
        }
    }
}
