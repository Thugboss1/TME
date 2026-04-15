// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.util.asm;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;

public abstract class ElementNode<TNode>
{
    private final ClassNode owner;
    
    protected ElementNode(final ClassNode owner) {
        this.owner = owner;
    }
    
    public boolean isMethod() {
        return false;
    }
    
    public boolean isField() {
        return false;
    }
    
    public MethodNode getMethod() {
        return null;
    }
    
    public FieldNode getField() {
        return null;
    }
    
    public ClassNode getOwner() {
        return this.owner;
    }
    
    public String getOwnerName() {
        return (this.owner != null) ? this.owner.name : null;
    }
    
    public abstract String getName();
    
    public abstract String getDesc();
    
    public abstract String getSignature();
    
    public abstract TNode get();
    
    public static ElementNode<MethodNode> of(final ClassNode owner, final MethodNode method) {
        return new ElementNodeMethod(owner, method);
    }
    
    public static ElementNode<FieldNode> of(final ClassNode owner, final FieldNode field) {
        return new ElementNodeField(owner, field);
    }
    
    public static <TNode> ElementNode<TNode> of(final ClassNode owner, final TNode node) {
        if (node instanceof MethodNode) {
            return (ElementNode<TNode>)new ElementNodeMethod(owner, (MethodNode)node);
        }
        if (node instanceof FieldNode) {
            return (ElementNode<TNode>)new ElementNodeField(owner, (FieldNode)node);
        }
        throw new IllegalArgumentException("Could not create ElementNode for unknown node type: " + node.getClass().getName());
    }
    
    public static <TNode> List<ElementNode<TNode>> listOf(final ClassNode owner, final List<TNode> list) {
        final List<ElementNode<TNode>> nodes = new ArrayList<ElementNode<TNode>>();
        for (final TNode node : list) {
            nodes.add(of(owner, node));
        }
        return nodes;
    }
    
    public static List<ElementNode<FieldNode>> fieldList(final ClassNode owner) {
        final List<ElementNode<FieldNode>> fields = new ArrayList<ElementNode<FieldNode>>();
        for (final FieldNode field : owner.fields) {
            fields.add(new ElementNodeField(owner, field));
        }
        return fields;
    }
    
    public static List<ElementNode<MethodNode>> methodList(final ClassNode owner) {
        final List<ElementNode<MethodNode>> methods = new ArrayList<ElementNode<MethodNode>>();
        for (final MethodNode method : owner.methods) {
            methods.add(new ElementNodeMethod(owner, method));
        }
        return methods;
    }
    
    static class ElementNodeMethod extends ElementNode<MethodNode>
    {
        private MethodNode method;
        
        ElementNodeMethod(final ClassNode owner, final MethodNode method) {
            super(owner);
            this.method = method;
        }
        
        @Override
        public boolean isMethod() {
            return true;
        }
        
        @Override
        public MethodNode getMethod() {
            return this.method;
        }
        
        @Override
        public String getName() {
            return this.method.name;
        }
        
        @Override
        public String getDesc() {
            return this.method.desc;
        }
        
        @Override
        public String getSignature() {
            return this.method.signature;
        }
        
        @Override
        public MethodNode get() {
            return this.method;
        }
        
        @Override
        public String toString() {
            return String.format("MethodElement[%s%s]", this.method.name, this.method.desc);
        }
    }
    
    static class ElementNodeField extends ElementNode<FieldNode>
    {
        private FieldNode field;
        
        ElementNodeField(final ClassNode owner, final FieldNode field) {
            super(owner);
            this.field = field;
        }
        
        @Override
        public boolean isField() {
            return true;
        }
        
        @Override
        public FieldNode getField() {
            return this.field;
        }
        
        @Override
        public String getName() {
            return this.field.name;
        }
        
        @Override
        public String getDesc() {
            return this.field.desc;
        }
        
        @Override
        public String getSignature() {
            return this.field.signature;
        }
        
        @Override
        public FieldNode get() {
            return this.field;
        }
        
        @Override
        public String toString() {
            return String.format("FieldElement[%s:%s]", this.field.name, this.field.desc);
        }
    }
}
