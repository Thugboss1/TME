// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.natives;

import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.type.ZenTypeArray;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenType;

public class JavaMethodGenerated implements IJavaMethod
{
    private final boolean isStatic;
    private final boolean isInterface;
    private final boolean isVarargs;
    private final String owner;
    private final String name;
    private final ZenType[] parameterTypes;
    private final boolean[] optional;
    private final ZenType returnType;
    private final String descriptor;
    
    public JavaMethodGenerated(final boolean isStatic, final boolean isInterface, final boolean isVarargs, final String owner, final String name, final ZenType returnType, final ZenType[] arguments, final boolean[] optional) {
        this.isStatic = isStatic;
        this.isInterface = isInterface;
        this.isVarargs = isVarargs;
        this.owner = owner;
        this.name = name;
        this.returnType = returnType;
        this.parameterTypes = arguments;
        this.optional = optional;
        final StringBuilder descriptorString = new StringBuilder();
        descriptorString.append('(');
        for (final ZenType argument : arguments) {
            descriptorString.append(argument.getSignature());
        }
        descriptorString.append(')');
        descriptorString.append(returnType.getSignature());
        this.descriptor = descriptorString.toString();
    }
    
    @Override
    public boolean isStatic() {
        return this.isStatic;
    }
    
    @Override
    public boolean isVarargs() {
        return this.isVarargs;
    }
    
    @Override
    public String getErrorDescription() {
        return this.descriptor;
    }
    
    @Override
    public boolean accepts(final int numArguments) {
        if (numArguments > this.parameterTypes.length) {
            return this.isVarargs;
        }
        if (numArguments == this.parameterTypes.length) {
            return true;
        }
        for (int i = numArguments; i < this.parameterTypes.length; ++i) {
            if (!this.optional[i]) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean accepts(final IEnvironmentGlobal environment, final Expression... arguments) {
        return this.getPriority(environment, arguments) > 0;
    }
    
    @Override
    public int getPriority(final IEnvironmentGlobal environment, final Expression... arguments) {
        int result = 3;
        if (arguments.length > this.parameterTypes.length) {
            if (!this.isVarargs) {
                return -1;
            }
            final ZenType arrayType = this.parameterTypes[this.parameterTypes.length - 1];
            final ZenType baseType = ((ZenTypeArray)arrayType).getBaseType();
            for (int i = this.parameterTypes.length - 1; i < arguments.length; ++i) {
                final ZenType argType = arguments[i].getType();
                if (!argType.equals(baseType)) {
                    if (!argType.canCastImplicit(baseType, environment)) {
                        return -1;
                    }
                    result = Math.min(result, 1);
                }
            }
        }
        else if (arguments.length < this.parameterTypes.length) {
            result = 2;
            int checkUntil = this.parameterTypes.length;
            if (this.isVarargs) {
                --checkUntil;
            }
            for (int j = arguments.length; j < checkUntil; ++j) {
                if (!this.optional[j]) {
                    return -1;
                }
            }
        }
        int checkUntil = arguments.length;
        if (arguments.length == this.parameterTypes.length && this.isVarargs) {
            final ZenType arrayType2 = this.parameterTypes[this.parameterTypes.length - 1];
            final ZenType baseType2 = ((ZenTypeArray)arrayType2).getBaseType();
            final ZenType argType = arguments[arguments.length - 1].getType();
            if (!argType.equals(arrayType2)) {
                if (!argType.equals(baseType2)) {
                    if (argType.canCastImplicit(arrayType2, environment)) {
                        result = Math.min(result, 1);
                    }
                    else {
                        if (!argType.canCastImplicit(baseType2, environment)) {
                            return -1;
                        }
                        result = Math.min(result, 1);
                    }
                }
            }
            checkUntil = arguments.length - 1;
        }
        for (int j = 0; j < checkUntil; ++j) {
            final ZenType argType2 = arguments[j].getType();
            final ZenType paramType = this.parameterTypes[j];
            if (!argType2.equals(paramType)) {
                if (!argType2.canCastImplicit(paramType, environment)) {
                    return -1;
                }
                result = Math.min(result, 1);
            }
        }
        return result;
    }
    
    @Override
    public void invokeVirtual(final MethodOutput output) {
        if (this.isStatic) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        if (this.isInterface) {
            output.invokeInterface(this.owner, this.name, this.descriptor);
        }
        else {
            output.invokeVirtual(this.owner, this.name, this.descriptor);
        }
    }
    
    @Override
    public void invokeStatic(final MethodOutput output) {
        if (!this.isStatic) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        output.invokeStatic(this.owner, this.name, this.descriptor);
    }
    
    @Override
    public ZenType getReturnType() {
        return this.returnType;
    }
    
    @Override
    public ZenType[] getParameterTypes() {
        return this.parameterTypes;
    }
}
