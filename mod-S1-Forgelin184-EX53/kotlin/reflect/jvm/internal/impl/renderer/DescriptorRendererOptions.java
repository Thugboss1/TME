// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

public interface DescriptorRendererOptions
{
    void setClassifierNamePolicy(@NotNull final ClassifierNamePolicy p0);
    
    void setWithDefinedIn(final boolean p0);
    
    void setModifiers(@NotNull final Set<? extends DescriptorRendererModifier> p0);
    
    void setStartFromName(final boolean p0);
    
    boolean getDebugMode();
    
    void setDebugMode(final boolean p0);
    
    void setVerbose(final boolean p0);
    
    boolean getEnhancedTypes();
    
    void setTextFormat(@NotNull final RenderingFormat p0);
    
    @NotNull
    Set<FqName> getExcludedTypeAnnotationClasses();
    
    void setExcludedTypeAnnotationClasses(@NotNull final Set<FqName> p0);
    
    @NotNull
    AnnotationArgumentsRenderingPolicy getAnnotationArgumentsRenderingPolicy();
    
    void setAnnotationArgumentsRenderingPolicy(@NotNull final AnnotationArgumentsRenderingPolicy p0);
    
    void setParameterNameRenderingPolicy(@NotNull final ParameterNameRenderingPolicy p0);
    
    void setWithoutTypeParameters(final boolean p0);
    
    void setReceiverAfterName(final boolean p0);
    
    void setRenderCompanionObjectName(final boolean p0);
    
    void setWithoutSuperTypes(final boolean p0);
    
    public static final class DefaultImpls
    {
        public static boolean getIncludeAnnotationArguments(final DescriptorRendererOptions $this) {
            return $this.getAnnotationArgumentsRenderingPolicy().getIncludeAnnotationArguments();
        }
        
        public static boolean getIncludeEmptyAnnotationArguments(final DescriptorRendererOptions $this) {
            return $this.getAnnotationArgumentsRenderingPolicy().getIncludeEmptyAnnotationArguments();
        }
    }
}
