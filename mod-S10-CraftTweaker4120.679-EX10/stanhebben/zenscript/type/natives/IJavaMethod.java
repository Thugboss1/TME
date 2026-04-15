// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.natives;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;

public interface IJavaMethod
{
    boolean isStatic();
    
    boolean accepts(final int p0);
    
    boolean accepts(final IEnvironmentGlobal p0, final Expression... p1);
    
    int getPriority(final IEnvironmentGlobal p0, final Expression... p1);
    
    void invokeVirtual(final MethodOutput p0);
    
    void invokeStatic(final MethodOutput p0);
    
    ZenType[] getParameterTypes();
    
    ZenType getReturnType();
    
    boolean isVarargs();
    
    String getErrorDescription();
}
