// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;

public final class KotlinTypeFactory
{
    public static final KotlinTypeFactory INSTANCE;
    
    private final MemberScope computeMemberScope(final TypeConstructor constructor, final List<? extends TypeProjection> arguments) {
        final ClassifierDescriptor declarationDescriptor;
        final ClassifierDescriptor descriptor = declarationDescriptor = constructor.getDeclarationDescriptor();
        MemberScope memberScope;
        if (declarationDescriptor instanceof TypeParameterDescriptor) {
            memberScope = descriptor.getDefaultType().getMemberScope();
        }
        else if (declarationDescriptor instanceof ClassDescriptor) {
            if (arguments.isEmpty()) {
                memberScope = ((ClassDescriptor)descriptor).getDefaultType().getMemberScope();
            }
            else {
                Intrinsics.checkExpressionValueIsNotNull(memberScope = ((ClassDescriptor)descriptor).getMemberScope(TypeConstructorSubstitution.Companion.create(constructor, arguments)), "descriptor.getMemberScop\u2026(constructor, arguments))");
            }
        }
        else {
            if (!(declarationDescriptor instanceof TypeAliasDescriptor)) {
                throw new IllegalStateException("Unsupported classifier: " + descriptor + " for constructor: " + constructor);
            }
            Intrinsics.checkExpressionValueIsNotNull(memberScope = ErrorUtils.createErrorScope("Scope for abbreviation: " + descriptor.getName(), true), "ErrorUtils.createErrorSc\u2026{descriptor.name}\", true)");
        }
        return memberScope;
    }
    
    @JvmStatic
    @NotNull
    public static final SimpleType simpleType(@NotNull final Annotations annotations, @NotNull final TypeConstructor constructor, @NotNull final List<? extends TypeProjection> arguments, final boolean nullable) {
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        Intrinsics.checkParameterIsNotNull(arguments, "arguments");
        if (annotations.isEmpty() && arguments.isEmpty() && !nullable && constructor.getDeclarationDescriptor() != null) {
            final ClassifierDescriptor declarationDescriptor = constructor.getDeclarationDescriptor();
            if (declarationDescriptor == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(declarationDescriptor, "constructor.declarationDescriptor!!");
            final SimpleType defaultType = declarationDescriptor.getDefaultType();
            Intrinsics.checkExpressionValueIsNotNull(defaultType, "constructor.declarationDescriptor!!.defaultType");
            return defaultType;
        }
        return simpleTypeWithNonTrivialMemberScope(annotations, constructor, arguments, nullable, KotlinTypeFactory.INSTANCE.computeMemberScope(constructor, arguments));
    }
    
    @JvmStatic
    @NotNull
    public static final SimpleType simpleTypeWithNonTrivialMemberScope(@NotNull final Annotations annotations, @NotNull final TypeConstructor constructor, @NotNull final List<? extends TypeProjection> arguments, final boolean nullable, @NotNull final MemberScope memberScope) {
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        Intrinsics.checkParameterIsNotNull(arguments, "arguments");
        Intrinsics.checkParameterIsNotNull(memberScope, "memberScope");
        final SimpleTypeImpl it = new SimpleTypeImpl(constructor, arguments, nullable, memberScope);
        final int n = 0;
        return annotations.isEmpty() ? it : ((SimpleType)new AnnotatedSimpleType(it, annotations));
    }
    
    @JvmStatic
    @NotNull
    public static final SimpleType simpleNotNullType(@NotNull final Annotations annotations, @NotNull final ClassDescriptor descriptor, @NotNull final List<? extends TypeProjection> arguments) {
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
        Intrinsics.checkParameterIsNotNull(arguments, "arguments");
        final TypeConstructor typeConstructor = descriptor.getTypeConstructor();
        Intrinsics.checkExpressionValueIsNotNull(typeConstructor, "descriptor.typeConstructor");
        return simpleType(annotations, typeConstructor, arguments, false);
    }
    
    @JvmStatic
    @NotNull
    public static final UnwrappedType flexibleType(@NotNull final SimpleType lowerBound, @NotNull final SimpleType upperBound) {
        Intrinsics.checkParameterIsNotNull(lowerBound, "lowerBound");
        Intrinsics.checkParameterIsNotNull(upperBound, "upperBound");
        if (Intrinsics.areEqual(lowerBound, upperBound)) {
            return lowerBound;
        }
        return new FlexibleTypeImpl(lowerBound, upperBound);
    }
    
    @JvmStatic
    @NotNull
    public static final SimpleType integerLiteralType(@NotNull final Annotations annotations, @NotNull final IntegerLiteralTypeConstructor constructor, final boolean nullable) {
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        final TypeConstructor constructor2 = constructor;
        final List<? extends TypeProjection> emptyList = CollectionsKt__CollectionsKt.emptyList();
        final MemberScope errorScope = ErrorUtils.createErrorScope("Scope for integer literal type", true);
        Intrinsics.checkExpressionValueIsNotNull(errorScope, "ErrorUtils.createErrorSc\u2026eger literal type\", true)");
        return simpleTypeWithNonTrivialMemberScope(annotations, constructor2, emptyList, nullable, errorScope);
    }
    
    private KotlinTypeFactory() {
    }
    
    static {
        INSTANCE = new KotlinTypeFactory();
    }
}
