// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class AnnotationDescriptorImpl implements AnnotationDescriptor
{
    private final KotlinType annotationType;
    private final Map<Name, ConstantValue<?>> valueArguments;
    private final SourceElement source;
    
    public AnnotationDescriptorImpl(@NotNull final KotlinType annotationType, @NotNull final Map<Name, ConstantValue<?>> valueArguments, @NotNull final SourceElement source) {
        if (annotationType == null) {
            $$$reportNull$$$0(0);
        }
        if (valueArguments == null) {
            $$$reportNull$$$0(1);
        }
        if (source == null) {
            $$$reportNull$$$0(2);
        }
        this.annotationType = annotationType;
        this.valueArguments = valueArguments;
        this.source = source;
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        final KotlinType annotationType = this.annotationType;
        if (annotationType == null) {
            $$$reportNull$$$0(3);
        }
        return annotationType;
    }
    
    @Nullable
    @Override
    public FqName getFqName() {
        return DefaultImpls.getFqName(this);
    }
    
    @NotNull
    @Override
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        final Map<Name, ConstantValue<?>> valueArguments = this.valueArguments;
        if (valueArguments == null) {
            $$$reportNull$$$0(4);
        }
        return valueArguments;
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement source = this.source;
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        return source;
    }
    
    @Override
    public String toString() {
        return DescriptorRenderer.FQ_NAMES_IN_TYPES.renderAnnotation(this, null);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 3,  4,  5 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "annotationType";
                break;
            }
            case 1: {
                array[0] = "valueArguments";
                break;
            }
            case 2: {
                array[0] = "source";
                break;
            }
            case 3:
            case 4:
            case 5: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
                break;
            }
            case 3: {
                array[1] = "getType";
                break;
            }
            case 4: {
                array[1] = "getAllValueArguments";
                break;
            }
            case 5: {
                array[1] = "getSource";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 3:
            case 4:
            case 5: {
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 3,  4,  5 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 3,  4,  5 -> new IllegalStateException(format);
        };
    }
}
