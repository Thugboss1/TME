// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

public class JavaAnnotationDescriptor implements AnnotationDescriptor, PossiblyExternalAnnotationDescriptor
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @NotNull
    private final SourceElement source;
    @NotNull
    private final NotNullLazyValue type$delegate;
    @Nullable
    private final JavaAnnotationArgument firstArgument;
    private final boolean isIdeExternalAnnotation;
    @NotNull
    private final FqName fqName;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")) };
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        return this.source;
    }
    
    @NotNull
    @Override
    public SimpleType getType() {
        return StorageKt.getValue((NotNullLazyValue<? extends SimpleType>)this.type$delegate, (Object)this, (KProperty<?>)JavaAnnotationDescriptor.$$delegatedProperties[0]);
    }
    
    @Nullable
    protected final JavaAnnotationArgument getFirstArgument() {
        return this.firstArgument;
    }
    
    @NotNull
    @Override
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        return MapsKt__MapsKt.emptyMap();
    }
    
    @Override
    public boolean isIdeExternalAnnotation() {
        return this.isIdeExternalAnnotation;
    }
    
    @NotNull
    @Override
    public FqName getFqName() {
        return this.fqName;
    }
    
    public JavaAnnotationDescriptor(@NotNull final LazyJavaResolverContext c, @Nullable final JavaAnnotation annotation, @NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        this.fqName = fqName;
        JavaAnnotationDescriptor javaAnnotationDescriptor = this;
        SourceElement no_SOURCE = null;
        Label_0087: {
            if (annotation != null) {
                final JavaAnnotation it = annotation;
                final int n = 0;
                final JavaSourceElement source = c.getComponents().getSourceElementFactory().source(it);
                javaAnnotationDescriptor = this;
                final JavaSourceElement javaSourceElement = source;
                if (javaSourceElement != null) {
                    no_SOURCE = javaSourceElement;
                    break Label_0087;
                }
            }
            Intrinsics.checkExpressionValueIsNotNull(no_SOURCE = SourceElement.NO_SOURCE, "SourceElement.NO_SOURCE");
        }
        javaAnnotationDescriptor.source = no_SOURCE;
        this.type$delegate = c.getStorageManager().createLazyValue((Function0<?>)new JavaAnnotationDescriptor$type.JavaAnnotationDescriptor$type$2(this, c));
        JavaAnnotationArgument firstArgument = null;
        Label_0144: {
            if (annotation != null) {
                final Collection<JavaAnnotationArgument> arguments = annotation.getArguments();
                if (arguments != null) {
                    firstArgument = CollectionsKt___CollectionsKt.firstOrNull((Iterable<? extends JavaAnnotationArgument>)arguments);
                    break Label_0144;
                }
            }
            firstArgument = null;
        }
        this.firstArgument = firstArgument;
        boolean isIdeExternalAnnotation = false;
        Label_0168: {
            if (annotation != null) {
                if (annotation.isIdeExternalAnnotation()) {
                    isIdeExternalAnnotation = true;
                    break Label_0168;
                }
            }
            isIdeExternalAnnotation = false;
        }
        this.isIdeExternalAnnotation = isIdeExternalAnnotation;
    }
}
