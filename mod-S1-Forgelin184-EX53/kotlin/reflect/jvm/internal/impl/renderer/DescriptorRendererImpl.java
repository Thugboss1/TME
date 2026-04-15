// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import org.jetbrains.annotations.Nullable;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PossiblyInnerType;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.UnresolvedType;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.WrappedType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.AbbreviatedType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.internal.Intrinsics;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

public final class DescriptorRendererImpl extends DescriptorRenderer implements DescriptorRendererOptions
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final Lazy functionTypeAnnotationsRenderer$delegate;
    private final Lazy functionTypeParameterTypesRenderer$delegate;
    @NotNull
    private final DescriptorRendererOptionsImpl options;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererImpl.class), "functionTypeAnnotationsRenderer", "getFunctionTypeAnnotationsRenderer()Lorg/jetbrains/kotlin/renderer/DescriptorRendererImpl;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererImpl.class), "functionTypeParameterTypesRenderer", "getFunctionTypeParameterTypesRenderer()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer;")) };
    }
    
    private final DescriptorRendererImpl getFunctionTypeAnnotationsRenderer() {
        final Lazy functionTypeAnnotationsRenderer$delegate = this.functionTypeAnnotationsRenderer$delegate;
        final KProperty kProperty = DescriptorRendererImpl.$$delegatedProperties[0];
        return (DescriptorRendererImpl)functionTypeAnnotationsRenderer$delegate.getValue();
    }
    
    private final DescriptorRenderer getFunctionTypeParameterTypesRenderer() {
        final Lazy functionTypeParameterTypesRenderer$delegate = this.functionTypeParameterTypesRenderer$delegate;
        final KProperty kProperty = DescriptorRendererImpl.$$delegatedProperties[1];
        return (DescriptorRenderer)functionTypeParameterTypesRenderer$delegate.getValue();
    }
    
    private final String renderKeyword(final String keyword) {
        switch (DescriptorRendererImpl$WhenMappings.$EnumSwitchMapping$0[this.getTextFormat().ordinal()]) {
            case 1: {
                return keyword;
            }
            case 2: {
                return this.getBoldOnlyForNamesInHtml() ? keyword : ("<b>" + keyword + "</b>");
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
    
    private final String renderError(final String keyword) {
        switch (DescriptorRendererImpl$WhenMappings.$EnumSwitchMapping$1[this.getTextFormat().ordinal()]) {
            case 1: {
                return keyword;
            }
            case 2: {
                return "<font color=red><b>" + keyword + "</b></font>";
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
    
    private final String escape(final String string) {
        return this.getTextFormat().escape(string);
    }
    
    private final String lt() {
        return this.escape("<");
    }
    
    private final String gt() {
        return this.escape(">");
    }
    
    private final String arrow() {
        return switch (DescriptorRendererImpl$WhenMappings.$EnumSwitchMapping$2[this.getTextFormat().ordinal()]) {
            case 1 -> this.escape("->");
            case 2 -> "&rarr;";
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    @NotNull
    public String renderMessage(@NotNull final String message) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        return switch (DescriptorRendererImpl$WhenMappings.$EnumSwitchMapping$3[this.getTextFormat().ordinal()]) {
            case 1 -> message;
            case 2 -> new StringBuilder().append("<i>").append(message).append("</i>").toString();
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    @NotNull
    @Override
    public String renderName(@NotNull final Name name, final boolean rootRenderedElement) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        final String escaped = this.escape(RenderingUtilsKt.render(name));
        if (this.getBoldOnlyForNamesInHtml() && this.getTextFormat() == RenderingFormat.HTML && rootRenderedElement) {
            return "<b>" + escaped + "</b>";
        }
        return escaped;
    }
    
    private final void renderName(final DeclarationDescriptor descriptor, final StringBuilder builder, final boolean rootRenderedElement) {
        final Name name = descriptor.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "descriptor.name");
        builder.append(this.renderName(name, rootRenderedElement));
    }
    
    private final void renderCompanionObjectName(final DeclarationDescriptor descriptor, final StringBuilder builder) {
        if (this.getRenderCompanionObjectName()) {
            if (this.getStartFromName()) {
                builder.append("companion object");
            }
            this.renderSpaceIfNeeded(builder);
            final DeclarationDescriptor containingDeclaration = descriptor.getContainingDeclaration();
            if (containingDeclaration != null) {
                builder.append("of ");
                final Name name = containingDeclaration.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "containingDeclaration.name");
                builder.append(this.renderName(name, false));
            }
        }
        if (this.getVerbose() || (Intrinsics.areEqual(descriptor.getName(), SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT) ^ true)) {
            if (!this.getStartFromName()) {
                this.renderSpaceIfNeeded(builder);
            }
            final Name name2 = descriptor.getName();
            Intrinsics.checkExpressionValueIsNotNull(name2, "descriptor.name");
            builder.append(this.renderName(name2, true));
        }
    }
    
    @NotNull
    @Override
    public String renderFqName(@NotNull final FqNameUnsafe fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        final List<Name> pathSegments = fqName.pathSegments();
        Intrinsics.checkExpressionValueIsNotNull(pathSegments, "fqName.pathSegments()");
        return this.renderFqName(pathSegments);
    }
    
    private final String renderFqName(final List<Name> pathSegments) {
        return this.escape(RenderingUtilsKt.renderFqName(pathSegments));
    }
    
    @NotNull
    public String renderClassifierName(@NotNull final ClassifierDescriptor klass) {
        Intrinsics.checkParameterIsNotNull(klass, "klass");
        if (ErrorUtils.isError(klass)) {
            return klass.getTypeConstructor().toString();
        }
        return this.getClassifierNamePolicy().renderClassifier(klass, this);
    }
    
    @NotNull
    @Override
    public String renderType(@NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        final StringBuilder $this$buildString = new StringBuilder();
        final int n = 0;
        this.renderNormalizedType($this$buildString, this.getTypeNormalizer().invoke(type));
        final String string = $this$buildString.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    private final void renderNormalizedType(@NotNull final StringBuilder $this$renderNormalizedType, final KotlinType type) {
        UnwrappedType unwrap;
        if (!((unwrap = type.unwrap()) instanceof AbbreviatedType)) {
            unwrap = null;
        }
        final AbbreviatedType abbreviated = (AbbreviatedType)unwrap;
        if (abbreviated != null) {
            if (this.getRenderTypeExpansions()) {
                this.renderNormalizedTypeAsIs($this$renderNormalizedType, abbreviated.getExpandedType());
            }
            else {
                this.renderNormalizedTypeAsIs($this$renderNormalizedType, abbreviated.getAbbreviation());
                if (this.getRenderUnabbreviatedType()) {
                    this.renderAbbreviatedTypeExpansion($this$renderNormalizedType, abbreviated);
                }
            }
            return;
        }
        this.renderNormalizedTypeAsIs($this$renderNormalizedType, type);
    }
    
    private final void renderAbbreviatedTypeExpansion(@NotNull final StringBuilder $this$renderAbbreviatedTypeExpansion, final AbbreviatedType abbreviated) {
        if (this.getTextFormat() == RenderingFormat.HTML) {
            $this$renderAbbreviatedTypeExpansion.append("<font color=\"808080\"><i>");
        }
        $this$renderAbbreviatedTypeExpansion.append(" /* = ");
        this.renderNormalizedTypeAsIs($this$renderAbbreviatedTypeExpansion, abbreviated.getExpandedType());
        $this$renderAbbreviatedTypeExpansion.append(" */");
        if (this.getTextFormat() == RenderingFormat.HTML) {
            $this$renderAbbreviatedTypeExpansion.append("</i></font>");
        }
    }
    
    private final void renderNormalizedTypeAsIs(@NotNull final StringBuilder $this$renderNormalizedTypeAsIs, final KotlinType type) {
        if (type instanceof WrappedType && this.getDebugMode() && !((WrappedType)type).isComputed()) {
            $this$renderNormalizedTypeAsIs.append("<Not computed yet>");
            return;
        }
        final UnwrappedType unwrap;
        final UnwrappedType unwrappedType = unwrap = type.unwrap();
        if (unwrap instanceof FlexibleType) {
            $this$renderNormalizedTypeAsIs.append(((FlexibleType)unwrappedType).render(this, this));
        }
        else if (unwrap instanceof SimpleType) {
            this.renderSimpleType($this$renderNormalizedTypeAsIs, (SimpleType)unwrappedType);
        }
    }
    
    private final void renderSimpleType(@NotNull final StringBuilder $this$renderSimpleType, final SimpleType type) {
        if (Intrinsics.areEqual(type, TypeUtils.CANT_INFER_FUNCTION_PARAM_TYPE) || TypeUtils.isDontCarePlaceholder(type)) {
            $this$renderSimpleType.append("???");
            return;
        }
        if (ErrorUtils.isUninferredParameter(type)) {
            if (this.getUninferredTypeParameterAsName()) {
                final TypeConstructor constructor = type.getConstructor();
                if (constructor == null) {
                    throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.types.ErrorUtils.UninferredParameterTypeConstructor");
                }
                final TypeParameterDescriptor typeParameterDescriptor = ((ErrorUtils.UninferredParameterTypeConstructor)constructor).getTypeParameterDescriptor();
                Intrinsics.checkExpressionValueIsNotNull(typeParameterDescriptor, "(type.constructor as Uni\u2026).typeParameterDescriptor");
                final String string = typeParameterDescriptor.getName().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "(type.constructor as Uni\u2026escriptor.name.toString()");
                $this$renderSimpleType.append(this.renderError(string));
            }
            else {
                $this$renderSimpleType.append("???");
            }
            return;
        }
        if (KotlinTypeKt.isError(type)) {
            this.renderDefaultType($this$renderSimpleType, type);
            return;
        }
        if (this.shouldRenderAsPrettyFunctionType(type)) {
            this.renderFunctionType($this$renderSimpleType, type);
        }
        else {
            this.renderDefaultType($this$renderSimpleType, type);
        }
    }
    
    private final boolean shouldRenderAsPrettyFunctionType(final KotlinType type) {
        if (FunctionTypesKt.isBuiltinFunctionalType(type)) {
            final Iterable $this$none$iv = type.getArguments();
            final int $i$f$none = 0;
            boolean b = false;
            Label_0092: {
                if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                    b = true;
                }
                else {
                    for (final Object element$iv : $this$none$iv) {
                        final TypeProjection it = (TypeProjection)element$iv;
                        final int n = 0;
                        if (it.isStarProjection()) {
                            b = false;
                            break Label_0092;
                        }
                    }
                    b = true;
                }
            }
            if (b) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    @Override
    public String renderFlexibleType(@NotNull final String lowerRendered, @NotNull final String upperRendered, @NotNull final KotlinBuiltIns builtIns) {
        Intrinsics.checkParameterIsNotNull(lowerRendered, "lowerRendered");
        Intrinsics.checkParameterIsNotNull(upperRendered, "upperRendered");
        Intrinsics.checkParameterIsNotNull(builtIns, "builtIns");
        if (this.differsOnlyInNullability(lowerRendered, upperRendered)) {
            if (StringsKt__StringsJVMKt.startsWith$default(upperRendered, "(", false, 2, null)) {
                return '(' + lowerRendered + ")!";
            }
            return lowerRendered + "!";
        }
        else {
            final ClassifierNamePolicy classifierNamePolicy = this.getClassifierNamePolicy();
            final ClassDescriptor collection = builtIns.getCollection();
            Intrinsics.checkExpressionValueIsNotNull(collection, "builtIns.collection");
            final String kotlinCollectionsPrefix = StringsKt__StringsKt.substringBefore$default(classifierNamePolicy.renderClassifier(collection, this), "Collection", null, 2, null);
            final String mutablePrefix = "Mutable";
            final String simpleCollection = this.replacePrefixes(lowerRendered, kotlinCollectionsPrefix + mutablePrefix, upperRendered, kotlinCollectionsPrefix, kotlinCollectionsPrefix + '(' + mutablePrefix + ')');
            if (simpleCollection != null) {
                return simpleCollection;
            }
            final String mutableEntry = this.replacePrefixes(lowerRendered, kotlinCollectionsPrefix + "MutableMap.MutableEntry", upperRendered, kotlinCollectionsPrefix + "Map.Entry", kotlinCollectionsPrefix + "(Mutable)Map.(Mutable)Entry");
            if (mutableEntry != null) {
                return mutableEntry;
            }
            final ClassifierNamePolicy classifierNamePolicy2 = this.getClassifierNamePolicy();
            final ClassDescriptor array2 = builtIns.getArray();
            Intrinsics.checkExpressionValueIsNotNull(array2, "builtIns.array");
            final String kotlinPrefix = StringsKt__StringsKt.substringBefore$default(classifierNamePolicy2.renderClassifier(array2, this), "Array", null, 2, null);
            final String array = this.replacePrefixes(lowerRendered, kotlinPrefix + this.escape("Array<"), upperRendered, kotlinPrefix + this.escape("Array<out "), kotlinPrefix + this.escape("Array<(out) "));
            if (array != null) {
                return array;
            }
            return '(' + lowerRendered + ".." + upperRendered + ')';
        }
    }
    
    @NotNull
    public String renderTypeArguments(@NotNull final List<? extends TypeProjection> typeArguments) {
        Intrinsics.checkParameterIsNotNull(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        $this$buildString.append(this.lt());
        this.appendTypeProjections($this$buildString, typeArguments);
        $this$buildString.append(this.gt());
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    private final void renderDefaultType(@NotNull final StringBuilder $this$renderDefaultType, final KotlinType type) {
        renderAnnotations$default(this, $this$renderDefaultType, type, null, 2, null);
        if (KotlinTypeKt.isError(type)) {
            if (type instanceof UnresolvedType && this.getPresentableUnresolvedTypes()) {
                $this$renderDefaultType.append(((UnresolvedType)type).getPresentableName());
            }
            else {
                $this$renderDefaultType.append(type.getConstructor().toString());
            }
            $this$renderDefaultType.append(this.renderTypeArguments(type.getArguments()));
        }
        else {
            renderTypeConstructorAndArguments$default(this, $this$renderDefaultType, type, null, 2, null);
        }
        if (type.isMarkedNullable()) {
            $this$renderDefaultType.append("?");
        }
        if (SpecialTypesKt.isDefinitelyNotNullType(type)) {
            $this$renderDefaultType.append("!!");
        }
    }
    
    private final void renderTypeConstructorAndArguments(@NotNull final StringBuilder $this$renderTypeConstructorAndArguments, final KotlinType type, final TypeConstructor typeConstructor) {
        final PossiblyInnerType possiblyInnerType = TypeParameterUtilsKt.buildPossiblyInnerType(type);
        if (possiblyInnerType == null) {
            $this$renderTypeConstructorAndArguments.append(this.renderTypeConstructor(typeConstructor));
            $this$renderTypeConstructorAndArguments.append(this.renderTypeArguments(type.getArguments()));
            return;
        }
        this.renderPossiblyInnerType($this$renderTypeConstructorAndArguments, possiblyInnerType);
    }
    
    static /* synthetic */ void renderTypeConstructorAndArguments$default(final DescriptorRendererImpl descriptorRendererImpl, final StringBuilder $this$renderTypeConstructorAndArguments, final KotlinType type, TypeConstructor constructor, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            constructor = type.getConstructor();
        }
        descriptorRendererImpl.renderTypeConstructorAndArguments($this$renderTypeConstructorAndArguments, type, constructor);
    }
    
    private final void renderPossiblyInnerType(@NotNull final StringBuilder $this$renderPossiblyInnerType, final PossiblyInnerType possiblyInnerType) {
        final PossiblyInnerType outerType = possiblyInnerType.getOuterType();
        Label_0092: {
            if (outerType != null) {
                final PossiblyInnerType it = outerType;
                final int n = 0;
                this.renderPossiblyInnerType($this$renderPossiblyInnerType, it);
                $this$renderPossiblyInnerType.append('.');
                final Name name = possiblyInnerType.getClassifierDescriptor().getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "possiblyInnerType.classifierDescriptor.name");
                if ($this$renderPossiblyInnerType.append(this.renderName(name, false)) != null) {
                    break Label_0092;
                }
            }
            final TypeConstructor typeConstructor = possiblyInnerType.getClassifierDescriptor().getTypeConstructor();
            Intrinsics.checkExpressionValueIsNotNull(typeConstructor, "possiblyInnerType.classi\u2026escriptor.typeConstructor");
            $this$renderPossiblyInnerType.append(this.renderTypeConstructor(typeConstructor));
        }
        $this$renderPossiblyInnerType.append(this.renderTypeArguments(possiblyInnerType.getArguments()));
    }
    
    @NotNull
    public String renderTypeConstructor(@NotNull final TypeConstructor typeConstructor) {
        Intrinsics.checkParameterIsNotNull(typeConstructor, "typeConstructor");
        final ClassifierDescriptor declarationDescriptor;
        final ClassifierDescriptor cd = declarationDescriptor = typeConstructor.getDeclarationDescriptor();
        if (!(declarationDescriptor instanceof TypeParameterDescriptor)) {
            if (!(declarationDescriptor instanceof ClassDescriptor)) {
                if (!(declarationDescriptor instanceof TypeAliasDescriptor)) {
                    if (declarationDescriptor == null) {
                        return typeConstructor.toString();
                    }
                    throw new IllegalStateException(("Unexpected classifier: " + cd.getClass()).toString());
                }
            }
        }
        return this.renderClassifierName(cd);
    }
    
    @NotNull
    @Override
    public String renderTypeProjection(@NotNull final TypeProjection typeProjection) {
        Intrinsics.checkParameterIsNotNull(typeProjection, "typeProjection");
        final StringBuilder $this$buildString = new StringBuilder();
        final int n = 0;
        this.appendTypeProjections($this$buildString, CollectionsKt__CollectionsJVMKt.listOf(typeProjection));
        final String string = $this$buildString.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    private final void appendTypeProjections(@NotNull final StringBuilder $this$appendTypeProjections, final List<? extends TypeProjection> typeProjections) {
        CollectionsKt___CollectionsKt.joinTo$default(typeProjections, $this$appendTypeProjections, ", ", null, null, 0, null, (Function1)new DescriptorRendererImpl$appendTypeProjections.DescriptorRendererImpl$appendTypeProjections$1(this), 60, null);
    }
    
    private final void renderFunctionType(@NotNull final StringBuilder $this$renderFunctionType, final KotlinType type) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   java/lang/StringBuilder.length:()I
        //     4: istore_3        /* lengthBefore */
        //     5: aload_0         /* this */
        //     6: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getFunctionTypeAnnotationsRenderer:()Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl;
        //     9: astore          4
        //    11: iconst_0       
        //    12: istore          5
        //    14: iconst_0       
        //    15: istore          6
        //    17: aload           4
        //    19: astore          $this$with
        //    21: iconst_0       
        //    22: istore          $i$a$-with-DescriptorRendererImpl$renderFunctionType$1
        //    24: aload           $this$with
        //    26: aload_1         /* $this$renderFunctionType */
        //    27: aload_2         /* type */
        //    28: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //    31: aconst_null    
        //    32: iconst_2       
        //    33: aconst_null    
        //    34: invokestatic    kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderAnnotations$default:(Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl;Ljava/lang/StringBuilder;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;ILjava/lang/Object;)V
        //    37: nop            
        //    38: nop            
        //    39: aload_1         /* $this$renderFunctionType */
        //    40: invokevirtual   java/lang/StringBuilder.length:()I
        //    43: iload_3         /* lengthBefore */
        //    44: if_icmpeq       51
        //    47: iconst_1       
        //    48: goto            52
        //    51: iconst_0       
        //    52: istore          hasAnnotations
        //    54: aload_2         /* type */
        //    55: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.isSuspendFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    58: istore          isSuspend
        //    60: aload_2         /* type */
        //    61: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.isMarkedNullable:()Z
        //    64: istore          isNullable
        //    66: aload_2         /* type */
        //    67: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getReceiverTypeFromFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    70: astore          receiverType
        //    72: iload           isNullable
        //    74: ifne            87
        //    77: iload           hasAnnotations
        //    79: ifeq            91
        //    82: aload           receiverType
        //    84: ifnull          91
        //    87: iconst_1       
        //    88: goto            92
        //    91: iconst_0       
        //    92: istore          needParenthesis
        //    94: iload           needParenthesis
        //    96: ifeq            218
        //    99: iload           isSuspend
        //   101: ifeq            115
        //   104: aload_1         /* $this$renderFunctionType */
        //   105: iload_3         /* lengthBefore */
        //   106: bipush          40
        //   108: invokevirtual   java/lang/StringBuilder.insert:(IC)Ljava/lang/StringBuilder;
        //   111: pop            
        //   112: goto            218
        //   115: iload           hasAnnotations
        //   117: ifeq            210
        //   120: aload_1         /* $this$renderFunctionType */
        //   121: checkcast       Ljava/lang/CharSequence;
        //   124: invokestatic    kotlin/text/StringsKt.last:(Ljava/lang/CharSequence;)C
        //   127: bipush          32
        //   129: if_icmpne       136
        //   132: iconst_1       
        //   133: goto            137
        //   136: iconst_0       
        //   137: istore          9
        //   139: iconst_0       
        //   140: istore          10
        //   142: iconst_0       
        //   143: istore          11
        //   145: getstatic       kotlin/_Assertions.ENABLED:Z
        //   148: ifeq            177
        //   151: iload           9
        //   153: ifne            177
        //   156: iconst_0       
        //   157: istore          12
        //   159: ldc_w           "Assertion failed"
        //   162: astore          12
        //   164: new             Ljava/lang/AssertionError;
        //   167: dup            
        //   168: aload           12
        //   170: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   173: checkcast       Ljava/lang/Throwable;
        //   176: athrow         
        //   177: aload_1         /* $this$renderFunctionType */
        //   178: aload_1         /* $this$renderFunctionType */
        //   179: checkcast       Ljava/lang/CharSequence;
        //   182: invokestatic    kotlin/text/StringsKt.getLastIndex:(Ljava/lang/CharSequence;)I
        //   185: iconst_1       
        //   186: isub           
        //   187: invokevirtual   java/lang/StringBuilder.charAt:(I)C
        //   190: bipush          41
        //   192: if_icmpeq       210
        //   195: aload_1         /* $this$renderFunctionType */
        //   196: aload_1         /* $this$renderFunctionType */
        //   197: checkcast       Ljava/lang/CharSequence;
        //   200: invokestatic    kotlin/text/StringsKt.getLastIndex:(Ljava/lang/CharSequence;)I
        //   203: ldc_w           "()"
        //   206: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //   209: pop            
        //   210: aload_1         /* $this$renderFunctionType */
        //   211: ldc_w           "("
        //   214: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   217: pop            
        //   218: aload_0         /* this */
        //   219: aload_1         /* $this$renderFunctionType */
        //   220: iload           isSuspend
        //   222: ldc_w           "suspend"
        //   225: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderModifier:(Ljava/lang/StringBuilder;ZLjava/lang/String;)V
        //   228: aload           receiverType
        //   230: ifnull          307
        //   233: aload_0         /* this */
        //   234: aload           receiverType
        //   236: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.shouldRenderAsPrettyFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   239: ifeq            250
        //   242: aload           receiverType
        //   244: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.isMarkedNullable:()Z
        //   247: ifeq            259
        //   250: aload_0         /* this */
        //   251: aload           receiverType
        //   253: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.hasModifiersOrAnnotations:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   256: ifeq            263
        //   259: iconst_1       
        //   260: goto            264
        //   263: iconst_0       
        //   264: istore          surroundReceiver
        //   266: iload           surroundReceiver
        //   268: ifeq            279
        //   271: aload_1         /* $this$renderFunctionType */
        //   272: ldc_w           "("
        //   275: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   278: pop            
        //   279: aload_0         /* this */
        //   280: aload_1         /* $this$renderFunctionType */
        //   281: aload           receiverType
        //   283: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderNormalizedType:(Ljava/lang/StringBuilder;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   286: iload           surroundReceiver
        //   288: ifeq            299
        //   291: aload_1         /* $this$renderFunctionType */
        //   292: ldc_w           ")"
        //   295: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   298: pop            
        //   299: aload_1         /* $this$renderFunctionType */
        //   300: ldc_w           "."
        //   303: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   306: pop            
        //   307: aload_1         /* $this$renderFunctionType */
        //   308: ldc_w           "("
        //   311: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   314: pop            
        //   315: aload_2         /* type */
        //   316: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getValueParameterTypesFromFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/util/List;
        //   319: astore          parameterTypes
        //   321: iconst_0       
        //   322: istore          10
        //   324: aload           parameterTypes
        //   326: checkcast       Ljava/lang/Iterable;
        //   329: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   334: astore          12
        //   336: aload           12
        //   338: invokeinterface java/util/Iterator.hasNext:()Z
        //   343: ifeq            446
        //   346: aload           12
        //   348: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   353: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   356: astore          typeProjection
        //   358: iload           index
        //   360: ifle            371
        //   363: aload_1         /* $this$renderFunctionType */
        //   364: ldc_w           ", "
        //   367: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   370: pop            
        //   371: aload_0         /* this */
        //   372: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getParameterNamesInFunctionalTypes:()Z
        //   375: ifeq            398
        //   378: aload           typeProjection
        //   380: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   385: dup            
        //   386: ldc_w           "typeProjection.type"
        //   389: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   392: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.extractParameterNameFromFunctionTypeArgument:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   395: goto            399
        //   398: aconst_null    
        //   399: astore          name
        //   401: aload           name
        //   403: ifnull          426
        //   406: aload_1         /* $this$renderFunctionType */
        //   407: aload_0         /* this */
        //   408: aload           name
        //   410: iconst_0       
        //   411: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderName:(Lkotlin/reflect/jvm/internal/impl/name/Name;Z)Ljava/lang/String;
        //   414: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   417: pop            
        //   418: aload_1         /* $this$renderFunctionType */
        //   419: ldc_w           ": "
        //   422: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   425: pop            
        //   426: aload_1         /* $this$renderFunctionType */
        //   427: aload_0         /* this */
        //   428: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getFunctionTypeParameterTypesRenderer:()Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer;
        //   431: aload           typeProjection
        //   433: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer.renderTypeProjection:(Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;)Ljava/lang/String;
        //   436: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   439: pop            
        //   440: iinc            index, 1
        //   443: goto            336
        //   446: aload_1         /* $this$renderFunctionType */
        //   447: ldc_w           ") "
        //   450: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   453: aload_0         /* this */
        //   454: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.arrow:()Ljava/lang/String;
        //   457: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   460: ldc_w           " "
        //   463: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   466: pop            
        //   467: aload_0         /* this */
        //   468: aload_1         /* $this$renderFunctionType */
        //   469: aload_2         /* type */
        //   470: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getReturnTypeFromFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   473: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderNormalizedType:(Ljava/lang/StringBuilder;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   476: iload           needParenthesis
        //   478: ifeq            489
        //   481: aload_1         /* $this$renderFunctionType */
        //   482: ldc_w           ")"
        //   485: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   488: pop            
        //   489: iload           isNullable
        //   491: ifeq            502
        //   494: aload_1         /* $this$renderFunctionType */
        //   495: ldc_w           "?"
        //   498: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   501: pop            
        //   502: return         
        //    StackMapTable: 00 1A FC 00 33 01 40 01 FF 00 22 00 08 07 00 02 07 00 66 07 01 2B 01 01 01 01 07 01 2B 00 00 03 40 01 FF 00 16 00 09 07 00 02 07 00 66 07 01 2B 00 01 01 01 07 01 2B 01 00 00 FF 00 14 00 09 07 00 02 07 00 66 07 01 2B 00 00 01 01 07 01 2B 01 00 00 40 01 27 20 07 FF 00 1F 00 09 07 00 02 07 00 66 07 01 2B 00 00 00 01 07 01 2B 01 00 00 08 03 40 01 FC 00 0E 01 FF 00 13 00 09 07 00 02 07 00 66 07 01 2B 00 00 00 01 00 01 00 00 07 FF 00 1C 00 0D 07 00 02 07 00 66 07 01 2B 00 00 00 01 00 01 00 01 00 07 01 C8 00 00 FF 00 22 00 0D 07 00 02 07 00 66 07 01 2B 00 00 00 01 00 01 00 01 07 01 D0 07 01 C8 00 00 1A 40 07 01 A0 1A FF 00 13 00 09 07 00 02 07 00 66 07 01 2B 00 00 00 01 00 01 00 00 FF 00 2A 00 07 00 07 00 66 00 00 00 00 01 00 00 FF 00 0C 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean hasModifiersOrAnnotations(@NotNull final KotlinType $this$hasModifiersOrAnnotations) {
        return FunctionTypesKt.isSuspendFunctionType($this$hasModifiersOrAnnotations) || !$this$hasModifiersOrAnnotations.getAnnotations().isEmpty();
    }
    
    private final void appendDefinedIn(@NotNull final StringBuilder $this$appendDefinedIn, final DeclarationDescriptor descriptor) {
        if (descriptor instanceof PackageFragmentDescriptor || descriptor instanceof PackageViewDescriptor) {
            return;
        }
        if (descriptor instanceof ModuleDescriptor) {
            $this$appendDefinedIn.append(" is a module");
            return;
        }
        final DeclarationDescriptor containingDeclaration = descriptor.getContainingDeclaration();
        if (containingDeclaration != null && !(containingDeclaration instanceof ModuleDescriptor)) {
            $this$appendDefinedIn.append(" ").append(this.renderMessage("defined in")).append(" ");
            final FqNameUnsafe fqName2 = DescriptorUtils.getFqName(containingDeclaration);
            Intrinsics.checkExpressionValueIsNotNull(fqName2, "DescriptorUtils.getFqName(containingDeclaration)");
            final FqNameUnsafe fqName = fqName2;
            $this$appendDefinedIn.append(fqName.isRoot() ? "root package" : this.renderFqName(fqName));
            if (this.getWithSourceFileForTopLevel() && containingDeclaration instanceof PackageFragmentDescriptor && descriptor instanceof DeclarationDescriptorWithSource) {
                final SourceElement source = ((DeclarationDescriptorWithSource)descriptor).getSource();
                Intrinsics.checkExpressionValueIsNotNull(source, "descriptor.source");
                final SourceFile containingFile = source.getContainingFile();
                Intrinsics.checkExpressionValueIsNotNull(containingFile, "descriptor.source.containingFile");
                final String name = containingFile.getName();
                if (name != null) {
                    final String sourceFileName = name;
                    final int n = 0;
                    $this$appendDefinedIn.append(" ").append(this.renderMessage("in file")).append(" ").append(sourceFileName);
                }
            }
        }
    }
    
    private final void renderAnnotations(@NotNull final StringBuilder $this$renderAnnotations, final Annotated annotated, final AnnotationUseSiteTarget target) {
        if (!this.getModifiers().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            return;
        }
        final Set excluded = (annotated instanceof KotlinType) ? this.getExcludedTypeAnnotationClasses() : this.getExcludedAnnotationClasses();
        final Function1 annotationFilter = this.getAnnotationFilter();
        for (final AnnotationDescriptor annotation : annotated.getAnnotations()) {
            if (!CollectionsKt___CollectionsKt.contains(excluded, annotation.getFqName()) && (annotationFilter == null || annotationFilter.invoke(annotation))) {
                $this$renderAnnotations.append(this.renderAnnotation(annotation, target));
                if (this.getEachAnnotationOnNewLine()) {
                    StringsKt__StringBuilderJVMKt.appendln($this$renderAnnotations);
                }
                else {
                    $this$renderAnnotations.append(" ");
                }
            }
        }
    }
    
    static /* synthetic */ void renderAnnotations$default(final DescriptorRendererImpl descriptorRendererImpl, final StringBuilder $this$renderAnnotations, final Annotated annotated, AnnotationUseSiteTarget target, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            target = null;
        }
        descriptorRendererImpl.renderAnnotations($this$renderAnnotations, annotated, target);
    }
    
    @NotNull
    @Override
    public String renderAnnotation(@NotNull final AnnotationDescriptor annotation, @Nullable final AnnotationUseSiteTarget target) {
        Intrinsics.checkParameterIsNotNull(annotation, "annotation");
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        $this$buildString.append('@');
        if (target != null) {
            $this$buildString.append(target.getRenderName() + ":");
        }
        final KotlinType annotationType = annotation.getType();
        $this$buildString.append(this.renderType(annotationType));
        if (this.getIncludeAnnotationArguments()) {
            final List arguments = this.renderAndSortAnnotationArguments(annotation);
            if (this.getIncludeEmptyAnnotationArguments() || !arguments.isEmpty()) {
                CollectionsKt___CollectionsKt.joinTo$default(arguments, $this$buildString, ", ", "(", ")", 0, null, null, 112, null);
            }
        }
        if (this.getVerbose() && (KotlinTypeKt.isError(annotationType) || annotationType.getConstructor().getDeclarationDescriptor() instanceof NotFoundClasses.MockClassDescriptor)) {
            $this$buildString.append(" /* annotation class not found */");
        }
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    private final List<String> renderAndSortAnnotationArguments(final AnnotationDescriptor descriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor.getAllValueArguments:()Ljava/util/Map;
        //     6: astore_2        /* allValueArguments */
        //     7: aload_0         /* this */
        //     8: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getRenderDefaultAnnotationArguments:()Z
        //    11: ifeq            21
        //    14: aload_1         /* descriptor */
        //    15: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getAnnotationClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    18: goto            22
        //    21: aconst_null    
        //    22: astore_3        /* classDescriptor */
        //    23: aload_3         /* classDescriptor */
        //    24: dup            
        //    25: ifnull          252
        //    28: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getUnsubstitutedPrimaryConstructor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //    33: dup            
        //    34: ifnull          252
        //    37: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getValueParameters:()Ljava/util/List;
        //    42: dup            
        //    43: ifnull          252
        //    46: checkcast       Ljava/lang/Iterable;
        //    49: astore          $this$filter$iv
        //    51: iconst_0       
        //    52: istore          $i$f$filter
        //    54: aload           $this$filter$iv
        //    56: astore          7
        //    58: new             Ljava/util/ArrayList;
        //    61: dup            
        //    62: invokespecial   java/util/ArrayList.<init>:()V
        //    65: checkcast       Ljava/util/Collection;
        //    68: astore          destination$iv$iv
        //    70: iconst_0       
        //    71: istore          $i$f$filterTo
        //    73: aload           $this$filterTo$iv$iv
        //    75: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    80: astore          10
        //    82: aload           10
        //    84: invokeinterface java/util/Iterator.hasNext:()Z
        //    89: ifeq            134
        //    92: aload           10
        //    94: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    99: astore          element$iv$iv
        //   101: aload           element$iv$iv
        //   103: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   106: astore          it
        //   108: iconst_0       
        //   109: istore          $i$a$-filter-DescriptorRendererImpl$renderAndSortAnnotationArguments$parameterDescriptorsWithDefaultValue$1
        //   111: aload           it
        //   113: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
        //   118: ifeq            82
        //   121: aload           destination$iv$iv
        //   123: aload           element$iv$iv
        //   125: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   130: pop            
        //   131: goto            82
        //   134: aload           destination$iv$iv
        //   136: checkcast       Ljava/util/List;
        //   139: checkcast       Ljava/lang/Iterable;
        //   142: astore          $this$map$iv
        //   144: iconst_0       
        //   145: istore          $i$f$map
        //   147: aload           $this$map$iv
        //   149: astore          7
        //   151: new             Ljava/util/ArrayList;
        //   154: dup            
        //   155: aload           $this$map$iv
        //   157: bipush          10
        //   159: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   162: invokespecial   java/util/ArrayList.<init>:(I)V
        //   165: checkcast       Ljava/util/Collection;
        //   168: astore          destination$iv$iv
        //   170: iconst_0       
        //   171: istore          $i$f$mapTo
        //   173: aload           $this$mapTo$iv$iv
        //   175: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   180: astore          10
        //   182: aload           10
        //   184: invokeinterface java/util/Iterator.hasNext:()Z
        //   189: ifeq            244
        //   192: aload           10
        //   194: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   199: astore          item$iv$iv
        //   201: aload           destination$iv$iv
        //   203: aload           item$iv$iv
        //   205: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   208: astore          12
        //   210: astore          20
        //   212: iconst_0       
        //   213: istore          $i$a$-map-DescriptorRendererImpl$renderAndSortAnnotationArguments$parameterDescriptorsWithDefaultValue$2
        //   215: aload           it
        //   217: dup            
        //   218: ldc_w           "it"
        //   221: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   224: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   229: astore          21
        //   231: aload           20
        //   233: aload           21
        //   235: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   240: pop            
        //   241: goto            182
        //   244: aload           destination$iv$iv
        //   246: checkcast       Ljava/util/List;
        //   249: goto            254
        //   252: pop            
        //   253: aconst_null    
        //   254: astore          5
        //   256: iconst_0       
        //   257: istore          6
        //   259: aload           5
        //   261: dup            
        //   262: ifnull          268
        //   265: goto            272
        //   268: pop            
        //   269: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   272: astore          parameterDescriptorsWithDefaultValue
        //   274: aload           parameterDescriptorsWithDefaultValue
        //   276: checkcast       Ljava/lang/Iterable;
        //   279: astore          $this$filter$iv
        //   281: iconst_0       
        //   282: istore          $i$f$filter
        //   284: aload           $this$filter$iv
        //   286: astore          8
        //   288: new             Ljava/util/ArrayList;
        //   291: dup            
        //   292: invokespecial   java/util/ArrayList.<init>:()V
        //   295: checkcast       Ljava/util/Collection;
        //   298: astore          destination$iv$iv
        //   300: iconst_0       
        //   301: istore          $i$f$filterTo
        //   303: aload           $this$filterTo$iv$iv
        //   305: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   310: astore          11
        //   312: aload           11
        //   314: invokeinterface java/util/Iterator.hasNext:()Z
        //   319: ifeq            387
        //   322: aload           11
        //   324: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   329: astore          element$iv$iv
        //   331: aload           element$iv$iv
        //   333: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   336: astore          it
        //   338: iconst_0       
        //   339: istore          $i$a$-filter-DescriptorRendererImpl$renderAndSortAnnotationArguments$defaultList$1
        //   341: aload_2         /* allValueArguments */
        //   342: astore          15
        //   344: iconst_0       
        //   345: istore          16
        //   347: aload           15
        //   349: astore          17
        //   351: iconst_0       
        //   352: istore          18
        //   354: aload           17
        //   356: aload           it
        //   358: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //   363: ifne            370
        //   366: iconst_1       
        //   367: goto            371
        //   370: iconst_0       
        //   371: ifeq            312
        //   374: aload           destination$iv$iv
        //   376: aload           element$iv$iv
        //   378: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   383: pop            
        //   384: goto            312
        //   387: aload           destination$iv$iv
        //   389: checkcast       Ljava/util/List;
        //   392: checkcast       Ljava/lang/Iterable;
        //   395: astore          $this$map$iv
        //   397: iconst_0       
        //   398: istore          $i$f$map
        //   400: aload           $this$map$iv
        //   402: astore          8
        //   404: new             Ljava/util/ArrayList;
        //   407: dup            
        //   408: aload           $this$map$iv
        //   410: bipush          10
        //   412: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   415: invokespecial   java/util/ArrayList.<init>:(I)V
        //   418: checkcast       Ljava/util/Collection;
        //   421: astore          destination$iv$iv
        //   423: iconst_0       
        //   424: istore          $i$f$mapTo
        //   426: aload           $this$mapTo$iv$iv
        //   428: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   433: astore          11
        //   435: aload           11
        //   437: invokeinterface java/util/Iterator.hasNext:()Z
        //   442: ifeq            507
        //   445: aload           11
        //   447: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   452: astore          item$iv$iv
        //   454: aload           destination$iv$iv
        //   456: aload           item$iv$iv
        //   458: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   461: astore          13
        //   463: astore          20
        //   465: iconst_0       
        //   466: istore          $i$a$-map-DescriptorRendererImpl$renderAndSortAnnotationArguments$defaultList$2
        //   468: new             Ljava/lang/StringBuilder;
        //   471: dup            
        //   472: invokespecial   java/lang/StringBuilder.<init>:()V
        //   475: aload           it
        //   477: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   480: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   483: ldc_w           " = ..."
        //   486: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   489: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   492: astore          21
        //   494: aload           20
        //   496: aload           21
        //   498: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   503: pop            
        //   504: goto            435
        //   507: aload           destination$iv$iv
        //   509: checkcast       Ljava/util/List;
        //   512: astore          defaultList
        //   514: aload_2         /* allValueArguments */
        //   515: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   520: checkcast       Ljava/lang/Iterable;
        //   523: astore          $this$map$iv
        //   525: iconst_0       
        //   526: istore          $i$f$map
        //   528: aload           $this$map$iv
        //   530: astore          9
        //   532: new             Ljava/util/ArrayList;
        //   535: dup            
        //   536: aload           $this$map$iv
        //   538: bipush          10
        //   540: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   543: invokespecial   java/util/ArrayList.<init>:(I)V
        //   546: checkcast       Ljava/util/Collection;
        //   549: astore          destination$iv$iv
        //   551: iconst_0       
        //   552: istore          $i$f$mapTo
        //   554: aload           $this$mapTo$iv$iv
        //   556: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   561: astore          12
        //   563: aload           12
        //   565: invokeinterface java/util/Iterator.hasNext:()Z
        //   570: ifeq            700
        //   573: aload           12
        //   575: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   580: astore          item$iv$iv
        //   582: aload           destination$iv$iv
        //   584: aload           item$iv$iv
        //   586: checkcast       Ljava/util/Map$Entry;
        //   589: astore          14
        //   591: astore          20
        //   593: iconst_0       
        //   594: istore          $i$a$-map-DescriptorRendererImpl$renderAndSortAnnotationArguments$argumentList$1
        //   596: aload           $dstr$name$value
        //   598: astore          16
        //   600: iconst_0       
        //   601: istore          17
        //   603: aload           16
        //   605: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   610: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   613: astore          name
        //   615: aload           $dstr$name$value
        //   617: astore          16
        //   619: iconst_0       
        //   620: istore          17
        //   622: aload           16
        //   624: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   629: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   632: astore          value
        //   634: new             Ljava/lang/StringBuilder;
        //   637: dup            
        //   638: invokespecial   java/lang/StringBuilder.<init>:()V
        //   641: aload           name
        //   643: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   646: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   649: ldc_w           " = "
        //   652: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   655: aload           parameterDescriptorsWithDefaultValue
        //   657: aload           name
        //   659: invokeinterface java/util/List.contains:(Ljava/lang/Object;)Z
        //   664: ifne            676
        //   667: aload_0         /* this */
        //   668: aload           value
        //   670: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderConstant:(Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;)Ljava/lang/String;
        //   673: goto            679
        //   676: ldc_w           "..."
        //   679: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   682: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   685: astore          21
        //   687: aload           20
        //   689: aload           21
        //   691: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   696: pop            
        //   697: goto            563
        //   700: aload           destination$iv$iv
        //   702: checkcast       Ljava/util/List;
        //   705: astore          argumentList
        //   707: aload           defaultList
        //   709: checkcast       Ljava/util/Collection;
        //   712: aload           argumentList
        //   714: checkcast       Ljava/lang/Iterable;
        //   717: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   720: checkcast       Ljava/lang/Iterable;
        //   723: invokestatic    kotlin/collections/CollectionsKt.sorted:(Ljava/lang/Iterable;)Ljava/util/List;
        //   726: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 14 FF 00 15 00 03 07 00 02 00 07 03 CE 00 00 40 07 02 8C FF 00 3B 00 0B 07 00 02 00 07 03 CE 00 00 00 00 00 07 01 BF 00 07 01 C8 00 00 F9 00 33 FD 00 2F 00 07 01 C8 F9 00 3D FF 00 07 00 03 07 00 02 00 07 03 CE 00 01 07 01 0F 41 07 02 2B 4D 07 02 2B 43 07 02 2B FF 00 27 00 0C 07 00 02 00 07 03 CE 00 07 02 2B 00 00 00 00 07 01 BF 00 07 01 C8 00 00 FC 00 39 07 01 0F 40 01 F8 00 0F FD 00 2F 00 07 01 C8 F9 00 47 FF 00 37 00 0D 07 00 02 00 00 00 07 02 2B 07 02 2B 00 00 00 00 07 01 BF 00 07 01 C8 00 00 FF 00 70 00 15 07 00 02 00 00 00 07 02 2B 07 02 2B 00 00 00 00 07 01 BF 00 07 01 C8 00 00 00 00 00 00 00 07 01 BF 00 01 07 00 66 FF 00 02 00 15 07 00 02 00 00 00 07 02 2B 07 02 2B 00 00 00 00 07 01 BF 00 07 01 C8 00 00 00 00 00 00 00 07 01 BF 00 02 07 00 66 07 00 60 FF 00 14 00 0B 00 00 00 00 00 07 02 2B 00 00 00 00 07 01 BF 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final String renderConstant(final ConstantValue<?> value) {
        String s;
        if (value instanceof ArrayValue) {
            s = CollectionsKt___CollectionsKt.joinToString$default(((ConstantValue<Iterable>)value).getValue(), ", ", "{", "}", 0, null, (Function1)new DescriptorRendererImpl$renderConstant.DescriptorRendererImpl$renderConstant$1(this), 24, null);
        }
        else if (value instanceof AnnotationValue) {
            s = StringsKt__StringsKt.removePrefix(DescriptorRenderer.renderAnnotation$default(this, ((AnnotationValue)value).getValue(), null, 2, null), "@");
        }
        else if (value instanceof KClassValue) {
            final KClassValue.Value classValue = ((KClassValue)value).getValue();
            if (classValue instanceof KClassValue.Value.LocalClass) {
                s = ((KClassValue.Value.LocalClass)classValue).getType() + "::class";
            }
            else {
                if (!(classValue instanceof KClassValue.Value.NormalClass)) {
                    throw new NoWhenBranchMatchedException();
                }
                final String string = ((KClassValue.Value.NormalClass)classValue).getClassId().asSingleFqName().asString();
                Intrinsics.checkExpressionValueIsNotNull(string, "classValue.classId.asSingleFqName().asString()");
                Object type = string;
                for (int arrayDimensions = ((KClassValue.Value.NormalClass)classValue).getArrayDimensions(), i = 0; i < arrayDimensions; ++i) {
                    final int it = i;
                    final int n = 0;
                    type = "kotlin.Array<" + (String)type + '>';
                }
                s = (String)type + "::class";
            }
        }
        else {
            s = value.toString();
        }
        return s;
    }
    
    private final boolean renderVisibility(final Visibility visibility, final StringBuilder builder) {
        Visibility visibility2 = visibility;
        if (!this.getModifiers().contains(DescriptorRendererModifier.VISIBILITY)) {
            return false;
        }
        if (this.getNormalizedVisibilities()) {
            visibility2 = visibility2.normalize();
        }
        if (!this.getRenderDefaultVisibility() && Intrinsics.areEqual(visibility2, Visibilities.DEFAULT_VISIBILITY)) {
            return false;
        }
        builder.append(this.renderKeyword(visibility2.getDisplayName())).append(" ");
        return true;
    }
    
    private final void renderModality(final Modality modality, final StringBuilder builder, final Modality defaultModality) {
        if (!this.getRenderDefaultModality() && modality == defaultModality) {
            return;
        }
        final boolean contains = this.getModifiers().contains(DescriptorRendererModifier.MODALITY);
        final String name = modality.name();
        final boolean value = contains;
        final String s = name;
        if (s == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        final String lowerCase = s.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
        this.renderModifier(builder, value, lowerCase);
    }
    
    private final Modality implicitModalityWithoutExtensions(@NotNull final MemberDescriptor $this$implicitModalityWithoutExtensions) {
        if ($this$implicitModalityWithoutExtensions instanceof ClassDescriptor) {
            return (((ClassDescriptor)$this$implicitModalityWithoutExtensions).getKind() == ClassKind.INTERFACE) ? Modality.ABSTRACT : Modality.FINAL;
        }
        DeclarationDescriptor containingDeclaration;
        if (!((containingDeclaration = $this$implicitModalityWithoutExtensions.getContainingDeclaration()) instanceof ClassDescriptor)) {
            containingDeclaration = null;
        }
        final ClassDescriptor classDescriptor = (ClassDescriptor)containingDeclaration;
        if (classDescriptor == null) {
            return Modality.FINAL;
        }
        final ClassDescriptor containingClassDescriptor = classDescriptor;
        if (!($this$implicitModalityWithoutExtensions instanceof CallableMemberDescriptor)) {
            return Modality.FINAL;
        }
        final Collection<? extends CallableMemberDescriptor> overriddenDescriptors = ((CallableMemberDescriptor)$this$implicitModalityWithoutExtensions).getOverriddenDescriptors();
        Intrinsics.checkExpressionValueIsNotNull(overriddenDescriptors, "this.overriddenDescriptors");
        if (!overriddenDescriptors.isEmpty() && containingClassDescriptor.getModality() != Modality.FINAL) {
            return Modality.OPEN;
        }
        if (containingClassDescriptor.getKind() == ClassKind.INTERFACE && (Intrinsics.areEqual($this$implicitModalityWithoutExtensions.getVisibility(), Visibilities.PRIVATE) ^ true)) {
            return ($this$implicitModalityWithoutExtensions.getModality() == Modality.ABSTRACT) ? Modality.ABSTRACT : Modality.OPEN;
        }
        return Modality.FINAL;
    }
    
    private final void renderModalityForCallable(final CallableMemberDescriptor callable, final StringBuilder builder) {
        if (!DescriptorUtils.isTopLevelDeclaration(callable) || callable.getModality() != Modality.FINAL) {
            if (this.getOverrideRenderingPolicy() == OverrideRenderingPolicy.RENDER_OVERRIDE && callable.getModality() == Modality.OPEN && this.overridesSomething(callable)) {
                return;
            }
            final Modality modality = callable.getModality();
            Intrinsics.checkExpressionValueIsNotNull(modality, "callable.modality");
            this.renderModality(modality, builder, this.implicitModalityWithoutExtensions(callable));
        }
    }
    
    private final void renderOverride(final CallableMemberDescriptor callableMember, final StringBuilder builder) {
        if (!this.getModifiers().contains(DescriptorRendererModifier.OVERRIDE)) {
            return;
        }
        if (this.overridesSomething(callableMember) && this.getOverrideRenderingPolicy() != OverrideRenderingPolicy.RENDER_OPEN) {
            this.renderModifier(builder, true, "override");
            if (this.getVerbose()) {
                builder.append("/*").append(callableMember.getOverriddenDescriptors().size()).append("*/ ");
            }
        }
    }
    
    private final void renderMemberKind(final CallableMemberDescriptor callableMember, final StringBuilder builder) {
        if (!this.getModifiers().contains(DescriptorRendererModifier.MEMBER_KIND)) {
            return;
        }
        if (this.getVerbose() && callableMember.getKind() != CallableMemberDescriptor.Kind.DECLARATION) {
            final StringBuilder append = builder.append("/*");
            final String name = callableMember.getKind().name();
            final StringBuilder sb = append;
            final String s = name;
            if (s == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            final String lowerCase = s.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
            sb.append(lowerCase).append("*/ ");
        }
    }
    
    private final void renderModifier(final StringBuilder builder, final boolean value, final String modifier) {
        if (value) {
            builder.append(this.renderKeyword(modifier));
            builder.append(" ");
        }
    }
    
    private final void renderMemberModifiers(final MemberDescriptor descriptor, final StringBuilder builder) {
        this.renderModifier(builder, descriptor.isExternal(), "external");
        this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.EXPECT) && descriptor.isExpect(), "expect");
        this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.ACTUAL) && descriptor.isActual(), "actual");
    }
    
    private final void renderAdditionalModifiers(final FunctionDescriptor functionDescriptor, final StringBuilder builder) {
        boolean b2 = false;
        Label_0130: {
            if (functionDescriptor.isOperator()) {
                final Collection<? extends FunctionDescriptor> overriddenDescriptors = functionDescriptor.getOverriddenDescriptors();
                Intrinsics.checkExpressionValueIsNotNull(overriddenDescriptors, "functionDescriptor.overriddenDescriptors");
                final Iterable $this$none$iv = overriddenDescriptors;
                final int $i$f$none = 0;
                boolean b = false;
                Label_0115: {
                    if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                        b = true;
                    }
                    else {
                        for (final Object element$iv : $this$none$iv) {
                            final FunctionDescriptor it = (FunctionDescriptor)element$iv;
                            final int n = 0;
                            final FunctionDescriptor value = it;
                            Intrinsics.checkExpressionValueIsNotNull(value, "it");
                            if (value.isOperator()) {
                                b = false;
                                break Label_0115;
                            }
                        }
                        b = true;
                    }
                }
                if (b || this.getAlwaysRenderModifiers()) {
                    b2 = true;
                    break Label_0130;
                }
            }
            b2 = false;
        }
        final boolean isOperator = b2;
        boolean b4 = false;
        Label_0261: {
            if (functionDescriptor.isInfix()) {
                final Collection<? extends FunctionDescriptor> overriddenDescriptors2 = functionDescriptor.getOverriddenDescriptors();
                Intrinsics.checkExpressionValueIsNotNull(overriddenDescriptors2, "functionDescriptor.overriddenDescriptors");
                final Iterable $this$none$iv2 = overriddenDescriptors2;
                final int $i$f$none2 = 0;
                boolean b3 = false;
                Label_0246: {
                    if ($this$none$iv2 instanceof Collection && ((Collection)$this$none$iv2).isEmpty()) {
                        b3 = true;
                    }
                    else {
                        for (final Object element$iv2 : $this$none$iv2) {
                            final FunctionDescriptor it2 = (FunctionDescriptor)element$iv2;
                            final int n2 = 0;
                            final FunctionDescriptor value2 = it2;
                            Intrinsics.checkExpressionValueIsNotNull(value2, "it");
                            if (value2.isInfix()) {
                                b3 = false;
                                break Label_0246;
                            }
                        }
                        b3 = true;
                    }
                }
                if (b3 || this.getAlwaysRenderModifiers()) {
                    b4 = true;
                    break Label_0261;
                }
            }
            b4 = false;
        }
        final boolean isInfix = b4;
        this.renderModifier(builder, functionDescriptor.isTailrec(), "tailrec");
        this.renderSuspendModifier(functionDescriptor, builder);
        this.renderModifier(builder, functionDescriptor.isInline(), "inline");
        this.renderModifier(builder, isInfix, "infix");
        this.renderModifier(builder, isOperator, "operator");
    }
    
    private final void renderSuspendModifier(final FunctionDescriptor functionDescriptor, final StringBuilder builder) {
        this.renderModifier(builder, functionDescriptor.isSuspend(), "suspend");
    }
    
    @NotNull
    @Override
    public String render(@NotNull final DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkParameterIsNotNull(declarationDescriptor, "declarationDescriptor");
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        declarationDescriptor.accept((DeclarationDescriptorVisitor<Object, StringBuilder>)new RenderDeclarationDescriptorVisitor(), $this$buildString);
        if (this.getWithDefinedIn()) {
            this.appendDefinedIn($this$buildString, declarationDescriptor);
        }
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    private final void renderTypeParameter(final TypeParameterDescriptor typeParameter, final StringBuilder builder, final boolean topLevel) {
        if (topLevel) {
            builder.append(this.lt());
        }
        if (this.getVerbose()) {
            builder.append("/*").append(typeParameter.getIndex()).append("*/ ");
        }
        this.renderModifier(builder, typeParameter.isReified(), "reified");
        final String variance = typeParameter.getVariance().getLabel();
        this.renderModifier(builder, variance.length() > 0, variance);
        renderAnnotations$default(this, builder, typeParameter, null, 2, null);
        this.renderName(typeParameter, builder, topLevel);
        final int upperBoundsCount = typeParameter.getUpperBounds().size();
        if ((upperBoundsCount > 1 && !topLevel) || upperBoundsCount == 1) {
            final KotlinType upperBound = typeParameter.getUpperBounds().iterator().next();
            if (!KotlinBuiltIns.isDefaultBound(upperBound)) {
                final StringBuilder append = builder.append(" : ");
                final KotlinType kotlinType = upperBound;
                Intrinsics.checkExpressionValueIsNotNull(kotlinType, "upperBound");
                append.append(this.renderType(kotlinType));
            }
        }
        else if (topLevel) {
            boolean first = true;
            for (final KotlinType upperBound2 : typeParameter.getUpperBounds()) {
                if (KotlinBuiltIns.isDefaultBound(upperBound2)) {
                    continue;
                }
                if (first) {
                    builder.append(" : ");
                }
                else {
                    builder.append(" & ");
                }
                final KotlinType kotlinType2 = upperBound2;
                Intrinsics.checkExpressionValueIsNotNull(kotlinType2, "upperBound");
                builder.append(this.renderType(kotlinType2));
                first = false;
            }
        }
        if (topLevel) {
            builder.append(this.gt());
        }
    }
    
    private final void renderTypeParameters(final List<? extends TypeParameterDescriptor> typeParameters, final StringBuilder builder, final boolean withSpace) {
        if (this.getWithoutTypeParameters()) {
            return;
        }
        if (!typeParameters.isEmpty()) {
            builder.append(this.lt());
            this.renderTypeParameterList(builder, typeParameters);
            builder.append(this.gt());
            if (withSpace) {
                builder.append(" ");
            }
        }
    }
    
    private final void renderTypeParameterList(final StringBuilder builder, final List<? extends TypeParameterDescriptor> typeParameters) {
        final Iterator iterator = typeParameters.iterator();
        while (iterator.hasNext()) {
            final TypeParameterDescriptor typeParameterDescriptor = iterator.next();
            this.renderTypeParameter(typeParameterDescriptor, builder, false);
            if (iterator.hasNext()) {
                builder.append(", ");
            }
        }
    }
    
    private final void renderFunction(final FunctionDescriptor function, final StringBuilder builder) {
        if (!this.getStartFromName()) {
            if (!this.getStartFromDeclarationKeyword()) {
                renderAnnotations$default(this, builder, function, null, 2, null);
                final Visibility visibility = function.getVisibility();
                Intrinsics.checkExpressionValueIsNotNull(visibility, "function.visibility");
                this.renderVisibility(visibility, builder);
                this.renderModalityForCallable(function, builder);
                if (this.getIncludeAdditionalModifiers()) {
                    this.renderMemberModifiers(function, builder);
                }
                this.renderOverride(function, builder);
                if (this.getIncludeAdditionalModifiers()) {
                    this.renderAdditionalModifiers(function, builder);
                }
                else {
                    this.renderSuspendModifier(function, builder);
                }
                this.renderMemberKind(function, builder);
                if (this.getVerbose()) {
                    if (function.isHiddenToOvercomeSignatureClash()) {
                        builder.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (function.isHiddenForResolutionEverywhereBesideSupercalls()) {
                        builder.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            builder.append(this.renderKeyword("fun")).append(" ");
            final List<TypeParameterDescriptor> typeParameters = function.getTypeParameters();
            Intrinsics.checkExpressionValueIsNotNull(typeParameters, "function.typeParameters");
            this.renderTypeParameters(typeParameters, builder, true);
            this.renderReceiver(function, builder);
        }
        this.renderName(function, builder, true);
        final List<ValueParameterDescriptor> valueParameters = function.getValueParameters();
        Intrinsics.checkExpressionValueIsNotNull(valueParameters, "function.valueParameters");
        this.renderValueParameters(valueParameters, function.hasSynthesizedParameterNames(), builder);
        this.renderReceiverAfterName(function, builder);
        final KotlinType returnType = function.getReturnType();
        if (!this.getWithoutReturnType() && (this.getUnitReturnType() || returnType == null || !KotlinBuiltIns.isUnit(returnType))) {
            builder.append(": ").append((returnType == null) ? "[NULL]" : this.renderType(returnType));
        }
        final List<TypeParameterDescriptor> typeParameters2 = function.getTypeParameters();
        Intrinsics.checkExpressionValueIsNotNull(typeParameters2, "function.typeParameters");
        this.renderWhereSuffix(typeParameters2, builder);
    }
    
    private final void renderReceiverAfterName(final CallableDescriptor callableDescriptor, final StringBuilder builder) {
        if (!this.getReceiverAfterName()) {
            return;
        }
        final ReceiverParameterDescriptor receiver = callableDescriptor.getExtensionReceiverParameter();
        if (receiver != null) {
            final StringBuilder append = builder.append(" on ");
            final KotlinType type = receiver.getType();
            Intrinsics.checkExpressionValueIsNotNull(type, "receiver.type");
            append.append(this.renderType(type));
        }
    }
    
    private final void renderReceiver(final CallableDescriptor callableDescriptor, final StringBuilder builder) {
        final ReceiverParameterDescriptor receiver = callableDescriptor.getExtensionReceiverParameter();
        if (receiver != null) {
            this.renderAnnotations(builder, receiver, AnnotationUseSiteTarget.RECEIVER);
            final KotlinType type2 = receiver.getType();
            Intrinsics.checkExpressionValueIsNotNull(type2, "receiver.type");
            final KotlinType type = type2;
            String result = this.renderType(type);
            if (this.shouldRenderAsPrettyFunctionType(type) && !TypeUtils.isNullableType(type)) {
                result = '(' + result + ')';
            }
            builder.append(result).append(".");
        }
    }
    
    private final void renderConstructor(final ConstructorDescriptor constructor, final StringBuilder builder) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_2         /* builder */
        //     2: aload_1         /* constructor */
        //     3: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //     6: aconst_null    
        //     7: iconst_2       
        //     8: aconst_null    
        //     9: invokestatic    kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderAnnotations$default:(Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl;Ljava/lang/StringBuilder;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;ILjava/lang/Object;)V
        //    12: aload_0         /* this */
        //    13: aload_1         /* constructor */
        //    14: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getVisibility:()Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;
        //    19: dup            
        //    20: ldc_w           "constructor.visibility"
        //    23: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    26: aload_2         /* builder */
        //    27: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderVisibility:(Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;Ljava/lang/StringBuilder;)Z
        //    30: istore_3        /* visibilityRendered */
        //    31: aload_0         /* this */
        //    32: aload_1         /* constructor */
        //    33: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    36: aload_2         /* builder */
        //    37: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderMemberKind:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Ljava/lang/StringBuilder;)V
        //    40: aload_0         /* this */
        //    41: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getRenderConstructorKeyword:()Z
        //    44: ifne            60
        //    47: aload_1         /* constructor */
        //    48: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.isPrimary:()Z
        //    53: ifeq            60
        //    56: iload_3         /* visibilityRendered */
        //    57: ifeq            64
        //    60: iconst_1       
        //    61: goto            65
        //    64: iconst_0       
        //    65: istore          constructorKeywordRendered
        //    67: iload           constructorKeywordRendered
        //    69: ifeq            84
        //    72: aload_2         /* builder */
        //    73: aload_0         /* this */
        //    74: ldc_w           "constructor"
        //    77: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderKeyword:(Ljava/lang/String;)Ljava/lang/String;
        //    80: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    83: pop            
        //    84: aload_1         /* constructor */
        //    85: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;
        //    90: dup            
        //    91: ldc_w           "constructor.containingDeclaration"
        //    94: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    97: astore          classDescriptor
        //    99: aload_0         /* this */
        //   100: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getSecondaryConstructorsAsPrimary:()Z
        //   103: ifeq            149
        //   106: iload           constructorKeywordRendered
        //   108: ifeq            119
        //   111: aload_2         /* builder */
        //   112: ldc_w           " "
        //   115: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   118: pop            
        //   119: aload_0         /* this */
        //   120: aload           classDescriptor
        //   122: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   125: aload_2         /* builder */
        //   126: iconst_1       
        //   127: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderName:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Ljava/lang/StringBuilder;Z)V
        //   130: aload_0         /* this */
        //   131: aload_1         /* constructor */
        //   132: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getTypeParameters:()Ljava/util/List;
        //   137: dup            
        //   138: ldc_w           "constructor.typeParameters"
        //   141: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   144: aload_2         /* builder */
        //   145: iconst_0       
        //   146: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderTypeParameters:(Ljava/util/List;Ljava/lang/StringBuilder;Z)V
        //   149: aload_0         /* this */
        //   150: aload_1         /* constructor */
        //   151: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getValueParameters:()Ljava/util/List;
        //   156: dup            
        //   157: ldc_w           "constructor.valueParameters"
        //   160: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   163: checkcast       Ljava/util/Collection;
        //   166: aload_1         /* constructor */
        //   167: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.hasSynthesizedParameterNames:()Z
        //   172: aload_2         /* builder */
        //   173: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderValueParameters:(Ljava/util/Collection;ZLjava/lang/StringBuilder;)V
        //   176: aload_0         /* this */
        //   177: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getRenderConstructorDelegation:()Z
        //   180: ifeq            456
        //   183: aload_1         /* constructor */
        //   184: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.isPrimary:()Z
        //   189: ifne            456
        //   192: aload           classDescriptor
        //   194: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   197: ifeq            456
        //   200: aload           classDescriptor
        //   202: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   205: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getUnsubstitutedPrimaryConstructor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   210: astore          primaryConstructor
        //   212: aload           primaryConstructor
        //   214: ifnull          456
        //   217: aload           primaryConstructor
        //   219: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getValueParameters:()Ljava/util/List;
        //   224: dup            
        //   225: ldc_w           "primaryConstructor.valueParameters"
        //   228: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   231: checkcast       Ljava/lang/Iterable;
        //   234: astore          $this$filter$iv
        //   236: iconst_0       
        //   237: istore          $i$f$filter
        //   239: aload           $this$filter$iv
        //   241: astore          10
        //   243: new             Ljava/util/ArrayList;
        //   246: dup            
        //   247: invokespecial   java/util/ArrayList.<init>:()V
        //   250: checkcast       Ljava/util/Collection;
        //   253: astore          destination$iv$iv
        //   255: iconst_0       
        //   256: istore          $i$f$filterTo
        //   258: aload           $this$filterTo$iv$iv
        //   260: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   265: astore          13
        //   267: aload           13
        //   269: invokeinterface java/util/Iterator.hasNext:()Z
        //   274: ifeq            337
        //   277: aload           13
        //   279: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   284: astore          element$iv$iv
        //   286: aload           element$iv$iv
        //   288: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   291: astore          it
        //   293: iconst_0       
        //   294: istore          $i$a$-filter-DescriptorRendererImpl$renderConstructor$parametersWithoutDefault$1
        //   296: aload           it
        //   298: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
        //   303: ifne            320
        //   306: aload           it
        //   308: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getVarargElementType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   313: ifnonnull       320
        //   316: iconst_1       
        //   317: goto            321
        //   320: iconst_0       
        //   321: ifeq            267
        //   324: aload           destination$iv$iv
        //   326: aload           element$iv$iv
        //   328: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   333: pop            
        //   334: goto            267
        //   337: aload           destination$iv$iv
        //   339: checkcast       Ljava/util/List;
        //   342: astore          parametersWithoutDefault
        //   344: aload           parametersWithoutDefault
        //   346: checkcast       Ljava/util/Collection;
        //   349: astore          8
        //   351: iconst_0       
        //   352: istore          9
        //   354: aload           8
        //   356: invokeinterface java/util/Collection.isEmpty:()Z
        //   361: ifne            368
        //   364: iconst_1       
        //   365: goto            369
        //   368: iconst_0       
        //   369: ifeq            456
        //   372: aload_2         /* builder */
        //   373: ldc_w           " : "
        //   376: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   379: aload_0         /* this */
        //   380: ldc_w           "this"
        //   383: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderKeyword:(Ljava/lang/String;)Ljava/lang/String;
        //   386: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   389: pop            
        //   390: aload_2         /* builder */
        //   391: aload           parametersWithoutDefault
        //   393: checkcast       Ljava/lang/Iterable;
        //   396: ldc_w           "("
        //   399: checkcast       Ljava/lang/CharSequence;
        //   402: ldc_w           ")"
        //   405: checkcast       Ljava/lang/CharSequence;
        //   408: ldc_w           ", "
        //   411: checkcast       Ljava/lang/CharSequence;
        //   414: iconst_0       
        //   415: aconst_null    
        //   416: getstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl$renderConstructor$1.INSTANCE:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl$renderConstructor$1;
        //   419: checkcast       Lkotlin/jvm/functions/Function1;
        //   422: astore          8
        //   424: astore          9
        //   426: istore          10
        //   428: astore          11
        //   430: astore          12
        //   432: astore          13
        //   434: aload           11
        //   436: aload           13
        //   438: aload           12
        //   440: iload           10
        //   442: aload           9
        //   444: aload           8
        //   446: bipush          24
        //   448: aconst_null    
        //   449: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   452: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   455: pop            
        //   456: aload_0         /* this */
        //   457: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getSecondaryConstructorsAsPrimary:()Z
        //   460: ifeq            481
        //   463: aload_0         /* this */
        //   464: aload_1         /* constructor */
        //   465: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getTypeParameters:()Ljava/util/List;
        //   470: dup            
        //   471: ldc_w           "constructor.typeParameters"
        //   474: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   477: aload_2         /* builder */
        //   478: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderWhereSuffix:(Ljava/util/List;Ljava/lang/StringBuilder;)V
        //   481: return         
        //    StackMapTable: 00 0E 3C 03 40 01 FD 00 12 00 01 FF 00 22 00 06 07 00 02 07 05 FD 07 00 66 00 00 07 02 7C 00 00 1D FF 00 75 00 0E 07 00 02 07 05 FD 07 00 66 00 00 00 00 00 00 00 00 07 01 BF 00 07 01 C8 00 00 FC 00 34 07 01 0F 40 01 F8 00 0F FF 00 1E 00 08 07 00 02 07 05 FD 07 00 66 00 00 00 00 07 02 2B 00 00 40 01 FF 00 56 00 03 07 00 02 07 05 FD 07 00 66 00 00 F8 00 18
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void renderWhereSuffix(final List<? extends TypeParameterDescriptor> typeParameters, final StringBuilder builder) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getWithoutTypeParameters:()Z
        //     4: ifeq            8
        //     7: return         
        //     8: new             Ljava/util/ArrayList;
        //    11: dup            
        //    12: iconst_0       
        //    13: invokespecial   java/util/ArrayList.<init>:(I)V
        //    16: astore_3        /* upperBoundStrings */
        //    17: aload_1         /* typeParameters */
        //    18: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    23: astore          5
        //    25: aload           5
        //    27: invokeinterface java/util/Iterator.hasNext:()Z
        //    32: ifeq            198
        //    35: aload           5
        //    37: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    42: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    45: astore          typeParameter
        //    47: aload           typeParameter
        //    49: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //    54: dup            
        //    55: ldc_w           "typeParameter.upperBounds"
        //    58: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    61: checkcast       Ljava/lang/Iterable;
        //    64: iconst_1       
        //    65: invokestatic    kotlin/collections/CollectionsKt.drop:(Ljava/lang/Iterable;I)Ljava/util/List;
        //    68: checkcast       Ljava/lang/Iterable;
        //    71: astore          $this$mapTo$iv
        //    73: iconst_0       
        //    74: istore          $i$f$mapTo
        //    76: aload           $this$mapTo$iv
        //    78: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    83: astore          8
        //    85: aload           8
        //    87: invokeinterface java/util/Iterator.hasNext:()Z
        //    92: ifeq            189
        //    95: aload           8
        //    97: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   102: astore          item$iv
        //   104: aload_3         /* upperBoundStrings */
        //   105: checkcast       Ljava/util/Collection;
        //   108: aload           item$iv
        //   110: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   113: astore          10
        //   115: astore          12
        //   117: iconst_0       
        //   118: istore          $i$a$-mapTo-DescriptorRendererImpl$renderWhereSuffix$1
        //   120: new             Ljava/lang/StringBuilder;
        //   123: dup            
        //   124: invokespecial   java/lang/StringBuilder.<init>:()V
        //   127: aload_0         /* this */
        //   128: aload           typeParameter
        //   130: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   135: dup            
        //   136: ldc_w           "typeParameter.name"
        //   139: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   142: iconst_0       
        //   143: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderName:(Lkotlin/reflect/jvm/internal/impl/name/Name;Z)Ljava/lang/String;
        //   146: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   149: ldc_w           " : "
        //   152: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   155: aload_0         /* this */
        //   156: aload           it
        //   158: dup            
        //   159: ldc_w           "it"
        //   162: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   165: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/lang/String;
        //   168: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   171: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   174: astore          13
        //   176: aload           12
        //   178: aload           13
        //   180: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   185: pop            
        //   186: goto            85
        //   189: aload_3         /* upperBoundStrings */
        //   190: checkcast       Ljava/util/Collection;
        //   193: pop            
        //   194: nop            
        //   195: goto            25
        //   198: aload_3         /* upperBoundStrings */
        //   199: invokevirtual   java/util/ArrayList.isEmpty:()Z
        //   202: ifne            255
        //   205: aload_2         /* builder */
        //   206: ldc_w           " "
        //   209: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   212: aload_0         /* this */
        //   213: ldc_w           "where"
        //   216: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderKeyword:(Ljava/lang/String;)Ljava/lang/String;
        //   219: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   222: ldc_w           " "
        //   225: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   228: pop            
        //   229: aload_3         /* upperBoundStrings */
        //   230: checkcast       Ljava/lang/Iterable;
        //   233: aload_2         /* builder */
        //   234: checkcast       Ljava/lang/Appendable;
        //   237: ldc_w           ", "
        //   240: checkcast       Ljava/lang/CharSequence;
        //   243: aconst_null    
        //   244: aconst_null    
        //   245: iconst_0       
        //   246: aconst_null    
        //   247: aconst_null    
        //   248: bipush          124
        //   250: aconst_null    
        //   251: invokestatic    kotlin/collections/CollectionsKt.joinTo$default:(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Appendable;
        //   254: pop            
        //   255: return         
        //    Signature:
        //  (Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;>;Ljava/lang/StringBuilder;)V
        //    StackMapTable: 00 06 08 FF 00 10 00 06 07 00 02 00 07 00 66 07 03 D9 00 07 01 C8 00 00 FF 00 3B 00 09 07 00 02 00 07 00 66 07 03 D9 07 01 9D 07 01 C8 00 00 07 01 C8 00 00 FF 00 67 00 06 07 00 02 00 07 00 66 07 03 D9 00 07 01 C8 00 00 F9 00 08 FF 00 38 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void renderValueParameters(final Collection<? extends ValueParameterDescriptor> parameters, final boolean synthesizedParameterNames, final StringBuilder builder) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iload_2         /* synthesizedParameterNames */
        //     2: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.shouldRenderParameterNames:(Z)Z
        //     5: istore          includeNames
        //     7: aload_1         /* parameters */
        //     8: invokeinterface java/util/Collection.size:()I
        //    13: istore          parameterCount
        //    15: aload_0         /* this */
        //    16: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getValueParametersHandler:()Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer$ValueParametersHandler;
        //    19: iload           parameterCount
        //    21: aload_3         /* builder */
        //    22: invokeinterface kotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer$ValueParametersHandler.appendBeforeValueParameters:(ILjava/lang/StringBuilder;)V
        //    27: iconst_0       
        //    28: istore          6
        //    30: aload_1         /* parameters */
        //    31: checkcast       Ljava/lang/Iterable;
        //    34: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    39: astore          8
        //    41: aload           8
        //    43: invokeinterface java/util/Iterator.hasNext:()Z
        //    48: ifeq            111
        //    51: aload           8
        //    53: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    58: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //    61: astore          parameter
        //    63: aload_0         /* this */
        //    64: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getValueParametersHandler:()Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer$ValueParametersHandler;
        //    67: aload           parameter
        //    69: iload           index
        //    71: iload           parameterCount
        //    73: aload_3         /* builder */
        //    74: invokeinterface kotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer$ValueParametersHandler.appendBeforeValueParameter:(Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;IILjava/lang/StringBuilder;)V
        //    79: aload_0         /* this */
        //    80: aload           parameter
        //    82: iload           includeNames
        //    84: aload_3         /* builder */
        //    85: iconst_0       
        //    86: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderValueParameter:(Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;ZLjava/lang/StringBuilder;Z)V
        //    89: aload_0         /* this */
        //    90: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getValueParametersHandler:()Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer$ValueParametersHandler;
        //    93: aload           parameter
        //    95: iload           index
        //    97: iload           parameterCount
        //    99: aload_3         /* builder */
        //   100: invokeinterface kotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer$ValueParametersHandler.appendAfterValueParameter:(Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;IILjava/lang/StringBuilder;)V
        //   105: iinc            index, 1
        //   108: goto            41
        //   111: aload_0         /* this */
        //   112: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getValueParametersHandler:()Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer$ValueParametersHandler;
        //   115: iload           parameterCount
        //   117: aload_3         /* builder */
        //   118: invokeinterface kotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer$ValueParametersHandler.appendAfterValueParameters:(ILjava/lang/StringBuilder;)V
        //   123: return         
        //    Signature:
        //  (Ljava/util/Collection<+Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;>;ZLjava/lang/StringBuilder;)V
        //    StackMapTable: 00 02 FF 00 29 00 09 07 00 02 00 00 07 00 66 01 01 01 00 07 01 C8 00 00 FF 00 45 00 06 07 00 02 00 00 07 00 66 00 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean shouldRenderParameterNames(final boolean synthesizedParameterNames) {
        switch (DescriptorRendererImpl$WhenMappings.$EnumSwitchMapping$4[this.getParameterNameRenderingPolicy().ordinal()]) {
            case 1: {
                return true;
            }
            case 2: {
                return !synthesizedParameterNames;
            }
            case 3: {
                return false;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
    
    private final void renderValueParameter(final ValueParameterDescriptor valueParameter, final boolean includeName, final StringBuilder builder, final boolean topLevel) {
        if (topLevel) {
            builder.append(this.renderKeyword("value-parameter")).append(" ");
        }
        if (this.getVerbose()) {
            builder.append("/*").append(valueParameter.getIndex()).append("*/ ");
        }
        renderAnnotations$default(this, builder, valueParameter, null, 2, null);
        this.renderModifier(builder, valueParameter.isCrossinline(), "crossinline");
        this.renderModifier(builder, valueParameter.isNoinline(), "noinline");
        if (this.getRenderPrimaryConstructorParametersAsProperties()) {
            CallableDescriptor containingDeclaration;
            if (!((containingDeclaration = valueParameter.getContainingDeclaration()) instanceof ClassConstructorDescriptor)) {
                containingDeclaration = null;
            }
            final ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor)containingDeclaration;
            if (classConstructorDescriptor != null) {
                if (classConstructorDescriptor.isPrimary()) {
                    this.renderModifier(builder, this.getActualPropertiesInPrimaryConstructor(), "actual");
                    this.renderModifier(builder, true, "val");
                }
            }
        }
        this.renderVariable(valueParameter, includeName, builder, topLevel);
        final boolean withDefaultValue = this.getDefaultParameterValueRenderer() != null && (this.getDebugMode() ? valueParameter.declaresDefaultValue() : DescriptorUtilsKt.declaresOrInheritsDefaultValue(valueParameter));
        if (withDefaultValue) {
            final StringBuilder append = new StringBuilder().append(" = ");
            final Function1<ValueParameterDescriptor, String> defaultParameterValueRenderer = this.getDefaultParameterValueRenderer();
            if (defaultParameterValueRenderer == null) {
                Intrinsics.throwNpe();
            }
            builder.append(append.append(defaultParameterValueRenderer.invoke(valueParameter)).toString());
        }
    }
    
    private final void renderValVarPrefix(final VariableDescriptor variable, final StringBuilder builder) {
        if (!(variable instanceof ValueParameterDescriptor)) {
            builder.append(this.renderKeyword(variable.isVar() ? "var" : "val")).append(" ");
        }
    }
    
    private final void renderVariable(final VariableDescriptor variable, final boolean includeName, final StringBuilder builder, final boolean topLevel) {
        final KotlinType type = variable.getType();
        Intrinsics.checkExpressionValueIsNotNull(type, "variable.type");
        final KotlinType realType = type;
        VariableDescriptor variableDescriptor = variable;
        if (!(variable instanceof ValueParameterDescriptor)) {
            variableDescriptor = null;
        }
        final ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor)variableDescriptor;
        final KotlinType varargElementType = (valueParameterDescriptor != null) ? valueParameterDescriptor.getVarargElementType() : null;
        KotlinType kotlinType;
        if ((kotlinType = varargElementType) == null) {
            kotlinType = realType;
        }
        final KotlinType typeToRender = kotlinType;
        this.renderModifier(builder, varargElementType != null, "vararg");
        if (topLevel && !this.getStartFromName()) {
            this.renderValVarPrefix(variable, builder);
        }
        if (includeName) {
            this.renderName(variable, builder, topLevel);
            builder.append(": ");
        }
        builder.append(this.renderType(typeToRender));
        this.renderInitializer(variable, builder);
        if (this.getVerbose() && varargElementType != null) {
            builder.append(" /*").append(this.renderType(realType)).append("*/");
        }
    }
    
    private final void renderProperty(final PropertyDescriptor property, final StringBuilder builder) {
        if (!this.getStartFromName()) {
            if (!this.getStartFromDeclarationKeyword()) {
                this.renderPropertyAnnotations(property, builder);
                final Visibility visibility = property.getVisibility();
                Intrinsics.checkExpressionValueIsNotNull(visibility, "property.visibility");
                this.renderVisibility(visibility, builder);
                this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.CONST) && property.isConst(), "const");
                this.renderMemberModifiers(property, builder);
                this.renderModalityForCallable(property, builder);
                this.renderOverride(property, builder);
                this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.LATEINIT) && property.isLateInit(), "lateinit");
                this.renderMemberKind(property, builder);
            }
            this.renderValVarPrefix(property, builder);
            final List<TypeParameterDescriptor> typeParameters = property.getTypeParameters();
            Intrinsics.checkExpressionValueIsNotNull(typeParameters, "property.typeParameters");
            this.renderTypeParameters(typeParameters, builder, true);
            this.renderReceiver(property, builder);
        }
        this.renderName(property, builder, true);
        final StringBuilder append = builder.append(": ");
        final KotlinType type = property.getType();
        Intrinsics.checkExpressionValueIsNotNull(type, "property.type");
        append.append(this.renderType(type));
        this.renderReceiverAfterName(property, builder);
        this.renderInitializer(property, builder);
        final List<TypeParameterDescriptor> typeParameters2 = property.getTypeParameters();
        Intrinsics.checkExpressionValueIsNotNull(typeParameters2, "property.typeParameters");
        this.renderWhereSuffix(typeParameters2, builder);
    }
    
    private final void renderPropertyAnnotations(final PropertyDescriptor property, final StringBuilder builder) {
        if (!this.getModifiers().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            return;
        }
        renderAnnotations$default(this, builder, property, null, 2, null);
        final FieldDescriptor backingField = property.getBackingField();
        if (backingField != null) {
            final FieldDescriptor it = backingField;
            final int n = 0;
            final FieldDescriptor value = it;
            Intrinsics.checkExpressionValueIsNotNull(value, "it");
            this.renderAnnotations(builder, value, AnnotationUseSiteTarget.FIELD);
        }
        final FieldDescriptor delegateField = property.getDelegateField();
        if (delegateField != null) {
            final FieldDescriptor it = delegateField;
            final int n2 = 0;
            final FieldDescriptor value2 = it;
            Intrinsics.checkExpressionValueIsNotNull(value2, "it");
            this.renderAnnotations(builder, value2, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
        }
        if (this.getPropertyAccessorRenderingPolicy() == PropertyAccessorRenderingPolicy.NONE) {
            final PropertyGetterDescriptor getter = property.getGetter();
            if (getter != null) {
                final PropertyGetterDescriptor it2 = getter;
                final int n3 = 0;
                final PropertyGetterDescriptor value3 = it2;
                Intrinsics.checkExpressionValueIsNotNull(value3, "it");
                this.renderAnnotations(builder, value3, AnnotationUseSiteTarget.PROPERTY_GETTER);
            }
            final PropertySetterDescriptor setter2 = property.getSetter();
            if (setter2 != null) {
                final PropertySetterDescriptor setter = setter2;
                final int n4 = 0;
                final PropertySetterDescriptor it3 = setter;
                final int n5 = 0;
                final PropertySetterDescriptor value4 = it3;
                Intrinsics.checkExpressionValueIsNotNull(value4, "it");
                this.renderAnnotations(builder, value4, AnnotationUseSiteTarget.PROPERTY_SETTER);
                final PropertySetterDescriptor value5 = setter;
                Intrinsics.checkExpressionValueIsNotNull(value5, "setter");
                final List<ValueParameterDescriptor> valueParameters = value5.getValueParameters();
                Intrinsics.checkExpressionValueIsNotNull(valueParameters, "setter.valueParameters");
                final ValueParameterDescriptor it4 = (ValueParameterDescriptor)CollectionsKt___CollectionsKt.single((List<?>)valueParameters);
                final int n6 = 0;
                final ValueParameterDescriptor value6 = it4;
                Intrinsics.checkExpressionValueIsNotNull(value6, "it");
                this.renderAnnotations(builder, value6, AnnotationUseSiteTarget.SETTER_PARAMETER);
            }
        }
    }
    
    private final void renderInitializer(final VariableDescriptor variable, final StringBuilder builder) {
        if (this.getIncludePropertyConstant()) {
            final ConstantValue<?> compileTimeInitializer = variable.getCompileTimeInitializer();
            if (compileTimeInitializer != null) {
                final ConstantValue constant = compileTimeInitializer;
                final int n = 0;
                final StringBuilder append = builder.append(" = ");
                final ConstantValue constantValue = constant;
                Intrinsics.checkExpressionValueIsNotNull(constantValue, "constant");
                append.append(this.escape(this.renderConstant(constantValue)));
            }
        }
    }
    
    private final void renderTypeAlias(final TypeAliasDescriptor typeAlias, final StringBuilder builder) {
        renderAnnotations$default(this, builder, typeAlias, null, 2, null);
        final Visibility visibility = typeAlias.getVisibility();
        Intrinsics.checkExpressionValueIsNotNull(visibility, "typeAlias.visibility");
        this.renderVisibility(visibility, builder);
        this.renderMemberModifiers(typeAlias, builder);
        builder.append(this.renderKeyword("typealias")).append(" ");
        this.renderName(typeAlias, builder, true);
        final List<TypeParameterDescriptor> declaredTypeParameters = typeAlias.getDeclaredTypeParameters();
        Intrinsics.checkExpressionValueIsNotNull(declaredTypeParameters, "typeAlias.declaredTypeParameters");
        this.renderTypeParameters(declaredTypeParameters, builder, false);
        this.renderCapturedTypeParametersIfRequired(typeAlias, builder);
        builder.append(" = ").append(this.renderType(typeAlias.getUnderlyingType()));
    }
    
    private final void renderCapturedTypeParametersIfRequired(final ClassifierDescriptorWithTypeParameters classifier, final StringBuilder builder) {
        final List<TypeParameterDescriptor> declaredTypeParameters = classifier.getDeclaredTypeParameters();
        Intrinsics.checkExpressionValueIsNotNull(declaredTypeParameters, "classifier.declaredTypeParameters");
        final List typeParameters = declaredTypeParameters;
        final TypeConstructor typeConstructor = classifier.getTypeConstructor();
        Intrinsics.checkExpressionValueIsNotNull(typeConstructor, "classifier.typeConstructor");
        final List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
        Intrinsics.checkExpressionValueIsNotNull(parameters, "classifier.typeConstructor.parameters");
        final List typeConstructorParameters = parameters;
        if (this.getVerbose() && classifier.isInner() && typeConstructorParameters.size() > typeParameters.size()) {
            builder.append(" /*captured type parameters: ");
            this.renderTypeParameterList(builder, typeConstructorParameters.subList(typeParameters.size(), typeConstructorParameters.size()));
            builder.append("*/");
        }
    }
    
    private final void renderClass(final ClassDescriptor klass, final StringBuilder builder) {
        final boolean isEnumEntry = klass.getKind() == ClassKind.ENUM_ENTRY;
        if (!this.getStartFromName()) {
            renderAnnotations$default(this, builder, klass, null, 2, null);
            if (!isEnumEntry) {
                final Visibility visibility = klass.getVisibility();
                Intrinsics.checkExpressionValueIsNotNull(visibility, "klass.visibility");
                this.renderVisibility(visibility, builder);
            }
            if (klass.getKind() != ClassKind.INTERFACE || klass.getModality() != Modality.ABSTRACT) {
                final ClassKind kind = klass.getKind();
                Intrinsics.checkExpressionValueIsNotNull(kind, "klass.kind");
                if (!kind.isSingleton() || klass.getModality() != Modality.FINAL) {
                    final Modality modality = klass.getModality();
                    Intrinsics.checkExpressionValueIsNotNull(modality, "klass.modality");
                    this.renderModality(modality, builder, this.implicitModalityWithoutExtensions(klass));
                }
            }
            this.renderMemberModifiers(klass, builder);
            this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.INNER) && klass.isInner(), "inner");
            this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.DATA) && klass.isData(), "data");
            this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.INLINE) && klass.isInline(), "inline");
            this.renderClassKindPrefix(klass, builder);
        }
        if (!DescriptorUtils.isCompanionObject(klass)) {
            if (!this.getStartFromName()) {
                this.renderSpaceIfNeeded(builder);
            }
            this.renderName(klass, builder, true);
        }
        else {
            this.renderCompanionObjectName(klass, builder);
        }
        if (isEnumEntry) {
            return;
        }
        final List<TypeParameterDescriptor> declaredTypeParameters = klass.getDeclaredTypeParameters();
        Intrinsics.checkExpressionValueIsNotNull(declaredTypeParameters, "klass.declaredTypeParameters");
        final List typeParameters = declaredTypeParameters;
        this.renderTypeParameters(typeParameters, builder, false);
        this.renderCapturedTypeParametersIfRequired(klass, builder);
        final ClassKind kind2 = klass.getKind();
        Intrinsics.checkExpressionValueIsNotNull(kind2, "klass.kind");
        if (!kind2.isSingleton() && this.getClassWithPrimaryConstructor()) {
            final ClassConstructorDescriptor primaryConstructor = klass.getUnsubstitutedPrimaryConstructor();
            if (primaryConstructor != null) {
                builder.append(" ");
                renderAnnotations$default(this, builder, primaryConstructor, null, 2, null);
                final Visibility visibility2 = primaryConstructor.getVisibility();
                Intrinsics.checkExpressionValueIsNotNull(visibility2, "primaryConstructor.visibility");
                this.renderVisibility(visibility2, builder);
                builder.append(this.renderKeyword("constructor"));
                final List<ValueParameterDescriptor> valueParameters = primaryConstructor.getValueParameters();
                Intrinsics.checkExpressionValueIsNotNull(valueParameters, "primaryConstructor.valueParameters");
                this.renderValueParameters(valueParameters, primaryConstructor.hasSynthesizedParameterNames(), builder);
            }
        }
        this.renderSuperTypes(klass, builder);
        this.renderWhereSuffix(typeParameters, builder);
    }
    
    private final void renderSuperTypes(final ClassDescriptor klass, final StringBuilder builder) {
        if (this.getWithoutSuperTypes()) {
            return;
        }
        if (KotlinBuiltIns.isNothing(klass.getDefaultType())) {
            return;
        }
        final TypeConstructor typeConstructor = klass.getTypeConstructor();
        Intrinsics.checkExpressionValueIsNotNull(typeConstructor, "klass.typeConstructor");
        final Collection<KotlinType> supertypes2 = typeConstructor.getSupertypes();
        Intrinsics.checkExpressionValueIsNotNull(supertypes2, "klass.typeConstructor.supertypes");
        final Collection supertypes = supertypes2;
        if (supertypes.isEmpty() || (supertypes.size() == 1 && KotlinBuiltIns.isAnyOrNullableAny(supertypes.iterator().next()))) {
            return;
        }
        this.renderSpaceIfNeeded(builder);
        builder.append(": ");
        CollectionsKt___CollectionsKt.joinTo$default(supertypes, builder, ", ", null, null, 0, null, (Function1)new DescriptorRendererImpl$renderSuperTypes.DescriptorRendererImpl$renderSuperTypes$1(this), 60, null);
    }
    
    private final void renderClassKindPrefix(final ClassDescriptor klass, final StringBuilder builder) {
        builder.append(this.renderKeyword(DescriptorRenderer.Companion.getClassifierKindPrefix(klass)));
    }
    
    private final void renderPackageView(final PackageViewDescriptor packageView, final StringBuilder builder) {
        this.renderPackageHeader(packageView.getFqName(), "package", builder);
        if (this.getDebugMode()) {
            builder.append(" in context of ");
            this.renderName(packageView.getModule(), builder, false);
        }
    }
    
    private final void renderPackageFragment(final PackageFragmentDescriptor fragment, final StringBuilder builder) {
        this.renderPackageHeader(fragment.getFqName(), "package-fragment", builder);
        if (this.getDebugMode()) {
            builder.append(" in ");
            this.renderName(fragment.getContainingDeclaration(), builder, false);
        }
    }
    
    private final void renderPackageHeader(final FqName fqName, final String fragmentOrView, final StringBuilder builder) {
        builder.append(this.renderKeyword(fragmentOrView));
        final FqNameUnsafe unsafe = fqName.toUnsafe();
        Intrinsics.checkExpressionValueIsNotNull(unsafe, "fqName.toUnsafe()");
        final String fqNameString = this.renderFqName(unsafe);
        if (fqNameString.length() > 0) {
            builder.append(" ");
            builder.append(fqNameString);
        }
    }
    
    private final void renderAccessorModifiers(final PropertyAccessorDescriptor descriptor, final StringBuilder builder) {
        this.renderMemberModifiers(descriptor, builder);
    }
    
    private final void renderSpaceIfNeeded(final StringBuilder builder) {
        final int length = builder.length();
        if (length == 0 || builder.charAt(length - 1) != ' ') {
            builder.append(' ');
        }
    }
    
    private final String replacePrefixes(final String lowerRendered, final String lowerPrefix, final String upperRendered, final String upperPrefix, final String foldedPrefix) {
        if (StringsKt__StringsJVMKt.startsWith$default(lowerRendered, lowerPrefix, false, 2, null) && StringsKt__StringsJVMKt.startsWith$default(upperRendered, upperPrefix, false, 2, null)) {
            final int length = lowerPrefix.length();
            if (lowerRendered == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            final String substring = lowerRendered.substring(length);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.String).substring(startIndex)");
            final String lowerWithoutPrefix = substring;
            final int length2 = upperPrefix.length();
            if (upperRendered == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            final String substring2 = upperRendered.substring(length2);
            Intrinsics.checkExpressionValueIsNotNull(substring2, "(this as java.lang.String).substring(startIndex)");
            final String upperWithoutPrefix = substring2;
            final String flexibleCollectionName = foldedPrefix + lowerWithoutPrefix;
            if (Intrinsics.areEqual(lowerWithoutPrefix, upperWithoutPrefix)) {
                return flexibleCollectionName;
            }
            if (this.differsOnlyInNullability(lowerWithoutPrefix, upperWithoutPrefix)) {
                return flexibleCollectionName + "!";
            }
        }
        return null;
    }
    
    private final boolean differsOnlyInNullability(final String lower, final String upper) {
        return Intrinsics.areEqual(lower, StringsKt__StringsJVMKt.replace$default(upper, "?", "", false, 4, null)) || (StringsKt__StringsJVMKt.endsWith$default(upper, "?", false, 2, null) && Intrinsics.areEqual(lower + '?', upper)) || Intrinsics.areEqual('(' + lower + ")?", upper);
    }
    
    private final boolean overridesSomething(final CallableMemberDescriptor callable) {
        return !callable.getOverriddenDescriptors().isEmpty();
    }
    
    @NotNull
    public final DescriptorRendererOptionsImpl getOptions() {
        return this.options;
    }
    
    public DescriptorRendererImpl(@NotNull final DescriptorRendererOptionsImpl options) {
        Intrinsics.checkParameterIsNotNull(options, "options");
        this.options = options;
        final boolean locked = this.options.isLocked();
        if (_Assertions.ENABLED && !locked) {
            throw new AssertionError((Object)"Assertion failed");
        }
        this.functionTypeAnnotationsRenderer$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new DescriptorRendererImpl$functionTypeAnnotationsRenderer.DescriptorRendererImpl$functionTypeAnnotationsRenderer$2(this));
        this.functionTypeParameterTypesRenderer$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new DescriptorRendererImpl$functionTypeParameterTypesRenderer.DescriptorRendererImpl$functionTypeParameterTypesRenderer$2(this));
    }
    
    public boolean getActualPropertiesInPrimaryConstructor() {
        return this.options.getActualPropertiesInPrimaryConstructor();
    }
    
    public boolean getAlwaysRenderModifiers() {
        return this.options.getAlwaysRenderModifiers();
    }
    
    @NotNull
    @Override
    public AnnotationArgumentsRenderingPolicy getAnnotationArgumentsRenderingPolicy() {
        return this.options.getAnnotationArgumentsRenderingPolicy();
    }
    
    @Override
    public void setAnnotationArgumentsRenderingPolicy(@NotNull final AnnotationArgumentsRenderingPolicy <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.options.setAnnotationArgumentsRenderingPolicy(<set-?>);
    }
    
    @Nullable
    public Function1<AnnotationDescriptor, Boolean> getAnnotationFilter() {
        return this.options.getAnnotationFilter();
    }
    
    public boolean getBoldOnlyForNamesInHtml() {
        return this.options.getBoldOnlyForNamesInHtml();
    }
    
    public boolean getClassWithPrimaryConstructor() {
        return this.options.getClassWithPrimaryConstructor();
    }
    
    @NotNull
    public ClassifierNamePolicy getClassifierNamePolicy() {
        return this.options.getClassifierNamePolicy();
    }
    
    @Override
    public void setClassifierNamePolicy(@NotNull final ClassifierNamePolicy <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.options.setClassifierNamePolicy(<set-?>);
    }
    
    @Override
    public boolean getDebugMode() {
        return this.options.getDebugMode();
    }
    
    @Override
    public void setDebugMode(final boolean <set-?>) {
        this.options.setDebugMode(<set-?>);
    }
    
    @Nullable
    public Function1<ValueParameterDescriptor, String> getDefaultParameterValueRenderer() {
        return this.options.getDefaultParameterValueRenderer();
    }
    
    public boolean getEachAnnotationOnNewLine() {
        return this.options.getEachAnnotationOnNewLine();
    }
    
    @Override
    public boolean getEnhancedTypes() {
        return this.options.getEnhancedTypes();
    }
    
    @NotNull
    public Set<FqName> getExcludedAnnotationClasses() {
        return this.options.getExcludedAnnotationClasses();
    }
    
    @NotNull
    @Override
    public Set<FqName> getExcludedTypeAnnotationClasses() {
        return this.options.getExcludedTypeAnnotationClasses();
    }
    
    @Override
    public void setExcludedTypeAnnotationClasses(@NotNull final Set<FqName> <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.options.setExcludedTypeAnnotationClasses(<set-?>);
    }
    
    public boolean getIncludeAdditionalModifiers() {
        return this.options.getIncludeAdditionalModifiers();
    }
    
    public boolean getIncludeAnnotationArguments() {
        return this.options.getIncludeAnnotationArguments();
    }
    
    public boolean getIncludeEmptyAnnotationArguments() {
        return this.options.getIncludeEmptyAnnotationArguments();
    }
    
    public boolean getIncludePropertyConstant() {
        return this.options.getIncludePropertyConstant();
    }
    
    @NotNull
    public Set<DescriptorRendererModifier> getModifiers() {
        return this.options.getModifiers();
    }
    
    @Override
    public void setModifiers(@NotNull final Set<? extends DescriptorRendererModifier> <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.options.setModifiers(<set-?>);
    }
    
    public boolean getNormalizedVisibilities() {
        return this.options.getNormalizedVisibilities();
    }
    
    @NotNull
    public OverrideRenderingPolicy getOverrideRenderingPolicy() {
        return this.options.getOverrideRenderingPolicy();
    }
    
    @NotNull
    public ParameterNameRenderingPolicy getParameterNameRenderingPolicy() {
        return this.options.getParameterNameRenderingPolicy();
    }
    
    @Override
    public void setParameterNameRenderingPolicy(@NotNull final ParameterNameRenderingPolicy <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.options.setParameterNameRenderingPolicy(<set-?>);
    }
    
    public boolean getParameterNamesInFunctionalTypes() {
        return this.options.getParameterNamesInFunctionalTypes();
    }
    
    public boolean getPresentableUnresolvedTypes() {
        return this.options.getPresentableUnresolvedTypes();
    }
    
    @NotNull
    public PropertyAccessorRenderingPolicy getPropertyAccessorRenderingPolicy() {
        return this.options.getPropertyAccessorRenderingPolicy();
    }
    
    public boolean getReceiverAfterName() {
        return this.options.getReceiverAfterName();
    }
    
    @Override
    public void setReceiverAfterName(final boolean <set-?>) {
        this.options.setReceiverAfterName(<set-?>);
    }
    
    public boolean getRenderCompanionObjectName() {
        return this.options.getRenderCompanionObjectName();
    }
    
    @Override
    public void setRenderCompanionObjectName(final boolean <set-?>) {
        this.options.setRenderCompanionObjectName(<set-?>);
    }
    
    public boolean getRenderConstructorDelegation() {
        return this.options.getRenderConstructorDelegation();
    }
    
    public boolean getRenderConstructorKeyword() {
        return this.options.getRenderConstructorKeyword();
    }
    
    public boolean getRenderDefaultAnnotationArguments() {
        return this.options.getRenderDefaultAnnotationArguments();
    }
    
    public boolean getRenderDefaultModality() {
        return this.options.getRenderDefaultModality();
    }
    
    public boolean getRenderDefaultVisibility() {
        return this.options.getRenderDefaultVisibility();
    }
    
    public boolean getRenderPrimaryConstructorParametersAsProperties() {
        return this.options.getRenderPrimaryConstructorParametersAsProperties();
    }
    
    public boolean getRenderTypeExpansions() {
        return this.options.getRenderTypeExpansions();
    }
    
    public boolean getRenderUnabbreviatedType() {
        return this.options.getRenderUnabbreviatedType();
    }
    
    public boolean getSecondaryConstructorsAsPrimary() {
        return this.options.getSecondaryConstructorsAsPrimary();
    }
    
    public boolean getStartFromDeclarationKeyword() {
        return this.options.getStartFromDeclarationKeyword();
    }
    
    public boolean getStartFromName() {
        return this.options.getStartFromName();
    }
    
    @Override
    public void setStartFromName(final boolean <set-?>) {
        this.options.setStartFromName(<set-?>);
    }
    
    @NotNull
    public RenderingFormat getTextFormat() {
        return this.options.getTextFormat();
    }
    
    @Override
    public void setTextFormat(@NotNull final RenderingFormat <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.options.setTextFormat(<set-?>);
    }
    
    @NotNull
    public Function1<KotlinType, KotlinType> getTypeNormalizer() {
        return this.options.getTypeNormalizer();
    }
    
    public boolean getUninferredTypeParameterAsName() {
        return this.options.getUninferredTypeParameterAsName();
    }
    
    public boolean getUnitReturnType() {
        return this.options.getUnitReturnType();
    }
    
    @NotNull
    public ValueParametersHandler getValueParametersHandler() {
        return this.options.getValueParametersHandler();
    }
    
    public boolean getVerbose() {
        return this.options.getVerbose();
    }
    
    @Override
    public void setVerbose(final boolean <set-?>) {
        this.options.setVerbose(<set-?>);
    }
    
    public boolean getWithDefinedIn() {
        return this.options.getWithDefinedIn();
    }
    
    @Override
    public void setWithDefinedIn(final boolean <set-?>) {
        this.options.setWithDefinedIn(<set-?>);
    }
    
    public boolean getWithSourceFileForTopLevel() {
        return this.options.getWithSourceFileForTopLevel();
    }
    
    public boolean getWithoutReturnType() {
        return this.options.getWithoutReturnType();
    }
    
    public boolean getWithoutSuperTypes() {
        return this.options.getWithoutSuperTypes();
    }
    
    @Override
    public void setWithoutSuperTypes(final boolean <set-?>) {
        this.options.setWithoutSuperTypes(<set-?>);
    }
    
    public boolean getWithoutTypeParameters() {
        return this.options.getWithoutTypeParameters();
    }
    
    @Override
    public void setWithoutTypeParameters(final boolean <set-?>) {
        this.options.setWithoutTypeParameters(<set-?>);
    }
    
    private final class RenderDeclarationDescriptorVisitor implements DeclarationDescriptorVisitor<Unit, StringBuilder>
    {
        public void visitValueParameterDescriptor(@NotNull final ValueParameterDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            DescriptorRendererImpl.this.renderValueParameter(descriptor, true, builder, true);
        }
        
        public void visitPropertyDescriptor(@NotNull final PropertyDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            DescriptorRendererImpl.this.renderProperty(descriptor, builder);
        }
        
        public void visitPropertyGetterDescriptor(@NotNull final PropertyGetterDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            this.visitPropertyAccessorDescriptor(descriptor, builder, "getter");
        }
        
        public void visitPropertySetterDescriptor(@NotNull final PropertySetterDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            this.visitPropertyAccessorDescriptor(descriptor, builder, "setter");
        }
        
        private final void visitPropertyAccessorDescriptor(final PropertyAccessorDescriptor descriptor, final StringBuilder builder, final String kind) {
            switch (DescriptorRendererImpl$RenderDeclarationDescriptorVisitor$WhenMappings.$EnumSwitchMapping$0[DescriptorRendererImpl.this.getPropertyAccessorRenderingPolicy().ordinal()]) {
                case 1: {
                    DescriptorRendererImpl.this.renderAccessorModifiers(descriptor, builder);
                    builder.append(kind + " for ");
                    final DescriptorRendererImpl this$0 = DescriptorRendererImpl.this;
                    final PropertyDescriptor correspondingProperty = descriptor.getCorrespondingProperty();
                    Intrinsics.checkExpressionValueIsNotNull(correspondingProperty, "descriptor.correspondingProperty");
                    this$0.renderProperty(correspondingProperty, builder);
                    break;
                }
                case 2: {
                    this.visitFunctionDescriptor((FunctionDescriptor)descriptor, builder);
                    break;
                }
            }
        }
        
        public void visitFunctionDescriptor(@NotNull final FunctionDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            DescriptorRendererImpl.this.renderFunction(descriptor, builder);
        }
        
        public void visitReceiverParameterDescriptor(@NotNull final ReceiverParameterDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            builder.append(descriptor.getName());
        }
        
        public void visitConstructorDescriptor(@NotNull final ConstructorDescriptor constructorDescriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(constructorDescriptor, "constructorDescriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            DescriptorRendererImpl.this.renderConstructor(constructorDescriptor, builder);
        }
        
        public void visitTypeParameterDescriptor(@NotNull final TypeParameterDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            DescriptorRendererImpl.this.renderTypeParameter(descriptor, builder, true);
        }
        
        public void visitPackageFragmentDescriptor(@NotNull final PackageFragmentDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            DescriptorRendererImpl.this.renderPackageFragment(descriptor, builder);
        }
        
        public void visitPackageViewDescriptor(@NotNull final PackageViewDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            DescriptorRendererImpl.this.renderPackageView(descriptor, builder);
        }
        
        public void visitModuleDeclaration(@NotNull final ModuleDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            DescriptorRendererImpl.this.renderName(descriptor, builder, true);
        }
        
        public void visitClassDescriptor(@NotNull final ClassDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            DescriptorRendererImpl.this.renderClass(descriptor, builder);
        }
        
        public void visitTypeAliasDescriptor(@NotNull final TypeAliasDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            DescriptorRendererImpl.this.renderTypeAlias(descriptor, builder);
        }
        
        public RenderDeclarationDescriptorVisitor() {
        }
    }
}
