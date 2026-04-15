// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands.dumpzscommand;

import stanhebben.zenscript.type.ZenType;
import java.util.Collection;
import stanhebben.zenscript.symbols.SymbolPackage;
import java.util.Iterator;
import crafttweaker.zenscript.IBracketHandler;
import stanhebben.zenscript.util.Pair;
import java.util.Set;
import stanhebben.zenscript.compiler.TypeRegistry;
import java.lang.reflect.Type;
import stanhebben.zenscript.dump.GSONDumpableSerializer;
import com.google.gson.GsonBuilder;
import stanhebben.zenscript.dump.types.DumpIJavaMethod;
import stanhebben.zenscript.dump.types.DumpZenTypeNative;
import stanhebben.zenscript.dump.types.DumpClassBase;
import stanhebben.zenscript.dump.types.DumpDummy;
import java.util.ArrayList;
import stanhebben.zenscript.dump.IDumpable;
import stanhebben.zenscript.dump.types.DumpZenType;
import crafttweaker.mc1120.commands.dumpzscommand.types.DumpBracketHandler;
import java.util.List;
import com.google.gson.Gson;

public class ZsDumpCollector
{
    private final transient Gson gson;
    private List<DumpBracketHandler> bracketHandlerDumps;
    private List<DumpZenType> zenTypeDumps;
    private List<IDumpable> rootDumps;
    
    public ZsDumpCollector() {
        this.bracketHandlerDumps = new ArrayList<DumpBracketHandler>();
        this.zenTypeDumps = new ArrayList<DumpZenType>();
        this.rootDumps = new ArrayList<IDumpable>();
        final Class<?>[] serializerClasses = { DumpDummy.class, DumpZenType.class, DumpClassBase.class, DumpBracketHandler.class, DumpZenTypeNative.class, DumpIJavaMethod.class };
        final GsonBuilder builder = new GsonBuilder().setPrettyPrinting();
        for (final Class<?> serializerClass : serializerClasses) {
            builder.registerTypeAdapter((Type)serializerClass, (Object)GSONDumpableSerializer.INSTANCE);
        }
        this.gson = builder.create();
    }
    
    void collectTypeRegistry(final TypeRegistry typeRegistry) {
        typeRegistry.getTypeMap().forEach((clazz, type) -> this.zenTypeDumps.add(type.asDumpedObject().get(0)));
    }
    
    void collectBracketHandlers(final Set<Pair<Integer, IBracketHandler>> bracketHandlers) {
        for (final Pair<Integer, IBracketHandler> bracketHandler : bracketHandlers) {
            this.bracketHandlerDumps.add(new DumpBracketHandler(bracketHandler.getValue(), bracketHandler.getKey()));
        }
    }
    
    void collectRoot(final SymbolPackage symbolPackage) {
        this.rootDumps.addAll(symbolPackage.asDumpedObject());
    }
    
    String toJson() {
        return this.gson.toJson((Object)this);
    }
}
