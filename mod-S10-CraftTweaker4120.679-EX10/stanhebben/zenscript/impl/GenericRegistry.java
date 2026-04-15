// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.impl;

import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import java.lang.reflect.Field;
import stanhebben.zenscript.symbols.SymbolJavaStaticField;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.symbols.SymbolJavaStaticMethod;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.symbols.SymbolType;
import stanhebben.zenscript.type.ZenTypeNative;
import java.util.Iterator;
import java.lang.annotation.Annotation;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.annotations.ZenExpansion;
import java.util.TreeSet;
import java.util.Comparator;
import java.util.HashMap;
import stanhebben.zenscript.IZenLogger;
import stanhebben.zenscript.IZenErrorLogger;
import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.symbols.SymbolPackage;
import stanhebben.zenscript.compiler.TypeRegistry;
import stanhebben.zenscript.util.Pair;
import java.util.Set;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.util.Map;
import stanhebben.zenscript.IZenCompileEnvironment;
import stanhebben.zenscript.IZenRegistry;

public class GenericRegistry implements IZenRegistry
{
    private IZenCompileEnvironment compileEnvironment;
    private Map<String, IZenSymbol> globals;
    private Set<Pair<Integer, IBracketHandler>> bracketHandlers;
    private TypeRegistry types;
    private SymbolPackage root;
    private Map<String, TypeExpansion> expansions;
    private IZenErrorLogger errorLogger;
    private IZenLogger logger;
    
    public GenericRegistry(final IZenCompileEnvironment compileEnvironment, final IZenErrorLogger errorLogger) {
        this.globals = new HashMap<String, IZenSymbol>();
        this.bracketHandlers = new TreeSet<Pair<Integer, IBracketHandler>>(Comparator.comparingInt(Pair::getKey).thenComparing(o -> o.getValue().getClass().getName()));
        this.types = new TypeRegistry();
        this.root = new SymbolPackage("<root>");
        this.expansions = new HashMap<String, TypeExpansion>();
        this.logger = new GenericLogger();
        this.compileEnvironment = compileEnvironment;
        this.errorLogger = errorLogger;
        this.compileEnvironment.setRegistry(this);
    }
    
    @Override
    public void registerGlobal(final String name, final IZenSymbol symbol) {
        if (this.globals.containsKey(name)) {
            throw new IllegalArgumentException("symbol already exists: " + name);
        }
        this.globals.put(name, symbol);
    }
    
    @Override
    public void registerExpansion(final Class<?> cls) {
        try {
            for (final Annotation annotation : cls.getAnnotations()) {
                if (annotation instanceof ZenExpansion) {
                    final ZenExpansion eAnnotation = (ZenExpansion)annotation;
                    if (!this.expansions.containsKey(eAnnotation.value())) {
                        this.expansions.put(eAnnotation.value(), new TypeExpansion(eAnnotation.value()));
                    }
                    this.expansions.get(eAnnotation.value()).expand(cls, this.types);
                }
            }
        }
        catch (final Throwable ex) {
            ex.printStackTrace();
        }
    }
    
    @Override
    public void registerBracketHandler(final IBracketHandler handler) {
        int prio = 10;
        if (handler.getClass().getAnnotation(BracketHandler.class) != null) {
            prio = handler.getClass().getAnnotation(BracketHandler.class).priority();
        }
        else {
            this.getLogger().info(handler.getClass().getName() + " is missing a BracketHandler annotation, setting the priority to " + prio);
        }
        this.bracketHandlers.add(new Pair<Integer, IBracketHandler>(prio, handler));
    }
    
    @Override
    public void removeBracketHandler(final IBracketHandler handler) {
        Pair<Integer, IBracketHandler> prioPair = null;
        for (final Pair<Integer, IBracketHandler> pair : this.bracketHandlers) {
            if (pair.getValue().equals(handler)) {
                prioPair = pair;
            }
        }
        this.bracketHandlers.remove(prioPair);
    }
    
    @Override
    public void registerNativeClass(final Class<?> cls) {
        try {
            final ZenTypeNative type = new ZenTypeNative(cls);
            type.complete(this.types);
            this.root.put(type.getName(), new SymbolType(type), this.errorLogger);
        }
        catch (final Throwable ex) {
            ex.printStackTrace();
        }
    }
    
    @Override
    public IZenSymbol getStaticFunction(final Class cls, final String name, final Class... arguments) {
        final IJavaMethod method = JavaMethod.get(this.types, cls, name, arguments);
        return new SymbolJavaStaticMethod(method);
    }
    
    @Override
    public IZenSymbol getStaticField(final Class cls, final String name) {
        try {
            final Field field = cls.getDeclaredField(name);
            return new SymbolJavaStaticField(cls, field, this.types);
        }
        catch (final NoSuchFieldException | SecurityException ex) {
            this.getLogger().error("Unable to get static field: " + name + " from class " + cls.getName(), ex);
            return null;
        }
    }
    
    @Override
    public IZenSymbol resolveBracket(final IEnvironmentGlobal environment, final List<Token> tokens) {
        for (final Pair<Integer, IBracketHandler> pair : this.bracketHandlers) {
            final IZenSymbol symbol = pair.getValue().resolve(environment, tokens);
            if (symbol != null) {
                return symbol;
            }
        }
        return null;
    }
    
    @Override
    public IEnvironmentGlobal makeGlobalEnvironment(final Map<String, byte[]> classes) {
        return new GenericGlobalEnvironment(classes, this);
    }
    
    @Override
    public IZenCompileEnvironment getCompileEnvironment() {
        return this.compileEnvironment;
    }
    
    @Override
    public Map<String, IZenSymbol> getGlobals() {
        return this.globals;
    }
    
    @Override
    public Set<Pair<Integer, IBracketHandler>> getBracketHandlers() {
        return this.bracketHandlers;
    }
    
    @Override
    public TypeRegistry getTypes() {
        return this.types;
    }
    
    @Override
    public SymbolPackage getRoot() {
        return this.root;
    }
    
    @Override
    public Map<String, TypeExpansion> getExpansions() {
        return this.expansions;
    }
    
    @Override
    public void setCompileEnvironment(final IZenCompileEnvironment compileEnvironment) {
        this.compileEnvironment = compileEnvironment;
    }
    
    @Override
    public void setGlobals(final Map<String, IZenSymbol> globals) {
        this.globals = globals;
    }
    
    @Override
    public void setBracketHandlers(final Set<Pair<Integer, IBracketHandler>> bracketHandlers) {
        this.bracketHandlers = bracketHandlers;
    }
    
    @Override
    public void setTypes(final TypeRegistry types) {
        this.types = types;
    }
    
    @Override
    public void setRoot(final SymbolPackage root) {
        this.root = root;
    }
    
    @Override
    public void setExpansions(final Map<String, TypeExpansion> expansions) {
        this.expansions = expansions;
    }
    
    @Override
    public IZenErrorLogger getErrorLogger() {
        return this.errorLogger;
    }
    
    @Override
    public void setErrorLogger(final IZenErrorLogger errorLogger) {
        this.errorLogger = errorLogger;
    }
    
    @Override
    public IZenLogger getLogger() {
        return this.logger;
    }
    
    @Override
    public void setLogger(final IZenLogger logger) {
        this.logger = logger;
    }
}
