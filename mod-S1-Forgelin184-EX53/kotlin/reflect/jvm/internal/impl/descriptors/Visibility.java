// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import org.jetbrains.annotations.NotNull;

public abstract class Visibility
{
    @NotNull
    private final String name;
    private final boolean isPublicAPI;
    
    public abstract boolean isVisible(@Nullable final ReceiverValue p0, @NotNull final DeclarationDescriptorWithVisibility p1, @NotNull final DeclarationDescriptor p2);
    
    @Nullable
    protected Integer compareTo(@NotNull final Visibility visibility) {
        Intrinsics.checkParameterIsNotNull(visibility, "visibility");
        return Visibilities.compareLocal(this, visibility);
    }
    
    @NotNull
    public String getDisplayName() {
        return this.name;
    }
    
    @NotNull
    @Override
    public final String toString() {
        return this.getDisplayName();
    }
    
    @NotNull
    public Visibility normalize() {
        return this;
    }
    
    public final boolean isPublicAPI() {
        return this.isPublicAPI;
    }
    
    protected Visibility(@NotNull final String name, final boolean isPublicAPI) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        this.name = name;
        this.isPublicAPI = isPublicAPI;
    }
}
