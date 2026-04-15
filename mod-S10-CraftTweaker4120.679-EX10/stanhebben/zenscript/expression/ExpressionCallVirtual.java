// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.natives.IJavaMethod;

public class ExpressionCallVirtual extends Expression
{
    private final IJavaMethod method;
    private final Expression receiver;
    private final Expression[] arguments;
    
    public ExpressionCallVirtual(final ZenPosition position, final IEnvironmentGlobal environment, final IJavaMethod method, final Expression receiver, final Expression... arguments) {
        super(position);
        this.method = method;
        this.receiver = receiver;
        this.arguments = JavaMethod.rematch(position, method, environment, arguments);
    }
    
    @Override
    public ZenType getType() {
        if (this.method instanceof JavaMethod && ((JavaMethod)this.method).returnsSelf) {
            return this.receiver.getType();
        }
        return this.method.getReturnType();
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.receiver.compile(true, environment);
        for (final Expression argument : this.arguments) {
            argument.compile(true, environment);
        }
        this.method.invokeVirtual(environment.getOutput());
        if (!result && this.method.getReturnType() != ZenType.VOID) {
            environment.getOutput().pop(this.method.getReturnType().isLarge());
        }
        else if (this.method instanceof JavaMethod && ((JavaMethod)this.method).returnsSelf) {
            environment.getOutput().checkCast(this.receiver.getType().toASMType().getInternalName());
        }
    }
}
