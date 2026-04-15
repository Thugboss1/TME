// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.compiler;

import java.util.Set;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.IZenCompileEnvironment;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;
import java.lang.reflect.Type;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.util.Map;
import stanhebben.zenscript.symbols.SymbolLocal;
import java.util.HashMap;
import stanhebben.zenscript.util.MethodOutput;

public class EnvironmentMethod implements IEnvironmentMethod
{
    private final MethodOutput output;
    private final HashMap<SymbolLocal, Integer> locals;
    final IEnvironmentClass environment;
    final Map<String, IZenSymbol> local;
    
    public EnvironmentMethod(final MethodOutput output, final IEnvironmentClass environment) {
        this.output = output;
        this.locals = new HashMap<SymbolLocal, Integer>();
        this.environment = environment;
        this.local = new HashMap<String, IZenSymbol>();
    }
    
    @Override
    public MethodOutput getOutput() {
        return this.output;
    }
    
    @Override
    public ClassVisitor getClassOutput() {
        return this.environment.getClassOutput();
    }
    
    @Override
    public int getLocal(final SymbolLocal variable) {
        if (!this.locals.containsKey(variable)) {
            this.locals.put(variable, this.output.local(variable.getType().toASMType()));
        }
        return this.locals.get(variable);
    }
    
    @Override
    public ZenType getType(final Type type) {
        return this.environment.getType(type);
    }
    
    @Override
    public void error(final ZenPosition position, final String message) {
        this.environment.error(position, message);
    }
    
    @Override
    public void warning(final ZenPosition position, final String message) {
        this.environment.warning(position, message);
    }
    
    @Override
    public void info(final ZenPosition position, final String message) {
        this.environment.info(position, message);
    }
    
    @Override
    public IZenCompileEnvironment getEnvironment() {
        return this.environment.getEnvironment();
    }
    
    @Override
    public TypeExpansion getExpansion(final String name) {
        return this.environment.getExpansion(name);
    }
    
    @Override
    public ClassNameGenerator getClassNameGenerator() {
        return this.environment.getClassNameGenerator();
    }
    
    @Override
    public String makeClassName() {
        return this.environment.makeClassName();
    }
    
    @Override
    public String makeClassNameWithMiddleName(final String middleName) {
        return this.environment.makeClassNameWithMiddleName(middleName);
    }
    
    @Override
    public void putClass(final String name, final byte[] data) {
        this.environment.putClass(name, data);
    }
    
    @Override
    public boolean containsClass(final String name) {
        return this.environment.containsClass(name);
    }
    
    @Override
    public IPartialExpression getValue(final String name, final ZenPosition position) {
        if (this.local.containsKey(name)) {
            return this.local.get(name).instance(position);
        }
        return this.environment.getValue(name, position);
    }
    
    @Override
    public void putValue(final String name, final IZenSymbol value, final ZenPosition position) {
        if (this.local.containsKey(name)) {
            this.error(position, "Value already defined in this scope: " + name);
        }
        else {
            this.local.put(name, value);
        }
    }
    
    @Override
    public Set<String> getClassNames() {
        return this.environment.getClassNames();
    }
    
    @Override
    public byte[] getClass(final String name) {
        return this.environment.getClass(name);
    }
    
    @Override
    public void error(final String message) {
        this.environment.error(message);
    }
    
    @Override
    public void error(final String message, final Throwable e) {
        this.environment.error(message, e);
    }
    
    @Override
    public void warning(final String message) {
        this.environment.warning(message);
    }
    
    @Override
    public void info(final String message) {
        this.environment.info(message);
    }
}
