// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.impl;

import stanhebben.zenscript.type.ZenType;
import java.lang.reflect.Type;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import java.util.Set;
import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.IZenCompileEnvironment;
import java.util.HashMap;
import stanhebben.zenscript.IZenRegistry;
import stanhebben.zenscript.compiler.ClassNameGenerator;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.util.Map;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;

public class GenericGlobalEnvironment implements IEnvironmentGlobal
{
    private final Map<String, byte[]> classes;
    private final Map<String, IZenSymbol> symbols;
    private final ClassNameGenerator generator;
    private final IZenRegistry registry;
    
    public GenericGlobalEnvironment(final Map<String, byte[]> classes, final IZenRegistry registry) {
        this.classes = classes;
        this.symbols = new HashMap<String, IZenSymbol>();
        this.generator = new ClassNameGenerator();
        this.registry = registry;
    }
    
    @Override
    public IZenCompileEnvironment getEnvironment() {
        return this.registry.getCompileEnvironment();
    }
    
    @Override
    public TypeExpansion getExpansion(final String name) {
        return this.registry.getExpansions().get(name);
    }
    
    @Override
    public ClassNameGenerator getClassNameGenerator() {
        return this.generator;
    }
    
    @Override
    public String makeClassName() {
        return this.generator.generate();
    }
    
    @Override
    public String makeClassNameWithMiddleName(final String middleName) {
        return this.generator.generateWithMiddleName(middleName);
    }
    
    @Override
    public boolean containsClass(final String name) {
        return this.classes.containsKey(name);
    }
    
    @Override
    public Set<String> getClassNames() {
        return this.classes.keySet();
    }
    
    @Override
    public byte[] getClass(final String name) {
        return this.classes.get(name);
    }
    
    @Override
    public void putClass(final String name, final byte[] data) {
        this.classes.put(name, data);
    }
    
    @Override
    public IPartialExpression getValue(final String name, final ZenPosition position) {
        if (this.symbols.containsKey(name)) {
            return this.symbols.get(name).instance(position);
        }
        if (this.registry.getGlobals().containsKey(name)) {
            return this.registry.getGlobals().get(name).instance(position);
        }
        final IZenSymbol pkg = this.registry.getRoot().get(name);
        if (pkg == null) {
            return null;
        }
        return pkg.instance(position);
    }
    
    @Override
    public void putValue(final String name, final IZenSymbol value, final ZenPosition position) {
        if (this.symbols.containsKey(name)) {
            this.error(position, "Value already defined in this scope: " + name);
        }
        else {
            this.symbols.put(name, value);
        }
    }
    
    @Override
    public void error(final ZenPosition position, final String message) {
        this.registry.getErrorLogger().error(position, message);
    }
    
    @Override
    public void warning(final ZenPosition position, final String message) {
        this.registry.getErrorLogger().warning(position, message);
    }
    
    @Override
    public void info(final ZenPosition position, final String message) {
        this.registry.getErrorLogger().info(position, message);
    }
    
    @Override
    public void error(final String message) {
        this.registry.getErrorLogger().error(message);
    }
    
    @Override
    public void error(final String message, final Throwable e) {
        this.registry.getErrorLogger().error(message, e);
    }
    
    @Override
    public void warning(final String message) {
        this.registry.getErrorLogger().warning(message);
    }
    
    @Override
    public void info(final String message) {
        this.registry.getErrorLogger().info(message);
    }
    
    @Override
    public ZenType getType(final Type type) {
        return this.registry.getTypes().getType(type);
    }
}
