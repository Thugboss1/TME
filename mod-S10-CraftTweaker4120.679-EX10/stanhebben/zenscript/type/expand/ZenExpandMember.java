// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.expand;

import java.util.Iterator;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.util.StringUtil;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;
import java.util.ArrayList;
import stanhebben.zenscript.type.natives.IJavaMethod;
import java.util.List;

public class ZenExpandMember
{
    private final String type;
    private final String name;
    private final List<IJavaMethod> methods;
    private IJavaMethod getter;
    private IJavaMethod setter;
    
    public ZenExpandMember(final String type, final String name) {
        this.methods = new ArrayList<IJavaMethod>();
        this.type = type;
        this.name = name;
    }
    
    public IPartialExpression instance(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value) {
        return new InstanceGetValue(position, value);
    }
    
    public IPartialExpression instance(final ZenPosition position, final IEnvironmentGlobal environment) {
        return new StaticGetValue(position);
    }
    
    public void setGetter(final IJavaMethod getter) {
        if (this.getter != null) {
            throw new RuntimeException(this.type + "." + this.name + " already has a getter");
        }
        this.getter = getter;
    }
    
    public void setSetter(final IJavaMethod setter) {
        if (this.setter != null) {
            throw new RuntimeException(this.type + "." + this.name + " already has a setter");
        }
        this.setter = setter;
    }
    
    public void addMethod(final IJavaMethod method) {
        this.methods.add(method);
    }
    
    private class InstanceGetValue implements IPartialExpression
    {
        private final ZenPosition position;
        private final IPartialExpression value;
        
        public InstanceGetValue(final ZenPosition position, final IPartialExpression value) {
            this.position = position;
            this.value = value;
        }
        
        @Override
        public Expression eval(final IEnvironmentGlobal environment) {
            return new ExpressionCallStatic(this.position, environment, ZenExpandMember.this.getter, new Expression[] { this.value.eval(environment) });
        }
        
        @Override
        public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
            return new ExpressionCallStatic(position, environment, ZenExpandMember.this.setter, new Expression[] { this.value.eval(environment), other });
        }
        
        @Override
        public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
            return ZenExpandMember.this.getter.getReturnType().getMember(position, environment, this, name);
        }
        
        @Override
        public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
            final Expression[] newValues = new Expression[values.length + 1];
            newValues[0] = this.value.eval(environment);
            System.arraycopy(values, 0, newValues, 1, values.length);
            final IJavaMethod method = JavaMethod.select(true, ZenExpandMember.this.methods, environment, newValues);
            if (method == null) {
                environment.error(position, StringUtil.methodMatchingError(ZenExpandMember.this.methods, values));
                return new ExpressionInvalid(position);
            }
            return new ExpressionCallStatic(position, environment, method, newValues);
        }
        
        @Override
        public IZenSymbol toSymbol() {
            return null;
        }
        
        @Override
        public ZenType getType() {
            return ZenExpandMember.this.getter.getReturnType();
        }
        
        @Override
        public ZenType toType(final IEnvironmentGlobal environment) {
            environment.error(this.position, "not a valid type");
            return ZenType.ANY;
        }
        
        @Override
        public ZenType[] predictCallTypes(final int numArguments) {
            final ZenType[] base = JavaMethod.predict(ZenExpandMember.this.methods, numArguments + 1);
            final ZenType[] result = new ZenType[base.length - 1];
            System.arraycopy(base, 1, result, 0, result.length);
            return result;
        }
    }
    
    public class StaticGetValue implements IPartialExpression
    {
        private final ZenPosition position;
        
        private StaticGetValue(final ZenPosition position) {
            this.position = position;
        }
        
        @Override
        public Expression eval(final IEnvironmentGlobal environment) {
            if (ZenExpandMember.this.getter == null) {
                for (final IJavaMethod method : ZenExpandMember.this.methods) {
                    if (method.accepts(0)) {
                        return new ExpressionCallStatic(this.position, environment, method, new Expression[0]);
                    }
                }
                environment.error(this.position, "Could not evaluate ZenExpandMember " + ZenExpandMember.this.name + " in " + ZenExpandMember.this.type);
                return new ExpressionInvalid(this.position);
            }
            return new ExpressionCallStatic(this.position, environment, ZenExpandMember.this.getter, new Expression[0]);
        }
        
        @Override
        public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
            return new ExpressionCallStatic(position, environment, ZenExpandMember.this.setter, new Expression[] { other });
        }
        
        @Override
        public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
            return ZenExpandMember.this.getter.getReturnType().getMember(position, environment, this, name);
        }
        
        @Override
        public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
            final IJavaMethod method = JavaMethod.select(true, ZenExpandMember.this.methods, environment, values);
            if (method == null) {
                environment.error(position, StringUtil.methodMatchingError(ZenExpandMember.this.methods, values));
                return new ExpressionInvalid(position);
            }
            return new ExpressionCallStatic(position, environment, method, values);
        }
        
        @Override
        public IZenSymbol toSymbol() {
            return new StaticSymbol();
        }
        
        @Override
        public ZenType getType() {
            if (ZenExpandMember.this.getter != null) {
                return ZenExpandMember.this.getter.getReturnType();
            }
            if (ZenExpandMember.this.methods.size() > 1) {
                return ZenExpandMember.this.methods.get(0).getReturnType();
            }
            return ZenType.ANY;
        }
        
        @Override
        public ZenType toType(final IEnvironmentGlobal environment) {
            environment.error(this.position, "not a valid type");
            return ZenType.ANY;
        }
        
        @Override
        public ZenType[] predictCallTypes(final int numArguments) {
            return JavaMethod.predict(ZenExpandMember.this.methods, numArguments);
        }
    }
    
    private class StaticSymbol implements IZenSymbol
    {
        @Override
        public IPartialExpression instance(final ZenPosition position) {
            return new StaticGetValue(position);
        }
    }
}
