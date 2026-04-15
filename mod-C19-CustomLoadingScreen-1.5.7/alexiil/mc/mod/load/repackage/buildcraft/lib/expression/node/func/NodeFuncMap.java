// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.NodeInliningHelper;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IConstantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;
import java.util.Iterator;
import java.util.EnumMap;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableObject;
import java.util.Map;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncMap<K extends Enum<K>, V> implements INodeFunc.INodeFuncObject<V>
{
    private final Class<K> keyClass;
    private final Class<V> valueClass;
    private final Map<K, NodeVariableObject<V>> variableMap;
    private final NodeVariableObject<V> nullEntry;
    
    public NodeFuncMap(final Class<K> keyClass, final Class<V> valueClass) {
        this.keyClass = keyClass;
        this.valueClass = valueClass;
        this.variableMap = new EnumMap<K, NodeVariableObject<V>>(keyClass);
        for (final K enumKey : keyClass.getEnumConstants()) {
            this.variableMap.put(enumKey, new NodeVariableObject<V>("entry_" + enumKey.name(), valueClass));
        }
        this.nullEntry = new NodeVariableObject<V>("null_entry", valueClass);
    }
    
    public void putAll(final Map<K, V> map) {
        for (final Map.Entry<K, V> entry : map.entrySet()) {
            this.put(entry.getKey(), entry.getValue());
        }
    }
    
    public void putAll(final V value) {
        this.nullEntry.set(value);
        for (final K key : this.keyClass.getEnumConstants()) {
            this.put(key, value);
        }
    }
    
    public void put(final K key, final V value) {
        if (key == null) {
            this.nullEntry.set(value);
        }
        else {
            final IVariableNode.IVariableNodeObject<V> node = this.variableMap.get(key);
            if (node == null) {
                throw new IllegalArgumentException("Unknown enum key " + key + " for " + key.getClass());
            }
            node.set(value);
        }
    }
    
    public NodeVariableObject<V> get(final K key) {
        if (key == null) {
            return this.nullEntry;
        }
        final NodeVariableObject<V> node = this.variableMap.get(key);
        if (node == null) {
            throw new IllegalArgumentException("Unknown enum key " + key + " for " + key.getClass());
        }
        return node;
    }
    
    @Override
    public IExpressionNode.INodeObject<V> getNode(final INodeStack stack) throws InvalidExpressionException {
        return new Node(stack.popObject(this.keyClass));
    }
    
    @Override
    public Class<V> getType() {
        return this.valueClass;
    }
    
    private class Node implements IExpressionNode.INodeObject<V>, IDependantNode
    {
        private final IExpressionNode.INodeObject<K> input;
        static final /* synthetic */ boolean $assertionsDisabled;
        
        public Node(final IExpressionNode.INodeObject<K> input) {
            this.input = input;
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            visitor.dependOn((IExpressionNode)NodeFuncMap.this.nullEntry);
            visitor.dependOnNodes(NodeFuncMap.this.variableMap.values());
        }
        
        @Override
        public V evaluate() {
            return NodeFuncMap.this.get(this.input.evaluate()).evaluate();
        }
        
        @Override
        public Class<V> getType() {
            return NodeFuncMap.this.valueClass;
        }
        
        @Override
        public IExpressionNode.INodeObject<V> inline() {
            return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<V>)this, this.input, x$0 -> new Node(x$0), i -> {
                if (!Node.$assertionsDisabled && !(i instanceof IConstantNode)) {
                    throw new AssertionError();
                }
                else {
                    final K key = i.evaluate();
                    return NodeFuncMap.this.get(key).inline();
                }
            });
        }
    }
}
