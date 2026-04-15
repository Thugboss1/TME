// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod;

import org.objectweb.asm.FieldVisitor;
import java.util.function.BiFunction;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.tree.FieldNode;
import java.util.Iterator;
import org.objectweb.asm.tree.MethodNode;
import java.util.HashMap;
import org.objectweb.asm.tree.ClassNode;
import java.util.Map;
import org.objectweb.asm.ClassVisitor;

public class AlternativelyParser extends ClassVisitor
{
    public Map<String, String> fieldReplacements;
    public Map<String, String> methodReplacements;
    private final ClassNode node;
    
    public AlternativelyParser(final int api, final ClassNode node) {
        super(api);
        this.fieldReplacements = new HashMap<String, String>();
        this.methodReplacements = new HashMap<String, String>();
        this.node = node;
    }
    
    public AlternativelyParser(final int api, final ClassNode node, final ClassVisitor next) {
        super(api, next);
        this.fieldReplacements = new HashMap<String, String>();
        this.methodReplacements = new HashMap<String, String>();
        this.node = node;
    }
    
    private boolean containsMethod(final String name, final String desc) {
        for (final MethodNode methodNode : this.node.methods) {
            if (name.equals(methodNode.name) && desc.equals(methodNode.desc)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean containsField(final String name, final String desc) {
        for (final FieldNode fieldNode : this.node.fields) {
            if (name.equals(fieldNode.name) && desc.equals(fieldNode.desc)) {
                return true;
            }
        }
        return false;
    }
    
    public MethodVisitor visitMethod(final int access, final String name, final String desc, final String signature, final String[] exceptions) {
        if (!this.containsMethod(name, desc)) {
            return new Method(this.api, name, desc, super.visitMethod(access, name, desc, signature, exceptions));
        }
        return super.visitMethod(access, name, desc, signature, exceptions);
    }
    
    public static class Annotation extends AnnotationVisitor
    {
        private final Map<String, String> targetMap;
        private final BiFunction<String, String, Boolean> verifier;
        private final String targetKey;
        private final String targetDesc;
        
        public Annotation(final int api, final Map<String, String> map, final BiFunction<String, String, Boolean> verifier, final String key, final String desc, final AnnotationVisitor next) {
            super(api, next);
            this.verifier = verifier;
            this.targetMap = map;
            this.targetKey = key;
            this.targetDesc = desc;
        }
        
        public void visit(final String name, final Object value) {
            if (value instanceof String[] && "value".equals(name)) {
                for (final String s : (String[])value) {
                    if (this.verifier.apply(s, this.targetDesc)) {
                        this.targetMap.put(this.targetKey, s);
                        return;
                    }
                }
            }
        }
    }
    
    public class Method extends MethodVisitor
    {
        private final String name;
        private final String desc;
        
        public Method(final int api, final String name, final String desc, final MethodVisitor mv) {
            super(api, mv);
            this.name = name;
            this.desc = desc;
        }
        
        public AnnotationVisitor visitAnnotation(final String desc, final boolean visible) {
            System.out.println(desc);
            return new Annotation(this.api, AlternativelyParser.this.methodReplacements, (x$0, x$1) -> {
                final Object this$0 = AlternativelyParser.this;
                return Boolean.valueOf(rec$.containsMethod(x$0, x$1));
            }, this.name, this.desc, super.visitAnnotation(desc, visible));
        }
    }
    
    public class Field extends FieldVisitor
    {
        private final String name;
        private final String desc;
        
        public Field(final int api, final String name, final String desc, final FieldVisitor mv) {
            super(api, mv);
            this.name = name;
            this.desc = desc;
        }
        
        public AnnotationVisitor visitAnnotation(final String desc, final boolean visible) {
            System.out.println(desc);
            return new Annotation(this.api, AlternativelyParser.this.fieldReplacements, (x$0, x$1) -> {
                final Object this$0 = AlternativelyParser.this;
                return Boolean.valueOf(rec$.containsField(x$0, x$1));
            }, this.name, this.desc, super.visitAnnotation(desc, visible));
        }
    }
}
