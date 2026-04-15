// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.sources;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;

public interface JavaSourceElement extends SourceElement
{
    @NotNull
    JavaElement getJavaElement();
}
