// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import stanhebben.zenscript.expression.partial.PartialStaticGetter;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.natives.IJavaMethod;

public class SymbolJavaStaticGetter implements IZenSymbol
{
    private final IJavaMethod method;
    
    public SymbolJavaStaticGetter(final IJavaMethod method) {
        this.method = method;
    }
    
    @Override
    public IPartialExpression instance(final ZenPosition position) {
        return new PartialStaticGetter(position, this.method);
    }
}
