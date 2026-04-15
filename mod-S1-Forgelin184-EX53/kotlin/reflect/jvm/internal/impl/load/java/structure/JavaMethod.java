// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public interface JavaMethod extends JavaMember, JavaTypeParameterListOwner
{
    @NotNull
    List<JavaValueParameter> getValueParameters();
    
    @NotNull
    JavaType getReturnType();
    
    @Nullable
    JavaAnnotationArgument getAnnotationParameterDefaultValue();
    
    boolean getHasAnnotationParameterDefaultValue();
    
    public static final class DefaultImpls
    {
        public static boolean getHasAnnotationParameterDefaultValue(final JavaMethod $this) {
            return $this.getAnnotationParameterDefaultValue() != null;
        }
    }
}
