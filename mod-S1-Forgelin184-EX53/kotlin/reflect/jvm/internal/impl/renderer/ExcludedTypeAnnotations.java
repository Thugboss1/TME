// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Set;

public final class ExcludedTypeAnnotations
{
    @NotNull
    private static final Set<FqName> internalAnnotationsForResolve;
    public static final ExcludedTypeAnnotations INSTANCE;
    
    @NotNull
    public final Set<FqName> getInternalAnnotationsForResolve() {
        return ExcludedTypeAnnotations.internalAnnotationsForResolve;
    }
    
    private ExcludedTypeAnnotations() {
    }
    
    static {
        INSTANCE = new ExcludedTypeAnnotations();
        internalAnnotationsForResolve = SetsKt__SetsKt.setOf(new FqName[] { new FqName("kotlin.internal.NoInfer"), new FqName("kotlin.internal.Exact") });
    }
}
