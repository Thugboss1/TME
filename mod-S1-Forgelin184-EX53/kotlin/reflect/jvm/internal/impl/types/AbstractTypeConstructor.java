// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;

public abstract class AbstractTypeConstructor implements TypeConstructor
{
    private final NotNullLazyValue<Supertypes> supertypes;
    
    @NotNull
    @Override
    public List<KotlinType> getSupertypes() {
        return this.supertypes.invoke().getSupertypesWithoutCycles();
    }
    
    private final Collection<KotlinType> computeNeighbours(@NotNull final TypeConstructor $this$computeNeighbours, final boolean useCompanions) {
        TypeConstructor typeConstructor = $this$computeNeighbours;
        if (!($this$computeNeighbours instanceof AbstractTypeConstructor)) {
            typeConstructor = null;
        }
        final AbstractTypeConstructor abstractTypeConstructor = (AbstractTypeConstructor)typeConstructor;
        if (abstractTypeConstructor != null) {
            final AbstractTypeConstructor abstractClassifierDescriptor = abstractTypeConstructor;
            final int n = 0;
            final List<Object> plus = CollectionsKt___CollectionsKt.plus((Collection<?>)abstractClassifierDescriptor.supertypes.invoke().getAllSupertypes(), (Iterable<?>)abstractClassifierDescriptor.getAdditionalNeighboursInSupertypeGraph(useCompanions));
            if (plus != null) {
                return (Collection<KotlinType>)plus;
            }
        }
        Collection<KotlinType> supertypes;
        Intrinsics.checkExpressionValueIsNotNull(supertypes = $this$computeNeighbours.getSupertypes(), "supertypes");
        return supertypes;
    }
    
    @NotNull
    protected abstract Collection<KotlinType> computeSupertypes();
    
    @NotNull
    protected abstract SupertypeLoopChecker getSupertypeLoopChecker();
    
    protected void reportSupertypeLoopError(@NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
    }
    
    protected void reportScopesLoopError(@NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
    }
    
    @NotNull
    protected Collection<KotlinType> getAdditionalNeighboursInSupertypeGraph(final boolean useCompanions) {
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @Nullable
    protected KotlinType defaultSupertypeIfEmpty() {
        return null;
    }
    
    public AbstractTypeConstructor(@NotNull final StorageManager storageManager) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        this.supertypes = storageManager.createLazyValueWithPostCompute((Function0<? extends Supertypes>)new AbstractTypeConstructor$supertypes.AbstractTypeConstructor$supertypes$1(this), (Function1<? super Boolean, ? extends Supertypes>)AbstractTypeConstructor$supertypes.AbstractTypeConstructor$supertypes$2.INSTANCE, (Function1<? super Supertypes, Unit>)new AbstractTypeConstructor$supertypes.AbstractTypeConstructor$supertypes$3(this));
    }
    
    private static final class Supertypes
    {
        @NotNull
        private List<? extends KotlinType> supertypesWithoutCycles;
        @NotNull
        private final Collection<KotlinType> allSupertypes;
        
        @NotNull
        public final List<KotlinType> getSupertypesWithoutCycles() {
            return (List<KotlinType>)this.supertypesWithoutCycles;
        }
        
        public final void setSupertypesWithoutCycles(@NotNull final List<? extends KotlinType> <set-?>) {
            Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
            this.supertypesWithoutCycles = <set-?>;
        }
        
        @NotNull
        public final Collection<KotlinType> getAllSupertypes() {
            return this.allSupertypes;
        }
        
        public Supertypes(@NotNull final Collection<? extends KotlinType> allSupertypes) {
            Intrinsics.checkParameterIsNotNull(allSupertypes, "allSupertypes");
            this.allSupertypes = (Collection<KotlinType>)allSupertypes;
            this.supertypesWithoutCycles = CollectionsKt__CollectionsJVMKt.listOf(ErrorUtils.ERROR_TYPE_FOR_LOOP_IN_SUPERTYPES);
        }
    }
}
