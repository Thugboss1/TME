// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import stanhebben.zenscript.dump.IDumpable;
import java.util.List;
import stanhebben.zenscript.expression.partial.PartialType;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class SymbolType implements IZenSymbol
{
    private final ZenType type;
    
    public SymbolType(final ZenType type) {
        this.type = type;
    }
    
    @Override
    public IPartialExpression instance(final ZenPosition position) {
        return new PartialType(position, this.type);
    }
    
    @Override
    public String toString() {
        return "SymbolType: " + this.type.toString();
    }
    
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public List<? extends IDumpable> asDumpedObject() {
        return this.type.asDumpedObject();
    }
}
