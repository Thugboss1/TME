// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression.partial;

import stanhebben.zenscript.symbols.SymbolScriptReference;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import java.util.Arrays;
import stanhebben.zenscript.compiler.EnvironmentClass;
import java.util.HashMap;

public class PartialScriptReference implements IPartialExpression
{
    private final HashMap<String, PartialScriptReference> subs;
    private EnvironmentClass environmentScript;
    
    public PartialScriptReference() {
        this.subs = new HashMap<String, PartialScriptReference>();
        this.environmentScript = null;
    }
    
    public void addScriptOrDirectory(final EnvironmentClass environmentScript, final String[] names) {
        if (names.length == 0) {
            this.environmentScript = environmentScript;
            return;
        }
        final String name = names[0];
        this.subs.putIfAbsent(name, new PartialScriptReference());
        this.subs.get(name).addScriptOrDirectory(environmentScript, Arrays.copyOfRange(names, 1, names.length));
    }
    
    @Override
    public Expression eval(final IEnvironmentGlobal environment) {
        throw new UnsupportedOperationException("Cannot eval a script file!");
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        throw new UnsupportedOperationException("Cannot assign to a script file!");
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        IPartialExpression out = this.subs.get(name);
        if (out == null && this.environmentScript != null) {
            out = this.environmentScript.getValue(name, position);
        }
        if (out != null) {
            return out;
        }
        environment.error(position, "Could not get Reference: " + name);
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
        throw new UnsupportedOperationException("Cannot call a script file!");
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return new ZenType[0];
    }
    
    @Override
    public IZenSymbol toSymbol() {
        return new SymbolScriptReference(this);
    }
    
    @Override
    public ZenType getType() {
        throw new UnsupportedOperationException("Cannot get a script file's type since it has no type!");
    }
    
    @Override
    public ZenType toType(final IEnvironmentGlobal environment) {
        throw new UnsupportedOperationException("Cannot cast a script file!");
    }
}
