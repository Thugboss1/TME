// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.nashorn;

import java.util.Iterator;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import jdk.nashorn.api.scripting.ScriptObjectMirror;
import com.zeitheron.hammercore.utils.java.itf.IArgumentFunction;
import javax.script.ScriptException;
import javax.script.ScriptEngineManager;
import javax.script.ScriptEngine;
import javax.script.Invocable;

public class JSScript
{
    private final JSSource sourceUnmodified;
    protected final Invocable root;
    protected final ScriptEngine engine;
    
    public JSScript(final JSSource source) throws ScriptException {
        this.sourceUnmodified = source;
        (this.engine = new ScriptEngineManager(null).getEngineByName("nashorn")).eval(this.handlePreprocessing(this.getSource()).read());
        this.root = (Invocable)this.engine;
    }
    
    public IArgumentFunction getFunction(final String name) {
        final Object o = this.engine.get(name);
        if (o instanceof ScriptObjectMirror) {
            final ScriptObjectMirror mirror = (ScriptObjectMirror)o;
            if (mirror.isFunction()) {
                return args -> toJava(mirror.call(mirror, args));
            }
        }
        return null;
    }
    
    public JSCallbackInfo callFunction(final String name, final Object... arguments) {
        final Object o = this.engine.get(name);
        if (o instanceof ScriptObjectMirror) {
            final ScriptObjectMirror mirror = (ScriptObjectMirror)o;
            if (!mirror.isFunction()) {
                return new JSCallbackInfo(false, false, new NoSuchMethodException(name));
            }
            try {
                return new JSCallbackInfo(toJava(mirror.call(mirror, arguments)));
            }
            catch (final Throwable e) {
                return new JSCallbackInfo(true, false, e);
            }
        }
        return new JSCallbackInfo(false, false, new NoSuchMethodException(name));
    }
    
    public static Object toJava(final Object jsObj) {
        if (!(jsObj instanceof ScriptObjectMirror)) {
            return jsObj;
        }
        final ScriptObjectMirror js = (ScriptObjectMirror)jsObj;
        if (js.isFunction()) {
            return args -> toJava(js.call(js, args));
        }
        if (js.isArray()) {
            final List<Object> list = new ArrayList<Object>();
            for (final Map.Entry<String, Object> entry : js.entrySet()) {
                list.add(toJava(entry.getValue()));
            }
            return list;
        }
        final Map<String, Object> map = new HashMap<String, Object>();
        for (final Map.Entry<String, Object> entry : js.entrySet()) {
            map.put(entry.getKey(), toJava(entry.getValue()));
        }
        return map;
    }
    
    protected JSSource handlePreprocessing(final JSSource src) {
        return src;
    }
    
    public final JSSource getSource() {
        return this.sourceUnmodified.copy();
    }
}
