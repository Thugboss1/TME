// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.NotNull;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public interface JavaClassifierType extends JavaAnnotationOwner, JavaType
{
    @Nullable
    JavaClassifier getClassifier();
    
    @NotNull
    List<JavaType> getTypeArguments();
    
    boolean isRaw();
    
    @NotNull
    String getClassifierQualifiedName();
    
    @NotNull
    String getPresentableText();
}
