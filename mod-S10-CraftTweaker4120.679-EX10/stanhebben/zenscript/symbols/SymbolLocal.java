// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import stanhebben.zenscript.expression.partial.PartialLocal;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class SymbolLocal implements IZenSymbol
{
    private final ZenType type;
    private final boolean isFinal;
    
    public SymbolLocal(final ZenType type, final boolean isFinal) {
        this.type = type;
        this.isFinal = isFinal;
    }
    
    public ZenType getType() {
        return this.type;
    }
    
    public boolean isFinal() {
        return this.isFinal;
    }
    
    @Override
    public IPartialExpression instance(final ZenPosition position) {
        return new PartialLocal(position, this);
    }
}
