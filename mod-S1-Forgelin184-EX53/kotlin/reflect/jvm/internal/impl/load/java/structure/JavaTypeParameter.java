// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.NotNull;
import java.util.Collection;

public interface JavaTypeParameter extends JavaClassifier
{
    @NotNull
    Collection<JavaClassifierType> getUpperBounds();
}
