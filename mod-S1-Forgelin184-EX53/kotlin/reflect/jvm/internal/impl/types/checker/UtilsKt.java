// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.Collection;
import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class UtilsKt
{
    @Nullable
    public static final KotlinType findCorrespondingSupertype(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype, @NotNull final TypeCheckingProcedureCallbacks typeCheckingProcedureCallbacks) {
        Intrinsics.checkParameterIsNotNull(subtype, "subtype");
        Intrinsics.checkParameterIsNotNull(supertype, "supertype");
        Intrinsics.checkParameterIsNotNull(typeCheckingProcedureCallbacks, "typeCheckingProcedureCallbacks");
        final ArrayDeque queue = new ArrayDeque();
        queue.add(new SubtypePathNode(subtype, null));
        final TypeConstructor supertypeConstructor = supertype.getConstructor();
        while (!queue.isEmpty()) {
            final SubtypePathNode lastPathNode = queue.poll();
            final KotlinType currentSubtype = lastPathNode.getType();
            final TypeConstructor constructor = currentSubtype.getConstructor();
            if (typeCheckingProcedureCallbacks.assertEqualTypeConstructors(constructor, supertypeConstructor)) {
                KotlinType substituted = currentSubtype;
                boolean isAnyMarkedNullable = currentSubtype.isMarkedNullable();
                for (SubtypePathNode currentPathNode = lastPathNode.getPrevious(); currentPathNode != null; currentPathNode = currentPathNode.getPrevious()) {
                    final KotlinType currentType = currentPathNode.getType();
                    final Iterable $this$any$iv = currentType.getArguments();
                    final int $i$f$any = 0;
                    boolean b = false;
                    Label_0221: {
                        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                            b = false;
                        }
                        else {
                            for (final Object element$iv : $this$any$iv) {
                                final TypeProjection it = (TypeProjection)element$iv;
                                final int n = 0;
                                if (it.getProjectionKind() != Variance.INVARIANT) {
                                    b = true;
                                    break Label_0221;
                                }
                            }
                            b = false;
                        }
                    }
                    KotlinType kotlinType;
                    if (b) {
                        final KotlinType safeSubstitute = CapturedTypeConstructorKt.wrapWithCapturingSubstitution$default(TypeConstructorSubstitution.Companion.create(currentType), false, 1, null).buildSubstitutor().safeSubstitute(substituted, Variance.INVARIANT);
                        Intrinsics.checkExpressionValueIsNotNull(safeSubstitute, "TypeConstructorSubstitut\u2026uted, Variance.INVARIANT)");
                        kotlinType = approximate(safeSubstitute);
                    }
                    else {
                        Intrinsics.checkExpressionValueIsNotNull(kotlinType = TypeConstructorSubstitution.Companion.create(currentType).buildSubstitutor().safeSubstitute(substituted, Variance.INVARIANT), "TypeConstructorSubstitut\u2026uted, Variance.INVARIANT)");
                    }
                    substituted = kotlinType;
                    isAnyMarkedNullable = (isAnyMarkedNullable || currentType.isMarkedNullable());
                }
                final TypeConstructor substitutedConstructor = substituted.getConstructor();
                if (!typeCheckingProcedureCallbacks.assertEqualTypeConstructors(substitutedConstructor, supertypeConstructor)) {
                    throw new AssertionError((Object)("Type constructors should be equals!\n" + "substitutedSuperType: " + debugInfo(substitutedConstructor) + ", \n\n" + "supertype: " + debugInfo(supertypeConstructor) + " \n" + typeCheckingProcedureCallbacks.assertEqualTypeConstructors(substitutedConstructor, supertypeConstructor)));
                }
                return TypeUtils.makeNullableAsSpecified(substituted, isAnyMarkedNullable);
            }
            else {
                for (final KotlinType immediateSupertype : constructor.getSupertypes()) {
                    final ArrayDeque arrayDeque = queue;
                    final KotlinType kotlinType2 = immediateSupertype;
                    Intrinsics.checkExpressionValueIsNotNull(kotlinType2, "immediateSupertype");
                    arrayDeque.add(new SubtypePathNode(kotlinType2, lastPathNode));
                }
            }
        }
        return null;
    }
    
    private static final KotlinType approximate(@NotNull final KotlinType $this$approximate) {
        return CapturedTypeApproximationKt.approximateCapturedTypes($this$approximate).getUpper();
    }
    
    private static final String debugInfo(@NotNull final TypeConstructor $this$debugInfo) {
        final StringBuilder $this$buildString = new StringBuilder();
        final int n = 0;
        final Function1<String, StringBuilder> $fun$unaryPlus$1 = new Function1<String, StringBuilder>($this$buildString) {
            @NotNull
            @Override
            public final StringBuilder invoke(@NotNull final String $this$unaryPlus) {
                Intrinsics.checkParameterIsNotNull($this$unaryPlus, "$this$unaryPlus");
                final StringBuilder append = this.$this_buildString.append($this$unaryPlus);
                Intrinsics.checkExpressionValueIsNotNull(append, "append(value)");
                return StringsKt__StringBuilderJVMKt.appendln(append);
            }
        };
        $fun$unaryPlus$1.invoke("type: " + $this$debugInfo);
        $fun$unaryPlus$1.invoke("hashCode: " + $this$debugInfo.hashCode());
        $fun$unaryPlus$1.invoke("javaClass: " + $this$debugInfo.getClass().getCanonicalName());
        for (DeclarationDescriptor declarationDescriptor = $this$debugInfo.getDeclarationDescriptor(); declarationDescriptor != null; declarationDescriptor = declarationDescriptor.getContainingDeclaration()) {
            $fun$unaryPlus$1.invoke("fqName: " + DescriptorRenderer.FQ_NAMES_IN_TYPES.render(declarationDescriptor));
            $fun$unaryPlus$1.invoke("javaClass: " + declarationDescriptor.getClass().getCanonicalName());
        }
        final String string = $this$buildString.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
