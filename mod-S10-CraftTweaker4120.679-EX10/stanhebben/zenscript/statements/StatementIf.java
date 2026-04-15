// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.statements;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.expression.Expression;
import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.parser.expression.ParsedExpression;

public class StatementIf extends Statement
{
    private final ParsedExpression condition;
    private final Statement onThen;
    private final Statement onElse;
    
    public StatementIf(final ZenPosition position, final ParsedExpression condition, final Statement onThen, final Statement onElse) {
        super(position);
        this.condition = condition;
        this.onThen = onThen;
        this.onElse = onElse;
    }
    
    @Override
    public void compile(final IEnvironmentMethod environment) {
        environment.getOutput().position(this.getPosition());
        final Expression cCondition = this.condition.compile(environment, ZenType.BOOL).eval(environment).cast(this.getPosition(), environment, ZenType.BOOL);
        final ZenType expressionType = cCondition.getType();
        if (expressionType.canCastImplicit(ZenType.BOOL, environment)) {
            final Label labelEnd = new Label();
            final Label labelElse = (this.onElse == null) ? labelEnd : new Label();
            cCondition.compileIf(labelElse, environment);
            this.onThen.compile(environment);
            final MethodOutput methodOutput = environment.getOutput();
            if (this.onElse != null) {
                methodOutput.goTo(labelEnd);
                methodOutput.label(labelElse);
                this.onElse.compile(environment);
            }
            methodOutput.label(labelEnd);
        }
        else {
            environment.error(this.getPosition(), "condition is not a boolean");
        }
    }
    
    @Override
    public List<Statement> getSubStatements() {
        final List<Statement> out = new ArrayList<Statement>();
        out.add(this);
        out.addAll(this.onThen.getSubStatements());
        if (this.onElse != null) {
            out.addAll(this.onElse.getSubStatements());
        }
        return out;
    }
}
