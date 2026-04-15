// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.incremental.components;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public interface LookupTracker
{
    boolean getRequiresPosition();
    
    void record(@NotNull final String p0, @NotNull final Position p1, @NotNull final String p2, @NotNull final ScopeKind p3, @NotNull final String p4);
    
    public static final class DO_NOTHING implements LookupTracker
    {
        public static final DO_NOTHING INSTANCE;
        
        @Override
        public boolean getRequiresPosition() {
            return false;
        }
        
        @Override
        public void record(@NotNull final String filePath, @NotNull final Position position, @NotNull final String scopeFqName, @NotNull final ScopeKind scopeKind, @NotNull final String name) {
            Intrinsics.checkParameterIsNotNull(filePath, "filePath");
            Intrinsics.checkParameterIsNotNull(position, "position");
            Intrinsics.checkParameterIsNotNull(scopeFqName, "scopeFqName");
            Intrinsics.checkParameterIsNotNull(scopeKind, "scopeKind");
            Intrinsics.checkParameterIsNotNull(name, "name");
        }
        
        private DO_NOTHING() {
        }
        
        static {
            INSTANCE = new DO_NOTHING();
        }
    }
}
