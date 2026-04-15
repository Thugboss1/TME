// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.expression.ExpressionNull;
import org.objectweb.asm.Type;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.definitions.zenclasses.ParsedZenClass;

public class ZenTypeZenClass extends ZenType
{
    public final ParsedZenClass zenClass;
    
    public ZenTypeZenClass(final ParsedZenClass zenClass) {
        this.zenClass = zenClass;
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        throw new UnsupportedOperationException("Cannot use unary operators for ZenClasses");
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        throw new UnsupportedOperationException("Classes have no binary operators");
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        throw new UnsupportedOperationException("Classes don't have ternary operators");
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        throw new UnsupportedOperationException("Why would you compare friggin classes?");
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        return this.zenClass.getMember(position, environment, value, name, false);
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return this.zenClass.getMember(position, environment, null, name, true);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        return this.zenClass.call(position, environment, arguments);
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return null;
    }
    
    @Override
    public Class toJavaClass() {
        return this.zenClass.thisClass;
    }
    
    @Override
    public Type toASMType() {
        return (this.toJavaClass() != null) ? Type.getType(this.toJavaClass()) : Type.getType(this.getSignature());
    }
    
    @Override
    public int getNumberType() {
        return 0;
    }
    
    @Override
    public String getSignature() {
        return "L" + this.zenClass.className + ";";
    }
    
    @Override
    public boolean isPointer() {
        return false;
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        return this.zenClass.className;
    }
    
    @Override
    public String getName() {
        return this.zenClass.className;
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return this.zenClass.predictCallTypes(numArguments);
    }
}
