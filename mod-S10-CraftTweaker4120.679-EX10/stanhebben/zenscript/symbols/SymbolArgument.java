// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import stanhebben.zenscript.expression.ExpressionArgument;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class SymbolArgument implements IZenSymbol
{
    private final int id;
    private final ZenType type;
    
    public SymbolArgument(final int id, final ZenType type) {
        this.id = id;
        this.type = type;
    }
    
    @Override
    public IPartialExpression instance(final ZenPosition position) {
        return new ExpressionArgument(position, this.id, this.type);
    }
}
