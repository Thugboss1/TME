// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;
import java.util.Collection;

public interface CallableMemberDescriptor extends CallableDescriptor, MemberDescriptor
{
    @NotNull
    Collection<? extends CallableMemberDescriptor> getOverriddenDescriptors();
    
    @NotNull
    CallableMemberDescriptor getOriginal();
    
    void setOverriddenDescriptors(@NotNull final Collection<? extends CallableMemberDescriptor> p0);
    
    @NotNull
    Kind getKind();
    
    @NotNull
    CallableMemberDescriptor copy(final DeclarationDescriptor p0, final Modality p1, final Visibility p2, final Kind p3, final boolean p4);
    
    public enum Kind
    {
        DECLARATION, 
        FAKE_OVERRIDE, 
        DELEGATION, 
        SYNTHESIZED;
        
        public boolean isReal() {
            return this != Kind.FAKE_OVERRIDE;
        }
    }
}
