// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface JavaValueParameter extends JavaAnnotationOwner
{
    @Nullable
    Name getName();
    
    @NotNull
    JavaType getType();
    
    boolean isVararg();
}
