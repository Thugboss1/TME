// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

public interface ModuleVisibilityHelper
{
    boolean isInFriendModule(@NotNull final DeclarationDescriptor p0, @NotNull final DeclarationDescriptor p1);
    
    public static final class EMPTY implements ModuleVisibilityHelper
    {
        public static final EMPTY INSTANCE;
        
        @Override
        public boolean isInFriendModule(@NotNull final DeclarationDescriptor what, @NotNull final DeclarationDescriptor from) {
            Intrinsics.checkParameterIsNotNull(what, "what");
            Intrinsics.checkParameterIsNotNull(from, "from");
            return true;
        }
        
        private EMPTY() {
        }
        
        static {
            INSTANCE = new EMPTY();
        }
    }
}
