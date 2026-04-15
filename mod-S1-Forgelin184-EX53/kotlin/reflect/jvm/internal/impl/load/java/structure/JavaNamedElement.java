// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface JavaNamedElement extends JavaElement
{
    @NotNull
    Name getName();
}
