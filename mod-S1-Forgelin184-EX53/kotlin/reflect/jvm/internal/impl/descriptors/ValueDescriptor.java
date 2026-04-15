// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface ValueDescriptor extends CallableDescriptor
{
    @NotNull
    KotlinType getType();
    
    @NotNull
    DeclarationDescriptor getContainingDeclaration();
}
