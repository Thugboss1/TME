// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import java.util.Iterator;
import java.util.Set;
import java.util.ArrayDeque;
import kotlin.jvm.functions.Function1;
import java.util.Collection;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import org.jetbrains.annotations.NotNull;

public final class AbstractNullabilityChecker
{
    public static final AbstractNullabilityChecker INSTANCE;
    
    public final boolean isPossibleSubtype(@NotNull final AbstractTypeCheckerContext context, @NotNull final SimpleTypeMarker subType, @NotNull final SimpleTypeMarker superType) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(subType, "subType");
        Intrinsics.checkParameterIsNotNull(superType, "superType");
        return this.runIsPossibleSubtype(context, subType, superType);
    }
    
    private final boolean runIsPossibleSubtype(@NotNull final AbstractTypeCheckerContext $this$runIsPossibleSubtype, final SimpleTypeMarker subType, final SimpleTypeMarker superType) {
        if (AbstractTypeChecker.RUN_SLOW_ASSERTIONS) {
            final boolean b = $this$runIsPossibleSubtype.isSingleClassifierType(subType) || $this$runIsPossibleSubtype.isIntersection($this$runIsPossibleSubtype.typeConstructor(subType)) || $this$runIsPossibleSubtype.isAllowedTypeVariable(subType);
            if (_Assertions.ENABLED && !b) {
                final int n = 0;
                throw new AssertionError((Object)("Not singleClassifierType and not intersection subType: " + subType));
            }
            final boolean b2 = $this$runIsPossibleSubtype.isSingleClassifierType(superType) || $this$runIsPossibleSubtype.isAllowedTypeVariable(superType);
            if (_Assertions.ENABLED && !b2) {
                final int n2 = 0;
                throw new AssertionError((Object)("Not singleClassifierType superType: " + superType));
            }
        }
        return $this$runIsPossibleSubtype.isMarkedNullable(superType) || $this$runIsPossibleSubtype.isDefinitelyNotNullType(subType) || this.hasNotNullSupertype($this$runIsPossibleSubtype, subType, (AbstractTypeCheckerContext.SupertypesPolicy)AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE) || (!$this$runIsPossibleSubtype.isDefinitelyNotNullType(superType) && !this.hasNotNullSupertype($this$runIsPossibleSubtype, superType, (AbstractTypeCheckerContext.SupertypesPolicy)AbstractTypeCheckerContext.SupertypesPolicy.UpperIfFlexible.INSTANCE) && !$this$runIsPossibleSubtype.isClassType(subType) && this.hasPathByNotMarkedNullableNodes($this$runIsPossibleSubtype, subType, $this$runIsPossibleSubtype.typeConstructor(superType)));
    }
    
    public final boolean hasNotNullSupertype(@NotNull final AbstractTypeCheckerContext $this$hasNotNullSupertype, @NotNull final SimpleTypeMarker type, @NotNull final AbstractTypeCheckerContext.SupertypesPolicy supertypesPolicy) {
        Intrinsics.checkParameterIsNotNull($this$hasNotNullSupertype, "$this$hasNotNullSupertype");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(supertypesPolicy, "supertypesPolicy");
        final AbstractTypeCheckerContext this_$iv = $this$hasNotNullSupertype;
        final int $i$f$anySupertype = 0;
        SimpleTypeMarker it = type;
        int n = 0;
        boolean b;
        if (($this$hasNotNullSupertype.isClassType(it) && !$this$hasNotNullSupertype.isMarkedNullable(it)) || $this$hasNotNullSupertype.isDefinitelyNotNullType(it)) {
            b = true;
        }
        else {
            this_$iv.initialize();
            final ArrayDeque<SimpleTypeMarker> supertypesDeque = this_$iv.getSupertypesDeque();
            if (supertypesDeque == null) {
                Intrinsics.throwNpe();
            }
            final ArrayDeque deque$iv = supertypesDeque;
            final Set<SimpleTypeMarker> supertypesSet = this_$iv.getSupertypesSet();
            if (supertypesSet == null) {
                Intrinsics.throwNpe();
            }
            final Set visitedSupertypes$iv = supertypesSet;
            deque$iv.push(type);
            while (!deque$iv.isEmpty()) {
                if (visitedSupertypes$iv.size() > 1000) {
                    throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + CollectionsKt___CollectionsKt.joinToString$default(visitedSupertypes$iv, null, null, null, 0, null, null, 63, null)).toString());
                }
                final SimpleTypeMarker current$iv = deque$iv.pop();
                final Set set = visitedSupertypes$iv;
                final SimpleTypeMarker value = current$iv;
                Intrinsics.checkExpressionValueIsNotNull(value, "current");
                if (!set.add(value)) {
                    continue;
                }
                it = current$iv;
                final int n2 = 0;
                final AbstractTypeCheckerContext.SupertypesPolicy it$iv = $this$hasNotNullSupertype.isMarkedNullable(it) ? AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE : supertypesPolicy;
                final int n3 = 0;
                final AbstractTypeCheckerContext.SupertypesPolicy supertypesPolicy2 = (Intrinsics.areEqual(it$iv, AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE) ^ true) ? it$iv : null;
                if (supertypesPolicy2 == null) {
                    continue;
                }
                final AbstractTypeCheckerContext.SupertypesPolicy policy$iv = supertypesPolicy2;
                for (final KotlinTypeMarker supertype$iv : this_$iv.supertypes(this_$iv.typeConstructor(current$iv))) {
                    final SimpleTypeMarker newType$iv = it = policy$iv.transformType(this_$iv, supertype$iv);
                    n = 0;
                    if (($this$hasNotNullSupertype.isClassType(it) && !$this$hasNotNullSupertype.isMarkedNullable(it)) || $this$hasNotNullSupertype.isDefinitelyNotNullType(it)) {
                        this_$iv.clear();
                        b = true;
                        return b;
                    }
                    deque$iv.add(newType$iv);
                }
            }
            this_$iv.clear();
            b = false;
        }
        return b;
    }
    
    public final boolean hasPathByNotMarkedNullableNodes(@NotNull final AbstractTypeCheckerContext $this$hasPathByNotMarkedNullableNodes, @NotNull final SimpleTypeMarker start, @NotNull final TypeConstructorMarker end) {
        Intrinsics.checkParameterIsNotNull($this$hasPathByNotMarkedNullableNodes, "$this$hasPathByNotMarkedNullableNodes");
        Intrinsics.checkParameterIsNotNull(start, "start");
        Intrinsics.checkParameterIsNotNull(end, "end");
        final AbstractTypeCheckerContext this_$iv = $this$hasPathByNotMarkedNullableNodes;
        final int $i$f$anySupertype = 0;
        SimpleTypeMarker it = start;
        int n = 0;
        boolean b;
        if ($this$hasPathByNotMarkedNullableNodes.isNothing(it) || (!$this$hasPathByNotMarkedNullableNodes.isMarkedNullable(it) && $this$hasPathByNotMarkedNullableNodes.isEqualTypeConstructors($this$hasPathByNotMarkedNullableNodes.typeConstructor(it), end))) {
            b = true;
        }
        else {
            this_$iv.initialize();
            final ArrayDeque<SimpleTypeMarker> supertypesDeque = this_$iv.getSupertypesDeque();
            if (supertypesDeque == null) {
                Intrinsics.throwNpe();
            }
            final ArrayDeque deque$iv = supertypesDeque;
            final Set<SimpleTypeMarker> supertypesSet = this_$iv.getSupertypesSet();
            if (supertypesSet == null) {
                Intrinsics.throwNpe();
            }
            final Set visitedSupertypes$iv = supertypesSet;
            deque$iv.push(start);
            while (!deque$iv.isEmpty()) {
                if (visitedSupertypes$iv.size() > 1000) {
                    throw new IllegalStateException(("Too many supertypes for type: " + start + ". Supertypes = " + CollectionsKt___CollectionsKt.joinToString$default(visitedSupertypes$iv, null, null, null, 0, null, null, 63, null)).toString());
                }
                final SimpleTypeMarker current$iv = deque$iv.pop();
                final Set set = visitedSupertypes$iv;
                final SimpleTypeMarker value = current$iv;
                Intrinsics.checkExpressionValueIsNotNull(value, "current");
                if (!set.add(value)) {
                    continue;
                }
                it = current$iv;
                final int n2 = 0;
                final AbstractTypeCheckerContext.SupertypesPolicy it$iv = $this$hasPathByNotMarkedNullableNodes.isMarkedNullable(it) ? AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE : ((AbstractTypeCheckerContext.SupertypesPolicy)AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE);
                final int n3 = 0;
                final AbstractTypeCheckerContext.SupertypesPolicy supertypesPolicy = (Intrinsics.areEqual(it$iv, AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE) ^ true) ? it$iv : null;
                if (supertypesPolicy == null) {
                    continue;
                }
                final AbstractTypeCheckerContext.SupertypesPolicy policy$iv = supertypesPolicy;
                for (final KotlinTypeMarker supertype$iv : this_$iv.supertypes(this_$iv.typeConstructor(current$iv))) {
                    final SimpleTypeMarker newType$iv = it = policy$iv.transformType(this_$iv, supertype$iv);
                    n = 0;
                    if ($this$hasPathByNotMarkedNullableNodes.isNothing(it) || (!$this$hasPathByNotMarkedNullableNodes.isMarkedNullable(it) && $this$hasPathByNotMarkedNullableNodes.isEqualTypeConstructors($this$hasPathByNotMarkedNullableNodes.typeConstructor(it), end))) {
                        this_$iv.clear();
                        b = true;
                        return b;
                    }
                    deque$iv.add(newType$iv);
                }
            }
            this_$iv.clear();
            b = false;
        }
        return b;
    }
    
    private AbstractNullabilityChecker() {
    }
    
    static {
        INSTANCE = new AbstractNullabilityChecker();
    }
}
