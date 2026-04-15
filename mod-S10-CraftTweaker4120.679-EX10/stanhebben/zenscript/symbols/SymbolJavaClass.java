// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import stanhebben.zenscript.expression.partial.PartialJavaClass;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import java.lang.reflect.Type;

public class SymbolJavaClass implements IZenSymbol
{
    private final Type cls;
    
    public SymbolJavaClass(final Type cls) {
        this.cls = cls;
    }
    
    @Override
    public IPartialExpression instance(final ZenPosition position) {
        return new PartialJavaClass(position, this.cls);
    }
    
    @Override
    public String toString() {
        return "SymbolJavaClass: " + this.cls.toString();
    }
}
