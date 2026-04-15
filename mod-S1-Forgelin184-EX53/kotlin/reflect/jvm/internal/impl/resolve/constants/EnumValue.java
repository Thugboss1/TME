// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.TuplesKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.Pair;

public final class EnumValue extends ConstantValue<Pair<? extends ClassId, ? extends Name>>
{
    @NotNull
    private final ClassId enumClassId;
    @NotNull
    private final Name enumEntryName;
    
    @NotNull
    @Override
    public KotlinType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        final ClassDescriptor classAcrossModuleDependencies = FindClassInModuleKt.findClassAcrossModuleDependencies(module, this.enumClassId);
        if (classAcrossModuleDependencies != null) {
            final ClassDescriptor classDescriptor = classAcrossModuleDependencies;
            final DeclarationDescriptor p1 = classDescriptor;
            final int n = 0;
            final ClassDescriptor classDescriptor2 = DescriptorUtils.isEnumClass(p1) ? classDescriptor : null;
            if (classDescriptor2 != null) {
                final SimpleType defaultType = classDescriptor2.getDefaultType();
                if (defaultType != null) {
                    return defaultType;
                }
            }
        }
        final SimpleType errorType = ErrorUtils.createErrorType("Containing class for error-class based enum entry " + this.enumClassId + '.' + this.enumEntryName);
        Intrinsics.checkExpressionValueIsNotNull(errorType, "ErrorUtils.createErrorTy\u2026mClassId.$enumEntryName\")");
        return errorType;
    }
    
    @NotNull
    @Override
    public String toString() {
        return new StringBuilder().append(this.enumClassId.getShortClassName()).append('.').append(this.enumEntryName).toString();
    }
    
    @NotNull
    public final Name getEnumEntryName() {
        return this.enumEntryName;
    }
    
    public EnumValue(@NotNull final ClassId enumClassId, @NotNull final Name enumEntryName) {
        Intrinsics.checkParameterIsNotNull(enumClassId, "enumClassId");
        Intrinsics.checkParameterIsNotNull(enumEntryName, "enumEntryName");
        super(TuplesKt.to(enumClassId, enumEntryName));
        this.enumClassId = enumClassId;
        this.enumEntryName = enumEntryName;
    }
}
