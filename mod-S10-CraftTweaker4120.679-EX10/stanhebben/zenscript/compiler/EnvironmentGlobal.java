// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.compiler;

import java.util.Set;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.type.ZenType;
import java.lang.reflect.Type;
import java.util.HashMap;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.util.Map;
import stanhebben.zenscript.IZenErrorLogger;
import stanhebben.zenscript.IZenCompileEnvironment;

public class EnvironmentGlobal implements IEnvironmentGlobal
{
    private final IZenCompileEnvironment environment;
    private final IZenErrorLogger errors;
    private final Map<String, byte[]> classes;
    private final Map<String, IZenSymbol> local;
    private final ClassNameGenerator nameGen;
    private final TypeRegistry types;
    
    public EnvironmentGlobal(final IZenCompileEnvironment environment, final Map<String, byte[]> classes, final ClassNameGenerator nameGen) {
        this.environment = environment;
        this.errors = environment.getErrorLogger();
        this.classes = classes;
        this.nameGen = nameGen;
        this.types = environment.getTypeRegistry();
        this.local = new HashMap<String, IZenSymbol>();
    }
    
    public IZenCompileEnvironment getCompileEnvironment() {
        return this.environment;
    }
    
    @Override
    public ZenType getType(final Type type) {
        return this.types.getType(type);
    }
    
    @Override
    public boolean containsClass(final String name) {
        return this.classes.containsKey(name);
    }
    
    @Override
    public void putClass(final String name, final byte[] data) {
        this.classes.put(name, data);
    }
    
    @Override
    public ClassNameGenerator getClassNameGenerator() {
        return this.nameGen;
    }
    
    @Override
    public String makeClassName() {
        return this.nameGen.generate();
    }
    
    @Override
    public String makeClassNameWithMiddleName(final String middleName) {
        return this.nameGen.generateWithMiddleName(middleName);
    }
    
    @Override
    public TypeExpansion getExpansion(final String type) {
        return this.environment.getExpansion(type);
    }
    
    @Override
    public void error(final ZenPosition position, final String message) {
        this.errors.error(position, message);
    }
    
    @Override
    public void warning(final ZenPosition position, final String message) {
        this.errors.warning(position, message);
    }
    
    @Override
    public void info(final ZenPosition position, final String message) {
        this.errors.info(position, message);
    }
    
    @Override
    public IZenCompileEnvironment getEnvironment() {
        return this.environment;
    }
    
    @Override
    public IPartialExpression getValue(final String name, final ZenPosition position) {
        if (this.local.containsKey(name)) {
            return this.local.get(name).instance(position);
        }
        final IZenSymbol symbol = this.environment.getGlobal(name);
        return (symbol == null) ? null : symbol.instance(position);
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
        return this.classes.keySet();
    }
    
    @Override
    public byte[] getClass(final String name) {
        return this.classes.get(name);
    }
    
    @Override
    public void error(final String message) {
        this.errors.error(message);
    }
    
    @Override
    public void error(final String message, final Throwable e) {
        this.errors.error(message, e);
    }
    
    @Override
    public void warning(final String message) {
        this.errors.warning(message);
    }
    
    @Override
    public void info(final String message) {
        this.errors.info(message);
    }
}
