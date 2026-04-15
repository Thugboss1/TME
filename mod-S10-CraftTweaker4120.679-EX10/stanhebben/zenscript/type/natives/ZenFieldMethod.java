// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.natives;

import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import java.lang.reflect.Type;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.type.ZenType;
import java.lang.reflect.Field;

public class ZenFieldMethod implements IJavaMethod
{
    private final Field field;
    private final ZenType type;
    private final boolean isSetter;
    
    public ZenFieldMethod(final Field field, final ITypeRegistry types, final boolean isSetter) {
        this.field = field;
        this.isSetter = isSetter;
        this.type = types.getType(field.getType());
    }
    
    @Override
    public boolean isStatic() {
        return (this.field.getModifiers() & 0x8) != 0x0;
    }
    
    @Override
    public boolean accepts(final int numArguments) {
        return numArguments == (this.isSetter ? 1 : 0);
    }
    
    @Override
    public boolean accepts(final IEnvironmentGlobal environment, final Expression... arguments) {
        return arguments.length == (this.isSetter ? 1 : 0);
    }
    
    @Override
    public int getPriority(final IEnvironmentGlobal environment, final Expression... arguments) {
        return 0;
    }
    
    @Override
    public void invokeVirtual(final MethodOutput output) {
        if (this.isSetter) {
            output.putField(this.field.getDeclaringClass(), this.field.getName(), this.field.getType());
        }
        else {
            output.getField(this.field.getDeclaringClass(), this.field.getName(), this.field.getType());
        }
    }
    
    @Override
    public void invokeStatic(final MethodOutput output) {
        if (!this.isStatic()) {
            throw new UnsupportedOperationException("Cannot perform static operations on a nonstatic Field");
        }
        if (this.isSetter) {
            output.putStaticField(this.field.getDeclaringClass(), this.field);
        }
        else {
            output.getStaticField(this.field.getDeclaringClass(), this.field);
        }
    }
    
    @Override
    public ZenType[] getParameterTypes() {
        return this.isSetter ? new ZenType[] { this.type } : new ZenType[0];
    }
    
    @Override
    public ZenType getReturnType() {
        return this.isSetter ? ZenType.VOID : this.type;
    }
    
    @Override
    public boolean isVarargs() {
        return false;
    }
    
    @Override
    public String getErrorDescription() {
        return "FIELD " + this.field.getName();
    }
}
