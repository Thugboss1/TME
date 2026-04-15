// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.compiler;

import java.util.Set;
import stanhebben.zenscript.type.ZenType;
import java.lang.reflect.Type;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.IZenCompileEnvironment;
import java.util.HashMap;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.util.Map;

public class EnvironmentScript implements IEnvironmentGlobal
{
    private final IEnvironmentGlobal parent;
    private final Map<String, IZenSymbol> imports;
    
    public EnvironmentScript(final IEnvironmentGlobal parent) {
        this.parent = parent;
        this.imports = new HashMap<String, IZenSymbol>();
    }
    
    @Override
    public IZenCompileEnvironment getEnvironment() {
        return this.parent.getEnvironment();
    }
    
    @Override
    public TypeExpansion getExpansion(final String name) {
        return this.parent.getExpansion(name);
    }
    
    @Override
    public ClassNameGenerator getClassNameGenerator() {
        return this.parent.getClassNameGenerator();
    }
    
    @Override
    public String makeClassName() {
        return this.parent.makeClassName();
    }
    
    @Override
    public String makeClassNameWithMiddleName(final String middleName) {
        return this.parent.makeClassNameWithMiddleName(middleName);
    }
    
    @Override
    public boolean containsClass(final String name) {
        return this.parent.containsClass(name);
    }
    
    @Override
    public void putClass(final String name, final byte[] data) {
        this.parent.putClass(name, data);
    }
    
    @Override
    public IPartialExpression getValue(final String name, final ZenPosition position) {
        if (!this.imports.containsKey(name)) {
            return this.parent.getValue(name, position);
        }
        final IZenSymbol imprt = this.imports.get(name);
        if (imprt == null) {
            throw new RuntimeException("How could this happen?");
        }
        return imprt.instance(position);
    }
    
    @Override
    public void putValue(final String name, final IZenSymbol value, final ZenPosition position) {
        if (value == null) {
            throw new IllegalArgumentException("value cannot be null");
        }
        if (this.imports.containsKey(name)) {
            this.error(position, "Value already defined in this scope: " + name);
        }
        else {
            this.imports.put(name, value);
        }
    }
    
    @Override
    public ZenType getType(final Type type) {
        return this.parent.getType(type);
    }
    
    @Override
    public void error(final ZenPosition position, final String message) {
        this.parent.error(position, message);
    }
    
    @Override
    public void warning(final ZenPosition position, final String message) {
        this.parent.warning(position, message);
    }
    
    @Override
    public void info(final ZenPosition position, final String message) {
        this.parent.info(position, message);
    }
    
    @Override
    public Set<String> getClassNames() {
        return this.parent.getClassNames();
    }
    
    @Override
    public byte[] getClass(final String name) {
        return this.parent.getClass(name);
    }
    
    @Override
    public void error(final String message) {
        this.parent.error(message);
    }
    
    @Override
    public void error(final String message, final Throwable e) {
        this.parent.error(message, e);
    }
    
    @Override
    public void warning(final String message) {
        this.parent.warning(message);
    }
    
    @Override
    public void info(final String message) {
        this.parent.info(message);
    }
    
    public IEnvironmentGlobal getParent() {
        return this.parent;
    }
}
