// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public interface PackagePartProvider
{
    @NotNull
    List<String> findPackageParts(@NotNull final String p0);
    
    public static final class Empty implements PackagePartProvider
    {
        public static final Empty INSTANCE;
        
        @NotNull
        @Override
        public List<String> findPackageParts(@NotNull final String packageFqName) {
            Intrinsics.checkParameterIsNotNull(packageFqName, "packageFqName");
            return CollectionsKt__CollectionsKt.emptyList();
        }
        
        private Empty() {
        }
        
        static {
            INSTANCE = new Empty();
        }
    }
}
