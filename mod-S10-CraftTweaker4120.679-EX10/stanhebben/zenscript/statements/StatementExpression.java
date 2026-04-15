// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.statements;

import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.parser.expression.ParsedExpressionIndexSet;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.parser.expression.ParsedExpression;

public class StatementExpression extends Statement
{
    private final ParsedExpression expression;
    
    public StatementExpression(final ZenPosition position, final ParsedExpression expression) {
        super(position);
        this.expression = expression;
    }
    
    @Override
    public void compile(final IEnvironmentMethod environment) {
        this.compile(environment, false);
    }
    
    @Override
    public void compile(final IEnvironmentMethod environment, final boolean forced) {
        environment.getOutput().position(this.getPosition());
        final boolean shouldCompile = ParsedExpressionIndexSet.class.isInstance(this.expression);
        this.expression.compile(environment, null).eval(environment).compile(shouldCompile || forced, environment);
    }
}
