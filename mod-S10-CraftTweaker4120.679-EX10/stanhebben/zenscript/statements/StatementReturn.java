// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.statements;

import org.objectweb.asm.Type;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.parser.expression.ParsedExpression;
import stanhebben.zenscript.type.ZenType;

public class StatementReturn extends Statement
{
    private final ZenType returnType;
    private final ParsedExpression expression;
    
    public StatementReturn(final ZenPosition position, final ZenType returnType, final ParsedExpression expression) {
        super(position);
        this.returnType = returnType;
        this.expression = expression;
    }
    
    public ParsedExpression getExpression() {
        return this.expression;
    }
    
    @Override
    public boolean isReturn() {
        return false;
    }
    
    @Override
    public void compile(final IEnvironmentMethod environment) {
        environment.getOutput().position(this.getPosition());
        if (this.expression == null) {
            environment.getOutput().ret();
        }
        else {
            final Expression cExpression = this.expression.compile(environment, this.returnType).eval(environment);
            cExpression.compile(true, environment);
            final Type returnType = cExpression.getType().toASMType();
            environment.getOutput().returnType(returnType);
        }
    }
}
