// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionConditional extends Expression
{
    private final Expression condition;
    private final Expression onIf;
    private final Expression onElse;
    
    public ExpressionConditional(final ZenPosition position, final Expression condition, final Expression onIf, final Expression onElse) {
        super(position);
        this.condition = condition;
        this.onIf = onIf;
        this.onElse = onElse;
    }
    
    @Override
    public ZenType getType() {
        return this.onIf.getType();
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        final Label lblElse = new Label();
        final Label lblExit = new Label();
        this.condition.compileIf(lblElse, environment);
        this.onIf.cast(this.getPosition(), environment, this.getType()).compile(result, environment);
        environment.getOutput().goTo(lblExit);
        environment.getOutput().label(lblElse);
        this.onElse.cast(this.getPosition(), environment, this.getType()).compile(result, environment);
        environment.getOutput().label(lblExit);
    }
}
