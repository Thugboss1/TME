// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;

public interface JavaAnnotation extends JavaElement
{
    @NotNull
    Collection<JavaAnnotationArgument> getArguments();
    
    @Nullable
    ClassId getClassId();
    
    boolean isIdeExternalAnnotation();
    
    @Nullable
    JavaClass resolve();
    
    public static final class DefaultImpls
    {
        public static boolean isIdeExternalAnnotation(final JavaAnnotation $this) {
            return false;
        }
    }
}
