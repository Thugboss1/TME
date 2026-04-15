// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

public interface DeclarationDescriptorWithSource extends DeclarationDescriptor
{
    @NotNull
    SourceElement getSource();
}
