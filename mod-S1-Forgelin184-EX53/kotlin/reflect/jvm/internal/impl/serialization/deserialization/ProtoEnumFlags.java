// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class ProtoEnumFlags
{
    public static final ProtoEnumFlags INSTANCE;
    
    @NotNull
    public final CallableMemberDescriptor.Kind memberKind(@Nullable final ProtoBuf.MemberKind memberKind) {
        if (memberKind != null) {
            switch (ProtoEnumFlags$WhenMappings.$EnumSwitchMapping$0[memberKind.ordinal()]) {
                case 1: {
                    return CallableMemberDescriptor.Kind.DECLARATION;
                }
                case 2: {
                    return CallableMemberDescriptor.Kind.FAKE_OVERRIDE;
                }
                case 3: {
                    return CallableMemberDescriptor.Kind.DELEGATION;
                }
                case 4: {
                    return CallableMemberDescriptor.Kind.SYNTHESIZED;
                }
            }
        }
        return CallableMemberDescriptor.Kind.DECLARATION;
    }
    
    @NotNull
    public final Modality modality(@Nullable final ProtoBuf.Modality modality) {
        if (modality != null) {
            switch (ProtoEnumFlags$WhenMappings.$EnumSwitchMapping$2[modality.ordinal()]) {
                case 1: {
                    return Modality.FINAL;
                }
                case 2: {
                    return Modality.OPEN;
                }
                case 3: {
                    return Modality.ABSTRACT;
                }
                case 4: {
                    return Modality.SEALED;
                }
            }
        }
        return Modality.FINAL;
    }
    
    @NotNull
    public final Visibility visibility(@Nullable final ProtoBuf.Visibility visibility) {
        Visibility value = null;
        Visibility visibility2 = null;
        Label_0095: {
            if (visibility != null) {
                switch (ProtoEnumFlags$WhenMappings.$EnumSwitchMapping$4[visibility.ordinal()]) {
                    case 1: {
                        visibility2 = (value = Visibilities.INTERNAL);
                        break Label_0095;
                    }
                    case 2: {
                        visibility2 = (value = Visibilities.PRIVATE);
                        break Label_0095;
                    }
                    case 3: {
                        visibility2 = (value = Visibilities.PRIVATE_TO_THIS);
                        break Label_0095;
                    }
                    case 4: {
                        visibility2 = (value = Visibilities.PROTECTED);
                        break Label_0095;
                    }
                    case 5: {
                        visibility2 = (value = Visibilities.PUBLIC);
                        break Label_0095;
                    }
                    case 6: {
                        visibility2 = (value = Visibilities.LOCAL);
                        break Label_0095;
                    }
                }
            }
            visibility2 = (value = Visibilities.PRIVATE);
        }
        Intrinsics.checkExpressionValueIsNotNull(value, "when (visibility) {\n    \u2026isibilities.PRIVATE\n    }");
        return visibility2;
    }
    
    @NotNull
    public final ClassKind classKind(@Nullable final ProtoBuf.Class.Kind kind) {
        if (kind != null) {
            switch (ProtoEnumFlags$WhenMappings.$EnumSwitchMapping$5[kind.ordinal()]) {
                case 1: {
                    return ClassKind.CLASS;
                }
                case 2: {
                    return ClassKind.INTERFACE;
                }
                case 3: {
                    return ClassKind.ENUM_CLASS;
                }
                case 4: {
                    return ClassKind.ENUM_ENTRY;
                }
                case 5: {
                    return ClassKind.ANNOTATION_CLASS;
                }
                case 6:
                case 7: {
                    return ClassKind.OBJECT;
                }
            }
        }
        return ClassKind.CLASS;
    }
    
    @NotNull
    public final Variance variance(@NotNull final ProtoBuf.TypeParameter.Variance variance) {
        Intrinsics.checkParameterIsNotNull(variance, "variance");
        return switch (ProtoEnumFlags$WhenMappings.$EnumSwitchMapping$7[variance.ordinal()]) {
            case 1 -> Variance.IN_VARIANCE;
            case 2 -> Variance.OUT_VARIANCE;
            case 3 -> Variance.INVARIANT;
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    @NotNull
    public final Variance variance(@NotNull final ProtoBuf.Type.Argument.Projection projection) {
        Intrinsics.checkParameterIsNotNull(projection, "projection");
        return switch (ProtoEnumFlags$WhenMappings.$EnumSwitchMapping$8[projection.ordinal()]) {
            case 1 -> Variance.IN_VARIANCE;
            case 2 -> Variance.OUT_VARIANCE;
            case 3 -> Variance.INVARIANT;
            case 4 -> throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    private ProtoEnumFlags() {
    }
    
    static {
        INSTANCE = new ProtoEnumFlags();
    }
}
