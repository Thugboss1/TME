// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.functions.Function1;
import java.util.Set;
import kotlin.properties.Delegates;
import java.lang.reflect.Field;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.properties.ObservableProperty;
import kotlin.jvm.internal.Intrinsics;
import kotlin._Assertions;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

public final class DescriptorRendererOptionsImpl implements DescriptorRendererOptions
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private boolean isLocked;
    @NotNull
    private final ReadWriteProperty classifierNamePolicy$delegate;
    @NotNull
    private final ReadWriteProperty withDefinedIn$delegate;
    @NotNull
    private final ReadWriteProperty withSourceFileForTopLevel$delegate;
    @NotNull
    private final ReadWriteProperty modifiers$delegate;
    @NotNull
    private final ReadWriteProperty startFromName$delegate;
    @NotNull
    private final ReadWriteProperty startFromDeclarationKeyword$delegate;
    @NotNull
    private final ReadWriteProperty debugMode$delegate;
    @NotNull
    private final ReadWriteProperty classWithPrimaryConstructor$delegate;
    @NotNull
    private final ReadWriteProperty verbose$delegate;
    @NotNull
    private final ReadWriteProperty unitReturnType$delegate;
    @NotNull
    private final ReadWriteProperty withoutReturnType$delegate;
    @NotNull
    private final ReadWriteProperty enhancedTypes$delegate;
    @NotNull
    private final ReadWriteProperty normalizedVisibilities$delegate;
    @NotNull
    private final ReadWriteProperty renderDefaultVisibility$delegate;
    @NotNull
    private final ReadWriteProperty renderDefaultModality$delegate;
    @NotNull
    private final ReadWriteProperty renderConstructorDelegation$delegate;
    @NotNull
    private final ReadWriteProperty renderPrimaryConstructorParametersAsProperties$delegate;
    @NotNull
    private final ReadWriteProperty actualPropertiesInPrimaryConstructor$delegate;
    @NotNull
    private final ReadWriteProperty uninferredTypeParameterAsName$delegate;
    @NotNull
    private final ReadWriteProperty includePropertyConstant$delegate;
    @NotNull
    private final ReadWriteProperty withoutTypeParameters$delegate;
    @NotNull
    private final ReadWriteProperty withoutSuperTypes$delegate;
    @NotNull
    private final ReadWriteProperty typeNormalizer$delegate;
    @Nullable
    private final ReadWriteProperty defaultParameterValueRenderer$delegate;
    @NotNull
    private final ReadWriteProperty secondaryConstructorsAsPrimary$delegate;
    @NotNull
    private final ReadWriteProperty overrideRenderingPolicy$delegate;
    @NotNull
    private final ReadWriteProperty valueParametersHandler$delegate;
    @NotNull
    private final ReadWriteProperty textFormat$delegate;
    @NotNull
    private final ReadWriteProperty parameterNameRenderingPolicy$delegate;
    @NotNull
    private final ReadWriteProperty receiverAfterName$delegate;
    @NotNull
    private final ReadWriteProperty renderCompanionObjectName$delegate;
    @NotNull
    private final ReadWriteProperty propertyAccessorRenderingPolicy$delegate;
    @NotNull
    private final ReadWriteProperty renderDefaultAnnotationArguments$delegate;
    @NotNull
    private final ReadWriteProperty eachAnnotationOnNewLine$delegate;
    @NotNull
    private final ReadWriteProperty excludedAnnotationClasses$delegate;
    @NotNull
    private final ReadWriteProperty excludedTypeAnnotationClasses$delegate;
    @Nullable
    private final ReadWriteProperty annotationFilter$delegate;
    @NotNull
    private final ReadWriteProperty annotationArgumentsRenderingPolicy$delegate;
    @NotNull
    private final ReadWriteProperty alwaysRenderModifiers$delegate;
    @NotNull
    private final ReadWriteProperty renderConstructorKeyword$delegate;
    @NotNull
    private final ReadWriteProperty renderUnabbreviatedType$delegate;
    @NotNull
    private final ReadWriteProperty renderTypeExpansions$delegate;
    @NotNull
    private final ReadWriteProperty includeAdditionalModifiers$delegate;
    @NotNull
    private final ReadWriteProperty parameterNamesInFunctionalTypes$delegate;
    @NotNull
    private final ReadWriteProperty renderFunctionContracts$delegate;
    @NotNull
    private final ReadWriteProperty presentableUnresolvedTypes$delegate;
    @NotNull
    private final ReadWriteProperty boldOnlyForNamesInHtml$delegate;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withDefinedIn", "getWithDefinedIn()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "modifiers", "getModifiers()Ljava/util/Set;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "startFromName", "getStartFromName()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "debugMode", "getDebugMode()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "verbose", "getVerbose()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "unitReturnType", "getUnitReturnType()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withoutReturnType", "getWithoutReturnType()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "enhancedTypes", "getEnhancedTypes()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderDefaultModality", "getRenderDefaultModality()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "receiverAfterName", "getReceiverAfterName()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")) };
    }
    
    public final boolean isLocked() {
        return this.isLocked;
    }
    
    public final void lock() {
        final boolean b = !this.isLocked;
        if (_Assertions.ENABLED && !b) {
            throw new AssertionError((Object)"Assertion failed");
        }
        this.isLocked = true;
    }
    
    @NotNull
    public final DescriptorRendererOptionsImpl copy() {
        final DescriptorRendererOptionsImpl copy = new DescriptorRendererOptionsImpl();
        for (final Field value2 : this.getClass().getDeclaredFields()) {
            final Field field = value2;
            Intrinsics.checkExpressionValueIsNotNull(value2, "field");
            if ((value2.getModifiers() & 0x8) == 0x0) {
                field.setAccessible(true);
                Object value3;
                if (!((value3 = field.get(this)) instanceof ObservableProperty)) {
                    value3 = null;
                }
                final ObservableProperty observableProperty = (ObservableProperty)value3;
                if (observableProperty != null) {
                    final ObservableProperty property = observableProperty;
                    final String name = field.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "field.name");
                    final boolean b = !StringsKt__StringsJVMKt.startsWith$default(name, "is", false, 2, null);
                    if (_Assertions.ENABLED && !b) {
                        final int n = 0;
                        throw new AssertionError((Object)"Fields named is* are not supported here yet");
                    }
                    final ObservableProperty observableProperty2 = property;
                    final KDeclarationContainer owner = Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class);
                    final String name2 = field.getName();
                    final StringBuilder append = new StringBuilder().append("get");
                    final String name3 = field.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name3, "field.name");
                    final Object value = observableProperty2.getValue(this, new PropertyReference1Impl(owner, name2, append.append(StringsKt__StringsJVMKt.capitalize(name3)).toString()));
                    field.set(copy, copy.property(value));
                }
            }
        }
        return copy;
    }
    
    private final <T> ReadWriteProperty<DescriptorRendererOptionsImpl, T> property(final T initialValue) {
        final Delegates this_$iv = Delegates.INSTANCE;
        final int $i$f$vetoable = 0;
        return (ReadWriteProperty<DescriptorRendererOptionsImpl, T>)new ObservableProperty<T>(initialValue, initialValue, this) {
            @Override
            protected boolean beforeChange(@NotNull final KProperty<?> property, final T oldValue, final T newValue) {
                Intrinsics.checkParameterIsNotNull(property, "property");
                final KProperty $noName_0 = property;
                final int n = 0;
                if (this.this$0.isLocked()) {
                    throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
                }
                return true;
            }
        };
    }
    
    @NotNull
    public ClassifierNamePolicy getClassifierNamePolicy() {
        return this.classifierNamePolicy$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[0]);
    }
    
    @Override
    public void setClassifierNamePolicy(@NotNull final ClassifierNamePolicy <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.classifierNamePolicy$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[0], <set-?>);
    }
    
    public boolean getWithDefinedIn() {
        return this.withDefinedIn$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[1]);
    }
    
    @Override
    public void setWithDefinedIn(final boolean <set-?>) {
        this.withDefinedIn$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[1], <set-?>);
    }
    
    public boolean getWithSourceFileForTopLevel() {
        return this.withSourceFileForTopLevel$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[2]);
    }
    
    @NotNull
    public Set<DescriptorRendererModifier> getModifiers() {
        return this.modifiers$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[3]);
    }
    
    @Override
    public void setModifiers(@NotNull final Set<? extends DescriptorRendererModifier> <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.modifiers$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[3], <set-?>);
    }
    
    public boolean getStartFromName() {
        return this.startFromName$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[4]);
    }
    
    @Override
    public void setStartFromName(final boolean <set-?>) {
        this.startFromName$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[4], <set-?>);
    }
    
    public boolean getStartFromDeclarationKeyword() {
        return this.startFromDeclarationKeyword$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[5]);
    }
    
    @Override
    public boolean getDebugMode() {
        return this.debugMode$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[6]);
    }
    
    @Override
    public void setDebugMode(final boolean <set-?>) {
        this.debugMode$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[6], <set-?>);
    }
    
    public boolean getClassWithPrimaryConstructor() {
        return this.classWithPrimaryConstructor$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[7]);
    }
    
    public boolean getVerbose() {
        return this.verbose$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[8]);
    }
    
    @Override
    public void setVerbose(final boolean <set-?>) {
        this.verbose$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[8], <set-?>);
    }
    
    public boolean getUnitReturnType() {
        return this.unitReturnType$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[9]);
    }
    
    public boolean getWithoutReturnType() {
        return this.withoutReturnType$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[10]);
    }
    
    @Override
    public boolean getEnhancedTypes() {
        return this.enhancedTypes$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[11]);
    }
    
    public boolean getNormalizedVisibilities() {
        return this.normalizedVisibilities$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[12]);
    }
    
    public boolean getRenderDefaultVisibility() {
        return this.renderDefaultVisibility$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[13]);
    }
    
    public boolean getRenderDefaultModality() {
        return this.renderDefaultModality$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[14]);
    }
    
    public boolean getRenderConstructorDelegation() {
        return this.renderConstructorDelegation$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[15]);
    }
    
    public boolean getRenderPrimaryConstructorParametersAsProperties() {
        return this.renderPrimaryConstructorParametersAsProperties$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[16]);
    }
    
    public boolean getActualPropertiesInPrimaryConstructor() {
        return this.actualPropertiesInPrimaryConstructor$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[17]);
    }
    
    public boolean getUninferredTypeParameterAsName() {
        return this.uninferredTypeParameterAsName$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[18]);
    }
    
    public boolean getIncludePropertyConstant() {
        return this.includePropertyConstant$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[19]);
    }
    
    public boolean getWithoutTypeParameters() {
        return this.withoutTypeParameters$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[20]);
    }
    
    @Override
    public void setWithoutTypeParameters(final boolean <set-?>) {
        this.withoutTypeParameters$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[20], <set-?>);
    }
    
    public boolean getWithoutSuperTypes() {
        return this.withoutSuperTypes$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[21]);
    }
    
    @Override
    public void setWithoutSuperTypes(final boolean <set-?>) {
        this.withoutSuperTypes$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[21], <set-?>);
    }
    
    @NotNull
    public Function1<KotlinType, KotlinType> getTypeNormalizer() {
        return this.typeNormalizer$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[22]);
    }
    
    @Nullable
    public Function1<ValueParameterDescriptor, String> getDefaultParameterValueRenderer() {
        return this.defaultParameterValueRenderer$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[23]);
    }
    
    public boolean getSecondaryConstructorsAsPrimary() {
        return this.secondaryConstructorsAsPrimary$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[24]);
    }
    
    @NotNull
    public OverrideRenderingPolicy getOverrideRenderingPolicy() {
        return this.overrideRenderingPolicy$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[25]);
    }
    
    @NotNull
    public DescriptorRenderer.ValueParametersHandler getValueParametersHandler() {
        return this.valueParametersHandler$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[26]);
    }
    
    @NotNull
    public RenderingFormat getTextFormat() {
        return this.textFormat$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[27]);
    }
    
    @Override
    public void setTextFormat(@NotNull final RenderingFormat <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.textFormat$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[27], <set-?>);
    }
    
    @NotNull
    public ParameterNameRenderingPolicy getParameterNameRenderingPolicy() {
        return this.parameterNameRenderingPolicy$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[28]);
    }
    
    @Override
    public void setParameterNameRenderingPolicy(@NotNull final ParameterNameRenderingPolicy <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.parameterNameRenderingPolicy$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[28], <set-?>);
    }
    
    public boolean getReceiverAfterName() {
        return this.receiverAfterName$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[29]);
    }
    
    @Override
    public void setReceiverAfterName(final boolean <set-?>) {
        this.receiverAfterName$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[29], <set-?>);
    }
    
    public boolean getRenderCompanionObjectName() {
        return this.renderCompanionObjectName$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[30]);
    }
    
    @Override
    public void setRenderCompanionObjectName(final boolean <set-?>) {
        this.renderCompanionObjectName$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[30], <set-?>);
    }
    
    @NotNull
    public PropertyAccessorRenderingPolicy getPropertyAccessorRenderingPolicy() {
        return this.propertyAccessorRenderingPolicy$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[31]);
    }
    
    public boolean getRenderDefaultAnnotationArguments() {
        return this.renderDefaultAnnotationArguments$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[32]);
    }
    
    public boolean getEachAnnotationOnNewLine() {
        return this.eachAnnotationOnNewLine$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[33]);
    }
    
    @NotNull
    public Set<FqName> getExcludedAnnotationClasses() {
        return this.excludedAnnotationClasses$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[34]);
    }
    
    @NotNull
    @Override
    public Set<FqName> getExcludedTypeAnnotationClasses() {
        return this.excludedTypeAnnotationClasses$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[35]);
    }
    
    @Override
    public void setExcludedTypeAnnotationClasses(@NotNull final Set<FqName> <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.excludedTypeAnnotationClasses$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[35], <set-?>);
    }
    
    @Nullable
    public Function1<AnnotationDescriptor, Boolean> getAnnotationFilter() {
        return this.annotationFilter$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[36]);
    }
    
    @NotNull
    @Override
    public AnnotationArgumentsRenderingPolicy getAnnotationArgumentsRenderingPolicy() {
        return this.annotationArgumentsRenderingPolicy$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[37]);
    }
    
    @Override
    public void setAnnotationArgumentsRenderingPolicy(@NotNull final AnnotationArgumentsRenderingPolicy <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.annotationArgumentsRenderingPolicy$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[37], <set-?>);
    }
    
    public boolean getAlwaysRenderModifiers() {
        return this.alwaysRenderModifiers$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[38]);
    }
    
    public boolean getRenderConstructorKeyword() {
        return this.renderConstructorKeyword$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[39]);
    }
    
    public boolean getRenderUnabbreviatedType() {
        return this.renderUnabbreviatedType$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[40]);
    }
    
    public boolean getRenderTypeExpansions() {
        return this.renderTypeExpansions$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[41]);
    }
    
    public boolean getIncludeAdditionalModifiers() {
        return this.includeAdditionalModifiers$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[42]);
    }
    
    public boolean getParameterNamesInFunctionalTypes() {
        return this.parameterNamesInFunctionalTypes$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[43]);
    }
    
    public boolean getPresentableUnresolvedTypes() {
        return this.presentableUnresolvedTypes$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[45]);
    }
    
    public boolean getBoldOnlyForNamesInHtml() {
        return this.boldOnlyForNamesInHtml$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[46]);
    }
    
    public DescriptorRendererOptionsImpl() {
        this.classifierNamePolicy$delegate = this.property(ClassifierNamePolicy.SOURCE_CODE_QUALIFIED.INSTANCE);
        this.withDefinedIn$delegate = this.property(true);
        this.withSourceFileForTopLevel$delegate = this.property(true);
        this.modifiers$delegate = this.property(DescriptorRendererModifier.DEFAULTS);
        this.startFromName$delegate = this.property(false);
        this.startFromDeclarationKeyword$delegate = this.property(false);
        this.debugMode$delegate = this.property(false);
        this.classWithPrimaryConstructor$delegate = this.property(false);
        this.verbose$delegate = this.property(false);
        this.unitReturnType$delegate = this.property(true);
        this.withoutReturnType$delegate = this.property(false);
        this.enhancedTypes$delegate = this.property(false);
        this.normalizedVisibilities$delegate = this.property(false);
        this.renderDefaultVisibility$delegate = this.property(true);
        this.renderDefaultModality$delegate = this.property(true);
        this.renderConstructorDelegation$delegate = this.property(false);
        this.renderPrimaryConstructorParametersAsProperties$delegate = this.property(false);
        this.actualPropertiesInPrimaryConstructor$delegate = this.property(false);
        this.uninferredTypeParameterAsName$delegate = this.property(false);
        this.includePropertyConstant$delegate = this.property(false);
        this.withoutTypeParameters$delegate = this.property(false);
        this.withoutSuperTypes$delegate = this.property(false);
        this.typeNormalizer$delegate = this.property(DescriptorRendererOptionsImpl$typeNormalizer.DescriptorRendererOptionsImpl$typeNormalizer$2.INSTANCE);
        this.defaultParameterValueRenderer$delegate = this.property(DescriptorRendererOptionsImpl$defaultParameterValueRenderer.DescriptorRendererOptionsImpl$defaultParameterValueRenderer$2.INSTANCE);
        this.secondaryConstructorsAsPrimary$delegate = this.property(true);
        this.overrideRenderingPolicy$delegate = this.property(OverrideRenderingPolicy.RENDER_OPEN);
        this.valueParametersHandler$delegate = this.property(DescriptorRenderer.ValueParametersHandler.DEFAULT.INSTANCE);
        this.textFormat$delegate = this.property(RenderingFormat.PLAIN);
        this.parameterNameRenderingPolicy$delegate = this.property(ParameterNameRenderingPolicy.ALL);
        this.receiverAfterName$delegate = this.property(false);
        this.renderCompanionObjectName$delegate = this.property(false);
        this.propertyAccessorRenderingPolicy$delegate = this.property(PropertyAccessorRenderingPolicy.DEBUG);
        this.renderDefaultAnnotationArguments$delegate = this.property(false);
        this.eachAnnotationOnNewLine$delegate = this.property(false);
        this.excludedAnnotationClasses$delegate = this.property(SetsKt__SetsKt.emptySet());
        this.excludedTypeAnnotationClasses$delegate = this.property(ExcludedTypeAnnotations.INSTANCE.getInternalAnnotationsForResolve());
        this.annotationFilter$delegate = this.property((Object)null);
        this.annotationArgumentsRenderingPolicy$delegate = this.property(AnnotationArgumentsRenderingPolicy.NO_ARGUMENTS);
        this.alwaysRenderModifiers$delegate = this.property(false);
        this.renderConstructorKeyword$delegate = this.property(true);
        this.renderUnabbreviatedType$delegate = this.property(true);
        this.renderTypeExpansions$delegate = this.property(false);
        this.includeAdditionalModifiers$delegate = this.property(true);
        this.parameterNamesInFunctionalTypes$delegate = this.property(true);
        this.renderFunctionContracts$delegate = this.property(false);
        this.presentableUnresolvedTypes$delegate = this.property(false);
        this.boldOnlyForNamesInHtml$delegate = this.property(false);
    }
    
    public boolean getIncludeAnnotationArguments() {
        return DefaultImpls.getIncludeAnnotationArguments(this);
    }
    
    public boolean getIncludeEmptyAnnotationArguments() {
        return DefaultImpls.getIncludeEmptyAnnotationArguments(this);
    }
}
