// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;

public abstract class DescriptorRenderer
{
    @JvmField
    @NotNull
    public static final DescriptorRenderer COMPACT_WITH_MODIFIERS;
    @JvmField
    @NotNull
    public static final DescriptorRenderer COMPACT;
    @JvmField
    @NotNull
    public static final DescriptorRenderer COMPACT_WITHOUT_SUPERTYPES;
    @JvmField
    @NotNull
    public static final DescriptorRenderer COMPACT_WITH_SHORT_TYPES;
    @JvmField
    @NotNull
    public static final DescriptorRenderer ONLY_NAMES_WITH_SHORT_TYPES;
    @JvmField
    @NotNull
    public static final DescriptorRenderer FQ_NAMES_IN_TYPES;
    @JvmField
    @NotNull
    public static final DescriptorRenderer SHORT_NAMES_IN_TYPES;
    @JvmField
    @NotNull
    public static final DescriptorRenderer DEBUG_TEXT;
    @JvmField
    @NotNull
    public static final DescriptorRenderer HTML;
    public static final Companion Companion;
    
    @NotNull
    public final DescriptorRenderer withOptions(@NotNull final Function1<? super DescriptorRendererOptions, Unit> changeOptions) {
        Intrinsics.checkParameterIsNotNull(changeOptions, "changeOptions");
        if (this == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        }
        final DescriptorRendererOptionsImpl options = ((DescriptorRendererImpl)this).getOptions().copy();
        changeOptions.invoke(options);
        options.lock();
        return new DescriptorRendererImpl(options);
    }
    
    @NotNull
    public abstract String renderType(@NotNull final KotlinType p0);
    
    @NotNull
    public abstract String renderFlexibleType(@NotNull final String p0, @NotNull final String p1, @NotNull final KotlinBuiltIns p2);
    
    @NotNull
    public abstract String renderTypeProjection(@NotNull final TypeProjection p0);
    
    @NotNull
    public abstract String renderAnnotation(@NotNull final AnnotationDescriptor p0, @Nullable final AnnotationUseSiteTarget p1);
    
    @NotNull
    public abstract String render(@NotNull final DeclarationDescriptor p0);
    
    @NotNull
    public abstract String renderName(@NotNull final Name p0, final boolean p1);
    
    @NotNull
    public abstract String renderFqName(@NotNull final FqNameUnsafe p0);
    
    static {
        Companion = new Companion(null);
        COMPACT_WITH_MODIFIERS = DescriptorRenderer.Companion.withOptions((Function1<? super DescriptorRendererOptions, Unit>)DescriptorRenderer$Companion$COMPACT_WITH_MODIFIERS.DescriptorRenderer$Companion$COMPACT_WITH_MODIFIERS$1.INSTANCE);
        COMPACT = DescriptorRenderer.Companion.withOptions((Function1<? super DescriptorRendererOptions, Unit>)DescriptorRenderer$Companion$COMPACT.DescriptorRenderer$Companion$COMPACT$1.INSTANCE);
        COMPACT_WITHOUT_SUPERTYPES = DescriptorRenderer.Companion.withOptions((Function1<? super DescriptorRendererOptions, Unit>)DescriptorRenderer$Companion$COMPACT_WITHOUT_SUPERTYPES.DescriptorRenderer$Companion$COMPACT_WITHOUT_SUPERTYPES$1.INSTANCE);
        COMPACT_WITH_SHORT_TYPES = DescriptorRenderer.Companion.withOptions((Function1<? super DescriptorRendererOptions, Unit>)DescriptorRenderer$Companion$COMPACT_WITH_SHORT_TYPES.DescriptorRenderer$Companion$COMPACT_WITH_SHORT_TYPES$1.INSTANCE);
        ONLY_NAMES_WITH_SHORT_TYPES = DescriptorRenderer.Companion.withOptions((Function1<? super DescriptorRendererOptions, Unit>)DescriptorRenderer$Companion$ONLY_NAMES_WITH_SHORT_TYPES.DescriptorRenderer$Companion$ONLY_NAMES_WITH_SHORT_TYPES$1.INSTANCE);
        FQ_NAMES_IN_TYPES = DescriptorRenderer.Companion.withOptions((Function1<? super DescriptorRendererOptions, Unit>)DescriptorRenderer$Companion$FQ_NAMES_IN_TYPES.DescriptorRenderer$Companion$FQ_NAMES_IN_TYPES$1.INSTANCE);
        SHORT_NAMES_IN_TYPES = DescriptorRenderer.Companion.withOptions((Function1<? super DescriptorRendererOptions, Unit>)DescriptorRenderer$Companion$SHORT_NAMES_IN_TYPES.DescriptorRenderer$Companion$SHORT_NAMES_IN_TYPES$1.INSTANCE);
        DEBUG_TEXT = DescriptorRenderer.Companion.withOptions((Function1<? super DescriptorRendererOptions, Unit>)DescriptorRenderer$Companion$DEBUG_TEXT.DescriptorRenderer$Companion$DEBUG_TEXT$1.INSTANCE);
        HTML = DescriptorRenderer.Companion.withOptions((Function1<? super DescriptorRendererOptions, Unit>)DescriptorRenderer$Companion$HTML.DescriptorRenderer$Companion$HTML$1.INSTANCE);
    }
    
    public static final class Companion
    {
        @NotNull
        public final DescriptorRenderer withOptions(@NotNull final Function1<? super DescriptorRendererOptions, Unit> changeOptions) {
            Intrinsics.checkParameterIsNotNull(changeOptions, "changeOptions");
            final DescriptorRendererOptionsImpl options = new DescriptorRendererOptionsImpl();
            changeOptions.invoke(options);
            options.lock();
            return new DescriptorRendererImpl(options);
        }
        
        @NotNull
        public final String getClassifierKindPrefix(@NotNull final ClassifierDescriptorWithTypeParameters classifier) {
            Intrinsics.checkParameterIsNotNull(classifier, "classifier");
            String s = null;
            if (classifier instanceof TypeAliasDescriptor) {
                s = "typealias";
            }
            else {
                if (!(classifier instanceof ClassDescriptor)) {
                    throw new AssertionError((Object)("Unexpected classifier: " + classifier));
                }
                if (((ClassDescriptor)classifier).isCompanionObject()) {
                    s = "companion object";
                }
                else {
                    s = switch (DescriptorRenderer$Companion$WhenMappings.$EnumSwitchMapping$0[((ClassDescriptor)classifier).getKind().ordinal()]) {
                        case 1 -> "class";
                        case 2 -> "interface";
                        case 3 -> "enum class";
                        case 4 -> "object";
                        case 5 -> "annotation class";
                        case 6 -> "enum entry";
                        default -> throw new NoWhenBranchMatchedException();
                    };
                }
            }
            return s;
        }
        
        private Companion() {
        }
    }
    
    public interface ValueParametersHandler
    {
        void appendBeforeValueParameters(final int p0, @NotNull final StringBuilder p1);
        
        void appendAfterValueParameters(final int p0, @NotNull final StringBuilder p1);
        
        void appendBeforeValueParameter(@NotNull final ValueParameterDescriptor p0, final int p1, final int p2, @NotNull final StringBuilder p3);
        
        void appendAfterValueParameter(@NotNull final ValueParameterDescriptor p0, final int p1, final int p2, @NotNull final StringBuilder p3);
        
        public static final class DEFAULT implements ValueParametersHandler
        {
            public static final DEFAULT INSTANCE;
            
            @Override
            public void appendBeforeValueParameters(final int parameterCount, @NotNull final StringBuilder builder) {
                Intrinsics.checkParameterIsNotNull(builder, "builder");
                builder.append("(");
            }
            
            @Override
            public void appendAfterValueParameters(final int parameterCount, @NotNull final StringBuilder builder) {
                Intrinsics.checkParameterIsNotNull(builder, "builder");
                builder.append(")");
            }
            
            @Override
            public void appendBeforeValueParameter(@NotNull final ValueParameterDescriptor parameter, final int parameterIndex, final int parameterCount, @NotNull final StringBuilder builder) {
                Intrinsics.checkParameterIsNotNull(parameter, "parameter");
                Intrinsics.checkParameterIsNotNull(builder, "builder");
            }
            
            @Override
            public void appendAfterValueParameter(@NotNull final ValueParameterDescriptor parameter, final int parameterIndex, final int parameterCount, @NotNull final StringBuilder builder) {
                Intrinsics.checkParameterIsNotNull(parameter, "parameter");
                Intrinsics.checkParameterIsNotNull(builder, "builder");
                if (parameterIndex != parameterCount - 1) {
                    builder.append(", ");
                }
            }
            
            private DEFAULT() {
            }
            
            static {
                INSTANCE = new DEFAULT();
            }
        }
    }
}
