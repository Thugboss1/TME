// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.info;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableObject;
import java.util.HashMap;
import java.util.Map;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;

public class ContextInfo
{
    public final FunctionContext fnCtx;
    public final Map<String, VariableInfo<?>> variables;
    
    public ContextInfo(final FunctionContext fnCtx) {
        this.variables = new HashMap<String, VariableInfo<?>>();
        this.fnCtx = fnCtx;
    }
    
    public <T> VariableInfo.VariableInfoObject<T> createInfoObject(final NodeVariableObject<T> node) {
        final VariableInfo.VariableInfoObject<T> info = new VariableInfo.VariableInfoObject<T>(node);
        this.variables.put(node.name, info);
        return info;
    }
    
    public VariableInfo.VariableInfoObject<?> getInfoObject(final String name) {
        final VariableInfo<?> info = this.variables.get(name);
        if (info instanceof VariableInfo.VariableInfoObject) {
            return (VariableInfo.VariableInfoObject)info;
        }
        return null;
    }
    
    public VariableInfo.VariableInfoDouble createInfoDouble(final NodeVariableDouble node) {
        final VariableInfo.VariableInfoDouble info = new VariableInfo.VariableInfoDouble(node);
        this.variables.put(node.name, info);
        return info;
    }
    
    public VariableInfo.VariableInfoDouble getInfoDouble(final String name) {
        final VariableInfo<?> info = this.variables.get(name);
        if (info instanceof VariableInfo.VariableInfoDouble) {
            return (VariableInfo.VariableInfoDouble)info;
        }
        return null;
    }
    
    public VariableInfo.VariableInfoLong createInfoLong(final NodeVariableLong node) {
        final VariableInfo.VariableInfoLong info = new VariableInfo.VariableInfoLong(node);
        this.variables.put(node.name, info);
        return info;
    }
    
    public VariableInfo.VariableInfoLong getInfoLong(final String name) {
        final VariableInfo<?> info = this.variables.get(name);
        if (info instanceof VariableInfo.VariableInfoLong) {
            return (VariableInfo.VariableInfoLong)info;
        }
        return null;
    }
    
    public VariableInfo.VariableInfoBoolean createInfoBoolean(final NodeVariableBoolean node) {
        final VariableInfo.VariableInfoBoolean info = new VariableInfo.VariableInfoBoolean(node);
        this.variables.put(node.name, info);
        return info;
    }
    
    public VariableInfo.VariableInfoBoolean getInfoBoolean(final String name) {
        final VariableInfo<?> info = this.variables.get(name);
        if (info instanceof VariableInfo.VariableInfoBoolean) {
            return (VariableInfo.VariableInfoBoolean)info;
        }
        return null;
    }
}
