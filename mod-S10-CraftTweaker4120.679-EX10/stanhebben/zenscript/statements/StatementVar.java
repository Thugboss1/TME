// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.statements;

import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.symbols.SymbolLocal;
import stanhebben.zenscript.type.ZenTypeAny;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.parser.expression.ParsedExpression;
import stanhebben.zenscript.type.ZenType;

public class StatementVar extends Statement
{
    private final String name;
    private final ZenType type;
    private final ParsedExpression initializer;
    private final boolean isFinal;
    
    public StatementVar(final ZenPosition position, final String name, final ZenType type, final ParsedExpression initializer, final boolean isFinal) {
        super(position);
        this.name = name;
        this.type = type;
        this.initializer = initializer;
        this.isFinal = isFinal;
    }
    
    @Override
    public void compile(final IEnvironmentMethod environment) {
        environment.getOutput().position(this.getPosition());
        final Expression cInitializer = (this.initializer == null) ? null : this.initializer.compile(environment, this.type).eval(environment);
        final ZenType cType = (this.type == null) ? ((cInitializer == null) ? ZenTypeAny.INSTANCE : cInitializer.getType()) : this.type;
        final SymbolLocal symbol = new SymbolLocal(cType, this.isFinal);
        environment.putValue(this.name, symbol, this.getPosition());
        if (cInitializer != null) {
            cInitializer.compile(true, environment);
            environment.getOutput().store(symbol.getType().toASMType(), environment.getLocal(symbol));
        }
    }
}
