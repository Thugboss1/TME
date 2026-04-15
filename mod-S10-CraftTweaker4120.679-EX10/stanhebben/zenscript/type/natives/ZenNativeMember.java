// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.natives;

import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.util.StringUtil;
import stanhebben.zenscript.type.ZenTypeFunctionCallable;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.expression.ExpressionCallVirtual;
import stanhebben.zenscript.expression.Expression;
import java.util.Arrays;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;
import java.util.ArrayList;
import java.util.List;

public class ZenNativeMember
{
    private final List<IJavaMethod> methods;
    private IJavaMethod getter;
    private IJavaMethod setter;
    
    public ZenNativeMember() {
        this.methods = new ArrayList<IJavaMethod>();
    }
    
    public IJavaMethod getGetter() {
        return this.getter;
    }
    
    public void setGetter(final IJavaMethod getter) {
        if (this.getter == null) {
            this.getter = getter;
            return;
        }
        throw new RuntimeException("already has a getter");
    }
    
    public IJavaMethod getSetter() {
        return this.setter;
    }
    
    public void setSetter(final IJavaMethod setter) {
        if (this.setter == null) {
            this.setter = setter;
            return;
        }
        throw new RuntimeException("already has a setter");
    }
    
    public IPartialExpression instance(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value) {
        return new InstanceGetValue(position, value);
    }
    
    public IPartialExpression instance(final ZenPosition position, final IEnvironmentGlobal environment) {
        return new StaticGetValue(position);
    }
    
    public void addMethod(final IJavaMethod method) {
        this.methods.add(method);
    }
    
    public List<IJavaMethod> getMethods() {
        return this.methods;
    }
    
    @Override
    public String toString() {
        return Arrays.toString(this.methods.toArray());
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
            if (ZenNativeMember.this.getter != null) {
                return new ExpressionCallVirtual(this.position, environment, ZenNativeMember.this.getter, this.value.eval(environment), new Expression[0]);
            }
            environment.error(this.position, "No getter available");
            final ZenType type = this.getType();
            return new ExpressionInvalid(this.position, (type == null) ? ZenType.ANY : type);
        }
        
        @Override
        public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
            if (ZenNativeMember.this.setter != null) {
                return new ExpressionCallVirtual(position, environment, ZenNativeMember.this.setter, this.value.eval(environment), new Expression[] { other });
            }
            environment.error(position, "No setter available");
            return new ExpressionInvalid(position, ZenType.VOID);
        }
        
        @Override
        public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
            final ZenType type = this.getType();
            if (type == null) {
                environment.error(position, "No such member: " + name);
                return new ExpressionInvalid(position);
            }
            return type.getMember(position, environment, this, name);
        }
        
        @Override
        public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
            final IJavaMethod method = JavaMethod.select(false, ZenNativeMember.this.methods, environment, values);
            if (method != null) {
                return new ExpressionCallVirtual(position, environment, method, this.value.eval(environment), values);
            }
            if (ZenNativeMember.this.getter != null && this.getType() instanceof ZenTypeFunctionCallable) {
                return this.eval(environment).call(position, environment, values);
            }
            environment.error(position, StringUtil.methodMatchingError(ZenNativeMember.this.methods, values));
            return new ExpressionInvalid(position);
        }
        
        @Override
        public ZenType[] predictCallTypes(final int numArguments) {
            return JavaMethod.predict(ZenNativeMember.this.methods, numArguments);
        }
        
        @Override
        public IZenSymbol toSymbol() {
            return null;
        }
        
        @Override
        public ZenType getType() {
            return (ZenNativeMember.this.getter != null) ? ZenNativeMember.this.getter.getReturnType() : ((ZenNativeMember.this.setter != null) ? ZenNativeMember.this.setter.getParameterTypes()[0] : null);
        }
        
        @Override
        public ZenType toType(final IEnvironmentGlobal environment) {
            environment.error(this.position, "not a valid type");
            return ZenType.ANY;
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
            if (ZenNativeMember.this.getter == null) {
                throw new RuntimeException("No Getter found!");
            }
            return new ExpressionCallStatic(this.position, environment, ZenNativeMember.this.getter, new Expression[0]);
        }
        
        @Override
        public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
            if (ZenNativeMember.this.setter == null) {
                throw new RuntimeException("No Setter found!");
            }
            return new ExpressionCallStatic(position, environment, ZenNativeMember.this.setter, new Expression[] { other });
        }
        
        @Override
        public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
            final ZenType type = this.getType();
            if (type == null) {
                environment.error(position, "No such member: " + name);
                return new ExpressionInvalid(position);
            }
            return type.getMember(position, environment, this, name);
        }
        
        @Override
        public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
            final IJavaMethod method = JavaMethod.select(true, ZenNativeMember.this.methods, environment, values);
            if (method != null) {
                return new ExpressionCallStatic(position, environment, method, values);
            }
            if (ZenNativeMember.this.getter != null && this.getType() instanceof ZenTypeFunctionCallable) {
                return this.eval(environment).call(position, environment, values);
            }
            environment.error(position, StringUtil.methodMatchingError(ZenNativeMember.this.methods, values));
            return new ExpressionInvalid(position);
        }
        
        @Override
        public ZenType[] predictCallTypes(final int numArguments) {
            return JavaMethod.predict(ZenNativeMember.this.methods, numArguments);
        }
        
        @Override
        public IZenSymbol toSymbol() {
            return new StaticSymbol();
        }
        
        @Override
        public ZenType getType() {
            return (ZenNativeMember.this.getter != null) ? ZenNativeMember.this.getter.getReturnType() : ((ZenNativeMember.this.setter != null) ? ZenNativeMember.this.setter.getParameterTypes()[0] : null);
        }
        
        @Override
        public ZenType toType(final IEnvironmentGlobal environment) {
            environment.error(this.position, "not a valid type");
            return ZenType.ANY;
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
