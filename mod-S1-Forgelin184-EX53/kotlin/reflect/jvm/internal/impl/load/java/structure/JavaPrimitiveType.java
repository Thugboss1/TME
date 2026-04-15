// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;

public interface JavaPrimitiveType extends JavaType
{
    @Nullable
    PrimitiveType getType();
}
