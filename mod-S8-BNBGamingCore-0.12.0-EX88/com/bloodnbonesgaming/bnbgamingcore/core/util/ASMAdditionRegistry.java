// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.util;

import java.util.HashMap;
import java.util.ArrayList;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.FieldNode;
import java.util.List;
import java.util.Map;

public abstract class ASMAdditionRegistry
{
    private static final Map<String, List<FieldNode>> fieldAdditions;
    private static final Map<String, List<MethodNode>> methodAdditions;
    private static final Map<String, ASMAdditionRegistryWrapper> wrappers;
    
    public boolean registerFieldAddition(String clazz, final FieldNode node) {
        clazz = clazz.replace('.', '/');
        if (!ASMAdditionRegistry.fieldAdditions.containsKey(clazz)) {
            ASMAdditionRegistry.fieldAdditions.put(clazz, new ArrayList<FieldNode>());
        }
        return ASMAdditionRegistry.fieldAdditions.get(clazz).add(node);
    }
    
    public boolean registerMethodAddition(String clazz, final MethodNode node) {
        clazz = clazz.replace('.', '/');
        if (!ASMAdditionRegistry.methodAdditions.containsKey(clazz)) {
            ASMAdditionRegistry.methodAdditions.put(clazz, new ArrayList<MethodNode>());
        }
        return ASMAdditionRegistry.methodAdditions.get(clazz).add(node);
    }
    
    public abstract String getWrapString();
    
    public static ASMAdditionRegistryWrapper getWrapper(final String id) {
        if (!ASMAdditionRegistry.wrappers.containsKey(id)) {
            ASMAdditionRegistry.wrappers.put(id, new ASMAdditionRegistryWrapper(id));
        }
        return ASMAdditionRegistry.wrappers.get(id);
    }
    
    public static Map<String, List<FieldNode>> getFieldAdditions() {
        return new HashMap<String, List<FieldNode>>(ASMAdditionRegistry.fieldAdditions);
    }
    
    public static Map<String, List<MethodNode>> getMethodAdditions() {
        return new HashMap<String, List<MethodNode>>(ASMAdditionRegistry.methodAdditions);
    }
    
    static {
        fieldAdditions = new HashMap<String, List<FieldNode>>();
        methodAdditions = new HashMap<String, List<MethodNode>>();
        wrappers = new HashMap<String, ASMAdditionRegistryWrapper>();
    }
    
    public static class ASMAdditionRegistryWrapper extends ASMAdditionRegistry
    {
        private final String wrap;
        private final Map<String, List<FieldNode>> fieldAdditions;
        private final Map<String, List<MethodNode>> methodAdditions;
        
        private ASMAdditionRegistryWrapper(final String wrappedName) {
            this.fieldAdditions = new HashMap<String, List<FieldNode>>();
            this.methodAdditions = new HashMap<String, List<MethodNode>>();
            this.wrap = wrappedName;
        }
        
        @Override
        public boolean registerFieldAddition(String clazz, final FieldNode node) {
            node.name = this.wrap + node.name;
            clazz = clazz.replace('.', '/');
            if (!this.fieldAdditions.containsKey(clazz)) {
                this.fieldAdditions.put(clazz, new ArrayList<FieldNode>());
            }
            this.fieldAdditions.get(clazz).add(node);
            return super.registerFieldAddition(clazz, node);
        }
        
        @Override
        public boolean registerMethodAddition(String clazz, final MethodNode node) {
            node.name = this.wrap + node.name;
            clazz = clazz.replace('.', '/');
            if (!this.methodAdditions.containsKey(clazz)) {
                this.methodAdditions.put(clazz, new ArrayList<MethodNode>());
            }
            this.methodAdditions.get(clazz).add(node);
            return super.registerMethodAddition(clazz, node);
        }
        
        @Override
        public String getWrapString() {
            return this.wrap;
        }
        
        public Map<String, List<FieldNode>> getWrapperFieldAdditions() {
            return new HashMap<String, List<FieldNode>>(this.fieldAdditions);
        }
        
        public Map<String, List<MethodNode>> getWrapperMethodAdditions() {
            return new HashMap<String, List<MethodNode>>(this.methodAdditions);
        }
    }
}
