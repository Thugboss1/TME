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
import java.util.HashMap;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.util.Map;
import org.objectweb.asm.ClassVisitor;

public class EnvironmentClass implements IEnvironmentClass
{
    private final ClassVisitor output;
    private final IEnvironmentGlobal global;
    private final Map<String, IZenSymbol> local;
    
    public EnvironmentClass(final ClassVisitor output, final IEnvironmentGlobal global) {
        this.output = output;
        this.global = global;
        this.local = new HashMap<String, IZenSymbol>();
    }
    
    @Override
    public ClassVisitor getClassOutput() {
        return this.output;
    }
    
    @Override
    public ZenType getType(final Type type) {
        return this.global.getType(type);
    }
    
    @Override
    public IZenCompileEnvironment getEnvironment() {
        return this.global.getEnvironment();
    }
    
    @Override
    public TypeExpansion getExpansion(final String name) {
        return this.global.getExpansion(name);
    }
    
    @Override
    public ClassNameGenerator getClassNameGenerator() {
        return this.global.getClassNameGenerator();
    }
    
    @Override
    public String makeClassName() {
        return this.global.makeClassName();
    }
    
    @Override
    public String makeClassNameWithMiddleName(final String middleName) {
        return this.global.makeClassNameWithMiddleName(middleName);
    }
    
    @Override
    public boolean containsClass(final String name) {
        return this.global.containsClass(name);
    }
    
    @Override
    public void putClass(final String name, final byte[] data) {
        this.global.putClass(name, data);
    }
    
    @Override
    public IPartialExpression getValue(final String name, final ZenPosition position) {
        if (this.local.containsKey(name)) {
            return this.local.get(name).instance(position);
        }
        return this.global.getValue(name, position);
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
        this.global.error(position, message);
    }
    
    @Override
    public void warning(final ZenPosition position, final String message) {
        this.global.warning(position, message);
    }
    
    @Override
    public void info(final ZenPosition position, final String message) {
        this.global.info(position, message);
    }
    
    @Override
    public Set<String> getClassNames() {
        return this.global.getClassNames();
    }
    
    @Override
    public byte[] getClass(final String name) {
        return this.global.getClass(name);
    }
    
    @Override
    public void error(final String message) {
        this.global.error(message);
    }
    
    @Override
    public void error(final String message, final Throwable e) {
        this.global.error(message, e);
    }
    
    @Override
    public void warning(final String message) {
        this.global.warning(message);
    }
    
    @Override
    public void info(final String message) {
        this.global.info(message);
    }
}
