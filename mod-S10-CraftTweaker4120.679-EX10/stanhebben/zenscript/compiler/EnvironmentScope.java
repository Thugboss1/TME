// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.compiler;

import java.util.Set;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.IZenCompileEnvironment;
import stanhebben.zenscript.type.ZenType;
import java.lang.reflect.Type;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.util.MethodOutput;
import java.util.HashMap;
import stanhebben.zenscript.symbols.SymbolLocal;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.util.Map;

public class EnvironmentScope implements IEnvironmentMethod
{
    private final IEnvironmentMethod outer;
    private final Map<String, IZenSymbol> local;
    private final Map<SymbolLocal, Integer> locals;
    
    public EnvironmentScope(final IEnvironmentMethod outer) {
        this.outer = outer;
        this.local = new HashMap<String, IZenSymbol>();
        this.locals = new HashMap<SymbolLocal, Integer>();
    }
    
    @Override
    public MethodOutput getOutput() {
        return this.outer.getOutput();
    }
    
    @Override
    public int getLocal(final SymbolLocal variable) {
        if (this.locals.containsKey(variable)) {
            return this.locals.get(variable);
        }
        return this.outer.getLocal(variable);
    }
    
    @Override
    public ClassVisitor getClassOutput() {
        return this.outer.getClassOutput();
    }
    
    @Override
    public ZenType getType(final Type type) {
        return this.outer.getType(type);
    }
    
    @Override
    public IZenCompileEnvironment getEnvironment() {
        return this.outer.getEnvironment();
    }
    
    @Override
    public TypeExpansion getExpansion(final String name) {
        return this.outer.getExpansion(name);
    }
    
    @Override
    public ClassNameGenerator getClassNameGenerator() {
        return this.outer.getClassNameGenerator();
    }
    
    @Override
    public String makeClassName() {
        return this.outer.makeClassName();
    }
    
    @Override
    public String makeClassNameWithMiddleName(final String middleName) {
        return this.outer.makeClassNameWithMiddleName(middleName);
    }
    
    @Override
    public boolean containsClass(final String name) {
        return this.outer.containsClass(name);
    }
    
    @Override
    public void putClass(final String name, final byte[] data) {
        this.outer.putClass(name, data);
    }
    
    @Override
    public IPartialExpression getValue(final String name, final ZenPosition position) {
        if (this.local.containsKey(name)) {
            return this.local.get(name).instance(position);
        }
        return this.outer.getValue(name, position);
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
    public void error(final ZenPosition position, final String message) {
        this.outer.error(position, message);
    }
    
    @Override
    public void warning(final ZenPosition position, final String message) {
        this.outer.warning(position, message);
    }
    
    @Override
    public void info(final ZenPosition position, final String message) {
        this.outer.info(position, message);
    }
    
    @Override
    public Set<String> getClassNames() {
        return this.outer.getClassNames();
    }
    
    @Override
    public byte[] getClass(final String name) {
        return this.outer.getClass(name);
    }
    
    @Override
    public void error(final String message) {
        this.outer.error(message);
    }
    
    @Override
    public void error(final String message, final Throwable e) {
        this.outer.error(message, e);
    }
    
    @Override
    public void warning(final String message) {
        this.outer.warning(message);
    }
    
    @Override
    public void info(final String message) {
        this.outer.info(message);
    }
}
