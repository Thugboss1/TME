// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.patchy;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.ArrayList;
import com.google.common.collect.HashBasedTable;
import java.util.HashMap;
import java.util.List;
import com.google.common.collect.Table;
import java.util.Map;
import net.minecraft.launchwrapper.IClassTransformer;

public class Patchy implements IClassTransformer
{
    private final Map<Class, TransformerHandler> handlerMap;
    private final Table<String, Class, List<Object>> localTransformers;
    private final Map<Class, List<Object>> globalTransformers;
    private final List<String> activeTransformers;
    
    public Patchy() {
        this.handlerMap = new HashMap<Class, TransformerHandler>();
        this.localTransformers = (Table<String, Class, List<Object>>)HashBasedTable.create();
        this.globalTransformers = new HashMap<Class, List<Object>>();
        this.activeTransformers = new ArrayList<String>();
    }
    
    public void addTransformerId(final String id) {
        this.activeTransformers.add(id);
    }
    
    public <T> void registerHandler(final Class<T> cls, final TransformerHandler<T> handler) {
        this.handlerMap.put(cls, handler);
    }
    
    public <T> TransformerHandler<T> getHandler(final Class<T> cls) {
        return this.handlerMap.get(cls);
    }
    
    private byte[] transformWithMap(byte[] data, final Map<Class, List<Object>> map) {
        if (map != null) {
            for (final Class c : map.keySet()) {
                final TransformerHandler handler = this.handlerMap.get(c);
                data = handler.process(data, map.get(c));
            }
        }
        return data;
    }
    
    public byte[] transform(final String name, final String transformedName, byte[] basicClass) {
        if (basicClass == null) {
            return null;
        }
        basicClass = this.transformWithMap(basicClass, this.globalTransformers);
        basicClass = this.transformWithMap(basicClass, this.localTransformers.row((Object)transformedName));
        return basicClass;
    }
    
     <T> void registerGlobalTransformer(final Class<T> type, final TransformerFunction<T> function) {
        if (!this.globalTransformers.containsKey(type)) {
            this.globalTransformers.put(type, Lists.newArrayList(new Object[] { function }));
        }
        else {
            this.globalTransformers.get(type).add(function);
        }
    }
    
     <T> void registerLocalTransformer(final String s, final Class<T> type, final TransformerFunction<T> function) {
        if (!this.localTransformers.contains((Object)s, (Object)type)) {
            this.localTransformers.put((Object)s, (Object)type, (Object)Lists.newArrayList(new Object[] { function }));
        }
        else {
            ((List)this.localTransformers.get((Object)s, (Object)type)).add(function);
        }
    }
}
