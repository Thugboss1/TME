// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;

final class CapturedTypeParameterDescriptor implements TypeParameterDescriptor
{
    private final TypeParameterDescriptor originalDescriptor;
    private final DeclarationDescriptor declarationDescriptor;
    private final int declaredTypeParametersCount;
    
    @Override
    public boolean isCapturedFromOuterDeclaration() {
        return true;
    }
    
    @NotNull
    @Override
    public TypeParameterDescriptor getOriginal() {
        final TypeParameterDescriptor original = this.originalDescriptor.getOriginal();
        Intrinsics.checkExpressionValueIsNotNull(original, "originalDescriptor.original");
        return original;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        return this.declarationDescriptor;
    }
    
    @Override
    public int getIndex() {
        return this.declaredTypeParametersCount + this.originalDescriptor.getIndex();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.originalDescriptor + "[inner-copy]";
    }
    
    public CapturedTypeParameterDescriptor(@NotNull final TypeParameterDescriptor originalDescriptor, @NotNull final DeclarationDescriptor declarationDescriptor, final int declaredTypeParametersCount) {
        Intrinsics.checkParameterIsNotNull(originalDescriptor, "originalDescriptor");
        Intrinsics.checkParameterIsNotNull(declarationDescriptor, "declarationDescriptor");
        this.originalDescriptor = originalDescriptor;
        this.declarationDescriptor = declarationDescriptor;
        this.declaredTypeParametersCount = declaredTypeParametersCount;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return this.originalDescriptor.getAnnotations();
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return this.originalDescriptor.accept(visitor, data);
    }
    
    @NotNull
    @Override
    public SimpleType getDefaultType() {
        return this.originalDescriptor.getDefaultType();
    }
    
    @NotNull
    @Override
    public Name getName() {
        return this.originalDescriptor.getName();
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        return this.originalDescriptor.getSource();
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        return this.originalDescriptor.getTypeConstructor();
    }
    
    @NotNull
    @Override
    public List<KotlinType> getUpperBounds() {
        return this.originalDescriptor.getUpperBounds();
    }
    
    @NotNull
    @Override
    public Variance getVariance() {
        return this.originalDescriptor.getVariance();
    }
    
    @Override
    public boolean isReified() {
        return this.originalDescriptor.isReified();
    }
}
