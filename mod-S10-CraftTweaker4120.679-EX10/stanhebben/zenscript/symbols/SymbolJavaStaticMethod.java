// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import stanhebben.zenscript.expression.partial.PartialStaticMethod;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.natives.IJavaMethod;

public class SymbolJavaStaticMethod implements IZenSymbol
{
    private final IJavaMethod method;
    
    public SymbolJavaStaticMethod(final IJavaMethod method) {
        this.method = method;
    }
    
    @Override
    public IPartialExpression instance(final ZenPosition position) {
        return new PartialStaticMethod(position, this.method);
    }
    
    @Override
    public String toString() {
        return "SymbolJavaStaticMethod: " + this.method.toString();
    }
}
