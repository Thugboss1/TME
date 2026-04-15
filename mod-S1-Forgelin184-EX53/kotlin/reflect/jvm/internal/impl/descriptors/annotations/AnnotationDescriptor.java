// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface AnnotationDescriptor
{
    @NotNull
    KotlinType getType();
    
    @Nullable
    FqName getFqName();
    
    @NotNull
    Map<Name, ConstantValue<?>> getAllValueArguments();
    
    @NotNull
    SourceElement getSource();
    
    public static final class DefaultImpls
    {
        @Nullable
        public static FqName getFqName(final AnnotationDescriptor $this) {
            final ClassDescriptor annotationClass = DescriptorUtilsKt.getAnnotationClass($this);
            if (annotationClass != null) {
                final ClassDescriptor classDescriptor = annotationClass;
                final DeclarationDescriptor p1 = classDescriptor;
                final int n = 0;
                final ClassDescriptor classDescriptor2 = ErrorUtils.isError(p1) ? null : classDescriptor;
                if (classDescriptor2 != null) {
                    return DescriptorUtilsKt.fqNameOrNull(classDescriptor2);
                }
            }
            return null;
        }
    }
}
