// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.symbols.SymbolLocal;

public class ExpressionLocalSet extends Expression
{
    private final SymbolLocal variable;
    private final Expression value;
    
    public ExpressionLocalSet(final ZenPosition position, final SymbolLocal variable, final Expression value) {
        super(position);
        this.variable = variable;
        this.value = value;
    }
    
    @Override
    public ZenType getType() {
        return this.variable.getType();
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        final int local = environment.getLocal(this.variable);
        this.value.compile(true, environment);
        if (result) {
            environment.getOutput().dup();
        }
        environment.getOutput().store(this.variable.getType().toASMType(), local);
    }
}
