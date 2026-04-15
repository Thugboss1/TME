// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public final class InlineClassesUtilsKt
{
    @Nullable
    public static final ValueParameterDescriptor underlyingRepresentation(@NotNull final ClassDescriptor $this$underlyingRepresentation) {
        Intrinsics.checkParameterIsNotNull($this$underlyingRepresentation, "$this$underlyingRepresentation");
        if (!$this$underlyingRepresentation.isInline()) {
            return null;
        }
        final ClassConstructorDescriptor unsubstitutedPrimaryConstructor = $this$underlyingRepresentation.getUnsubstitutedPrimaryConstructor();
        if (unsubstitutedPrimaryConstructor != null) {
            final List<ValueParameterDescriptor> valueParameters = unsubstitutedPrimaryConstructor.getValueParameters();
            if (valueParameters != null) {
                return CollectionsKt___CollectionsKt.singleOrNull((List<? extends ValueParameterDescriptor>)valueParameters);
            }
        }
        return null;
    }
    
    public static final boolean isInlineClass(@NotNull final DeclarationDescriptor $this$isInlineClass) {
        Intrinsics.checkParameterIsNotNull($this$isInlineClass, "$this$isInlineClass");
        return $this$isInlineClass instanceof ClassDescriptor && ((ClassDescriptor)$this$isInlineClass).isInline();
    }
    
    @Nullable
    public static final ValueParameterDescriptor unsubstitutedUnderlyingParameter(@NotNull final KotlinType $this$unsubstitutedUnderlyingParameter) {
        Intrinsics.checkParameterIsNotNull($this$unsubstitutedUnderlyingParameter, "$this$unsubstitutedUnderlyingParameter");
        final Object $this$safeAs$iv = $this$unsubstitutedUnderlyingParameter.getConstructor().getDeclarationDescriptor();
        final int $i$f$safeAs = 0;
        Object o;
        if (!((o = $this$safeAs$iv) instanceof ClassDescriptor)) {
            o = null;
        }
        final ClassDescriptor $this$underlyingRepresentation = (ClassDescriptor)o;
        return ($this$underlyingRepresentation != null) ? underlyingRepresentation($this$underlyingRepresentation) : null;
    }
    
    public static final boolean isInlineClassType(@NotNull final KotlinType $this$isInlineClassType) {
        Intrinsics.checkParameterIsNotNull($this$isInlineClassType, "$this$isInlineClassType");
        final ClassifierDescriptor declarationDescriptor = $this$isInlineClassType.getConstructor().getDeclarationDescriptor();
        return declarationDescriptor != null && isInlineClass(declarationDescriptor);
    }
    
    @Nullable
    public static final KotlinType substitutedUnderlyingType(@NotNull final KotlinType $this$substitutedUnderlyingType) {
        Intrinsics.checkParameterIsNotNull($this$substitutedUnderlyingType, "$this$substitutedUnderlyingType");
        final ValueParameterDescriptor unsubstitutedUnderlyingParameter = unsubstitutedUnderlyingParameter($this$substitutedUnderlyingType);
        if (unsubstitutedUnderlyingParameter != null) {
            final ValueParameterDescriptor parameter = unsubstitutedUnderlyingParameter;
            final MemberScope memberScope = $this$substitutedUnderlyingType.getMemberScope();
            final Name name = parameter.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "parameter.name");
            final PropertyDescriptor propertyDescriptor = CollectionsKt___CollectionsKt.singleOrNull((Iterable<? extends PropertyDescriptor>)memberScope.getContributedVariables(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            return (propertyDescriptor != null) ? propertyDescriptor.getType() : null;
        }
        return null;
    }
    
    public static final boolean isGetterOfUnderlyingPropertyOfInlineClass(@NotNull final CallableDescriptor $this$isGetterOfUnderlyingPropertyOfInlineClass) {
        Intrinsics.checkParameterIsNotNull($this$isGetterOfUnderlyingPropertyOfInlineClass, "$this$isGetterOfUnderlyingPropertyOfInlineClass");
        if ($this$isGetterOfUnderlyingPropertyOfInlineClass instanceof PropertyGetterDescriptor) {
            final PropertyDescriptor correspondingProperty = ((PropertyGetterDescriptor)$this$isGetterOfUnderlyingPropertyOfInlineClass).getCorrespondingProperty();
            Intrinsics.checkExpressionValueIsNotNull(correspondingProperty, "correspondingProperty");
            if (isUnderlyingPropertyOfInlineClass(correspondingProperty)) {
                return true;
            }
        }
        return false;
    }
    
    public static final boolean isUnderlyingPropertyOfInlineClass(@NotNull final VariableDescriptor $this$isUnderlyingPropertyOfInlineClass) {
        Intrinsics.checkParameterIsNotNull($this$isUnderlyingPropertyOfInlineClass, "$this$isUnderlyingPropertyOfInlineClass");
        final DeclarationDescriptor containingDeclaration2 = $this$isUnderlyingPropertyOfInlineClass.getContainingDeclaration();
        Intrinsics.checkExpressionValueIsNotNull(containingDeclaration2, "this.containingDeclaration");
        final DeclarationDescriptor containingDeclaration = containingDeclaration2;
        if (!isInlineClass(containingDeclaration)) {
            return false;
        }
        final DeclarationDescriptor declarationDescriptor = containingDeclaration;
        if (declarationDescriptor == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        }
        final ValueParameterDescriptor underlyingRepresentation = underlyingRepresentation((ClassDescriptor)declarationDescriptor);
        return Intrinsics.areEqual((underlyingRepresentation != null) ? underlyingRepresentation.getName() : null, $this$isUnderlyingPropertyOfInlineClass.getName());
    }
}
