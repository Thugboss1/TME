// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript;

import java.util.Set;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.type.ZenType;
import java.lang.reflect.Type;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.IZenCompileEnvironment;
import java.util.HashMap;
import java.util.ArrayList;
import crafttweaker.socket.SingleError;
import java.util.List;
import stanhebben.zenscript.compiler.ClassNameGenerator;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.util.Map;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;

public class CrTGlobalEnvironment implements IEnvironmentGlobal
{
    private final Map<String, byte[]> classes;
    private final Map<String, IZenSymbol> symbols;
    private final ClassNameGenerator generator;
    private List<SingleError> errors;
    
    public CrTGlobalEnvironment(final Map<String, byte[]> classes) {
        this(classes, "");
    }
    
    public CrTGlobalEnvironment(final Map<String, byte[]> classes, final String loaderMainName) {
        this.errors = new ArrayList<SingleError>();
        this.classes = classes;
        this.symbols = new HashMap<String, IZenSymbol>();
        this.generator = new ClassNameGenerator("ZenClass" + loaderMainName);
    }
    
    @Override
    public IZenCompileEnvironment getEnvironment() {
        return GlobalRegistry.getEnvironment();
    }
    
    @Override
    public TypeExpansion getExpansion(final String name) {
        return GlobalRegistry.getExpansions().get(name);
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
    public void putClass(final String name, final byte[] data) {
        this.classes.put(name, data);
    }
    
    @Override
    public IPartialExpression getValue(final String name, final ZenPosition position) {
        if (this.symbols.containsKey(name)) {
            return this.symbols.get(name).instance(position);
        }
        if (GlobalRegistry.getGlobals().containsKey(name)) {
            return GlobalRegistry.getGlobals().get(name).instance(position);
        }
        final IZenSymbol pkg = GlobalRegistry.getRoot().get(name);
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
    public ZenType getType(final Type type) {
        return GlobalRegistry.getTypes().getType(type);
    }
    
    @Override
    public void error(final ZenPosition position, final String message) {
        CraftTweakerAPI.logError(position.toString() + " > " + message);
        this.errors.add(new SingleError(position.getFileName(), position.getLine(), position.getLineOffset(), message, SingleError.Level.ERROR));
    }
    
    @Override
    public void warning(final ZenPosition position, final String message) {
        CraftTweakerAPI.logWarning(position.toString() + " > " + message);
        this.errors.add(new SingleError(position.getFileName(), position.getLine(), position.getLineOffset(), message, SingleError.Level.WARN));
    }
    
    @Override
    public void info(final ZenPosition position, final String message) {
        CraftTweakerAPI.logInfo(position.toString() + " > " + message);
        this.errors.add(new SingleError(position.getFileName(), position.getLine(), position.getLineOffset(), message, SingleError.Level.INFO));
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
        CraftTweakerAPI.logError(message);
    }
    
    @Override
    public void error(final String message, final Throwable e) {
        CraftTweakerAPI.logError(message, e);
    }
    
    @Override
    public void warning(final String message) {
        CraftTweakerAPI.logWarning(message);
    }
    
    @Override
    public void info(final String message) {
        CraftTweakerAPI.logInfo(message);
    }
    
    public void clear() {
        this.errors.clear();
    }
    
    public List<SingleError> getErrors() {
        return this.errors;
    }
}
