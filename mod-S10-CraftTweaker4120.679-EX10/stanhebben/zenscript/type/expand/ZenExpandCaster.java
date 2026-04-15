// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.expand;

import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.casting.CastingRuleDelegateStaticMethod;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.type.casting.CastingRuleStaticMethod;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.type.natives.IJavaMethod;

public class ZenExpandCaster
{
    private final IJavaMethod method;
    
    public ZenExpandCaster(final IJavaMethod method) {
        this.method = method;
    }
    
    public ZenType getTarget() {
        return this.method.getReturnType();
    }
    
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules) {
        final ZenType type = this.method.getReturnType();
        rules.registerCastingRule(type, new CastingRuleStaticMethod(this.method));
        type.constructCastingRules(environment, new CastingRuleDelegateStaticMethod(rules, this.method), false);
    }
    
    public Expression cast(final ZenPosition position, final IEnvironmentGlobal environment, final Expression expression) {
        return new ExpressionCallStatic(position, environment, this.method, new Expression[] { expression });
    }
    
    public void compile(final MethodOutput output) {
        this.method.invokeStatic(output);
    }
}
