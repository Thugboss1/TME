// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.symbols.SymbolLocal;

public class ExpressionLocalGet extends Expression
{
    private final SymbolLocal variable;
    
    public ExpressionLocalGet(final ZenPosition position, final SymbolLocal variable) {
        super(position);
        this.variable = variable;
    }
    
    @Override
    public ZenType getType() {
        return this.variable.getType();
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        final int local = environment.getLocal(this.variable);
        environment.getOutput().load(this.variable.getType().toASMType(), local);
    }
}
