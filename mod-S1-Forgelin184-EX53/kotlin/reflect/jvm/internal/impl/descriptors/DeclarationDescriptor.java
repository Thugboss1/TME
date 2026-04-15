// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;

public interface DeclarationDescriptor extends Named, Annotated
{
    @NotNull
    DeclarationDescriptor getOriginal();
    
    @Nullable
    DeclarationDescriptor getContainingDeclaration();
    
     <R, D> R accept(final DeclarationDescriptorVisitor<R, D> p0, final D p1);
}
