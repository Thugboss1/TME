// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import stanhebben.zenscript.expression.partial.PartialZSClass;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenTypeZenClass;

public class SymbolZenClass implements IZenSymbol
{
    private final ZenTypeZenClass type;
    
    public SymbolZenClass(final ZenTypeZenClass type) {
        this.type = type;
    }
    
    @Override
    public IPartialExpression instance(final ZenPosition position) {
        return new PartialZSClass(this.type);
    }
}
