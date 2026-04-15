// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

public interface MemberDescriptor extends DeclarationDescriptorNonRoot, DeclarationDescriptorWithVisibility
{
    @NotNull
    Modality getModality();
    
    @NotNull
    Visibility getVisibility();
    
    boolean isExpect();
    
    boolean isActual();
    
    boolean isExternal();
}
