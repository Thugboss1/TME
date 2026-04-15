// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.compiler;

import stanhebben.zenscript.type.ZenType;
import java.lang.reflect.Type;

public interface ITypeRegistry
{
    ZenType getType(final Type p0);
}
