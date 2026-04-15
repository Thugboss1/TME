// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import java.util.ArrayDeque;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

public abstract class AbstractTypeCheckerContext implements TypeSystemContext
{
    private int argumentsDepth;
    private boolean supertypesLocked;
    @Nullable
    private ArrayDeque<SimpleTypeMarker> supertypesDeque;
    @Nullable
    private Set<SimpleTypeMarker> supertypesSet;
    
    @NotNull
    public abstract SupertypesPolicy substitutionSupertypePolicy(@NotNull final SimpleTypeMarker p0);
    
    public abstract boolean areEqualTypeConstructors(@NotNull final TypeConstructorMarker p0, @NotNull final TypeConstructorMarker p1);
    
    @NotNull
    public KotlinTypeMarker prepareType(@NotNull final KotlinTypeMarker type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return type;
    }
    
    public abstract boolean isErrorTypeEqualsToAnything();
    
    @NotNull
    public LowerCapturedTypePolicy getLowerCapturedTypePolicy(@NotNull final SimpleTypeMarker subType, @NotNull final CapturedTypeMarker superType) {
        Intrinsics.checkParameterIsNotNull(subType, "subType");
        Intrinsics.checkParameterIsNotNull(superType, "superType");
        return LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER;
    }
    
    @Nullable
    public Boolean addSubtypeConstraint(@NotNull final KotlinTypeMarker subType, @NotNull final KotlinTypeMarker superType) {
        Intrinsics.checkParameterIsNotNull(subType, "subType");
        Intrinsics.checkParameterIsNotNull(superType, "superType");
        return null;
    }
    
    @NotNull
    public SeveralSupertypesWithSameConstructorPolicy getSameConstructorPolicy() {
        return SeveralSupertypesWithSameConstructorPolicy.INTERSECT_ARGUMENTS_AND_CHECK_AGAIN;
    }
    
    @Nullable
    public final ArrayDeque<SimpleTypeMarker> getSupertypesDeque() {
        return this.supertypesDeque;
    }
    
    @Nullable
    public final Set<SimpleTypeMarker> getSupertypesSet() {
        return this.supertypesSet;
    }
    
    public final void initialize() {
        final boolean b = !this.supertypesLocked;
        if (_Assertions.ENABLED && !b) {
            throw new AssertionError((Object)"Assertion failed");
        }
        this.supertypesLocked = true;
        if (this.supertypesDeque == null) {
            this.supertypesDeque = new ArrayDeque<SimpleTypeMarker>(4);
        }
        if (this.supertypesSet == null) {
            this.supertypesSet = (Set)SmartSet.Companion.create();
        }
    }
    
    public final void clear() {
        final ArrayDeque<SimpleTypeMarker> supertypesDeque = this.supertypesDeque;
        if (supertypesDeque == null) {
            Intrinsics.throwNpe();
        }
        supertypesDeque.clear();
        final Set<SimpleTypeMarker> supertypesSet = this.supertypesSet;
        if (supertypesSet == null) {
            Intrinsics.throwNpe();
        }
        supertypesSet.clear();
        this.supertypesLocked = false;
    }
    
    public abstract boolean isAllowedTypeVariable(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    @Override
    public TypeConstructorMarker typeConstructor(@NotNull final KotlinTypeMarker $this$typeConstructor) {
        Intrinsics.checkParameterIsNotNull($this$typeConstructor, "$this$typeConstructor");
        return DefaultImpls.typeConstructor(this, $this$typeConstructor);
    }
    
    @Nullable
    public TypeArgumentMarker getArgumentOrNull(@NotNull final SimpleTypeMarker $this$getArgumentOrNull, final int index) {
        Intrinsics.checkParameterIsNotNull($this$getArgumentOrNull, "$this$getArgumentOrNull");
        return DefaultImpls.getArgumentOrNull(this, $this$getArgumentOrNull, index);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker lowerBoundIfFlexible(@NotNull final KotlinTypeMarker $this$lowerBoundIfFlexible) {
        Intrinsics.checkParameterIsNotNull($this$lowerBoundIfFlexible, "$this$lowerBoundIfFlexible");
        return DefaultImpls.lowerBoundIfFlexible(this, $this$lowerBoundIfFlexible);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker upperBoundIfFlexible(@NotNull final KotlinTypeMarker $this$upperBoundIfFlexible) {
        Intrinsics.checkParameterIsNotNull($this$upperBoundIfFlexible, "$this$upperBoundIfFlexible");
        return DefaultImpls.upperBoundIfFlexible(this, $this$upperBoundIfFlexible);
    }
    
    public boolean isDynamic(@NotNull final KotlinTypeMarker $this$isDynamic) {
        Intrinsics.checkParameterIsNotNull($this$isDynamic, "$this$isDynamic");
        return DefaultImpls.isDynamic(this, $this$isDynamic);
    }
    
    public boolean isDefinitelyNotNullType(@NotNull final KotlinTypeMarker $this$isDefinitelyNotNullType) {
        Intrinsics.checkParameterIsNotNull($this$isDefinitelyNotNullType, "$this$isDefinitelyNotNullType");
        return DefaultImpls.isDefinitelyNotNullType(this, $this$isDefinitelyNotNullType);
    }
    
    public boolean hasFlexibleNullability(@NotNull final KotlinTypeMarker $this$hasFlexibleNullability) {
        Intrinsics.checkParameterIsNotNull($this$hasFlexibleNullability, "$this$hasFlexibleNullability");
        return DefaultImpls.hasFlexibleNullability(this, $this$hasFlexibleNullability);
    }
    
    public boolean isNothing(@NotNull final KotlinTypeMarker $this$isNothing) {
        Intrinsics.checkParameterIsNotNull($this$isNothing, "$this$isNothing");
        return DefaultImpls.isNothing(this, $this$isNothing);
    }
    
    public boolean isClassType(@NotNull final SimpleTypeMarker $this$isClassType) {
        Intrinsics.checkParameterIsNotNull($this$isClassType, "$this$isClassType");
        return DefaultImpls.isClassType(this, $this$isClassType);
    }
    
    @Nullable
    public List<SimpleTypeMarker> fastCorrespondingSupertypes(@NotNull final SimpleTypeMarker $this$fastCorrespondingSupertypes, @NotNull final TypeConstructorMarker constructor) {
        Intrinsics.checkParameterIsNotNull($this$fastCorrespondingSupertypes, "$this$fastCorrespondingSupertypes");
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        return DefaultImpls.fastCorrespondingSupertypes(this, $this$fastCorrespondingSupertypes, constructor);
    }
    
    public boolean isIntegerLiteralType(@NotNull final SimpleTypeMarker $this$isIntegerLiteralType) {
        Intrinsics.checkParameterIsNotNull($this$isIntegerLiteralType, "$this$isIntegerLiteralType");
        return DefaultImpls.isIntegerLiteralType(this, $this$isIntegerLiteralType);
    }
    
    @NotNull
    @Override
    public TypeArgumentMarker get(@NotNull final TypeArgumentListMarker $this$get, final int index) {
        Intrinsics.checkParameterIsNotNull($this$get, "$this$get");
        return DefaultImpls.get(this, $this$get, index);
    }
    
    @Override
    public int size(@NotNull final TypeArgumentListMarker $this$size) {
        Intrinsics.checkParameterIsNotNull($this$size, "$this$size");
        return DefaultImpls.size(this, $this$size);
    }
    
    @Override
    public boolean identicalArguments(@NotNull final SimpleTypeMarker a, @NotNull final SimpleTypeMarker b) {
        Intrinsics.checkParameterIsNotNull(a, "a");
        Intrinsics.checkParameterIsNotNull(b, "b");
        return DefaultImpls.identicalArguments(this, a, b);
    }
    
    public enum SeveralSupertypesWithSameConstructorPolicy
    {
        TAKE_FIRST_FOR_SUBTYPING, 
        FORCE_NOT_SUBTYPE, 
        CHECK_ANY_OF_THEM, 
        INTERSECT_ARGUMENTS_AND_CHECK_AGAIN;
    }
    
    public enum LowerCapturedTypePolicy
    {
        CHECK_ONLY_LOWER, 
        CHECK_SUBTYPE_AND_LOWER, 
        SKIP_LOWER;
    }
    
    public abstract static class SupertypesPolicy
    {
        @NotNull
        public abstract SimpleTypeMarker transformType(@NotNull final AbstractTypeCheckerContext p0, @NotNull final KotlinTypeMarker p1);
        
        private SupertypesPolicy() {
        }
        
        public static final class None extends SupertypesPolicy
        {
            public static final None INSTANCE;
            
            @NotNull
            public Void transformType(@NotNull final AbstractTypeCheckerContext context, @NotNull final KotlinTypeMarker type) {
                Intrinsics.checkParameterIsNotNull(context, "context");
                Intrinsics.checkParameterIsNotNull(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
            
            private None() {
                super(null);
            }
            
            static {
                INSTANCE = new None();
            }
        }
        
        public static final class UpperIfFlexible extends SupertypesPolicy
        {
            public static final UpperIfFlexible INSTANCE;
            
            @NotNull
            @Override
            public SimpleTypeMarker transformType(@NotNull final AbstractTypeCheckerContext context, @NotNull final KotlinTypeMarker type) {
                Intrinsics.checkParameterIsNotNull(context, "context");
                Intrinsics.checkParameterIsNotNull(type, "type");
                final AbstractTypeCheckerContext $this$with = context;
                final int n = 0;
                return $this$with.upperBoundIfFlexible(type);
            }
            
            private UpperIfFlexible() {
                super(null);
            }
            
            static {
                INSTANCE = new UpperIfFlexible();
            }
        }
        
        public static final class LowerIfFlexible extends SupertypesPolicy
        {
            public static final LowerIfFlexible INSTANCE;
            
            @NotNull
            @Override
            public SimpleTypeMarker transformType(@NotNull final AbstractTypeCheckerContext context, @NotNull final KotlinTypeMarker type) {
                Intrinsics.checkParameterIsNotNull(context, "context");
                Intrinsics.checkParameterIsNotNull(type, "type");
                final AbstractTypeCheckerContext $this$with = context;
                final int n = 0;
                return $this$with.lowerBoundIfFlexible(type);
            }
            
            private LowerIfFlexible() {
                super(null);
            }
            
            static {
                INSTANCE = new LowerIfFlexible();
            }
        }
        
        public abstract static class DoCustomTransform extends SupertypesPolicy
        {
            public DoCustomTransform() {
                super(null);
            }
        }
    }
}
