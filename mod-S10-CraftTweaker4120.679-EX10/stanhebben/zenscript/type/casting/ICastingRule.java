// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public interface ICastingRule
{
    void compile(final IEnvironmentMethod p0);
    
    ZenType getInputType();
    
    ZenType getResultingType();
}
