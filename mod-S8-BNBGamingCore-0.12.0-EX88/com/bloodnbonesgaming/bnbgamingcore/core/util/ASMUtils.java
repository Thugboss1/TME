// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.util;

import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.InsnList;
import java.io.IOException;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ObfHelper;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ASMHelper;
import java.util.Arrays;
import org.objectweb.asm.ClassReader;
import java.util.List;
import java.util.ArrayList;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.FieldNode;
import java.util.Iterator;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;

public class ASMUtils
{
    public static boolean doesClassEqualOrExtend(final String className, final ObfNameHelper.Classes clazz, final byte[] basicClass) {
        return doesClassEqual(className, clazz) || ClassExtensionHelper.doesClassExtend(className, clazz.getInternalName(), basicClass);
    }
    
    public static boolean doesClassEqual(final String className, final ObfNameHelper.Classes clazz) {
        return className.equals(clazz.getName());
    }
    
    public static MethodNode findMethodNodeOfClass(final ClassNode classNode, final String methodName, final String methodDesc) {
        for (final MethodNode method : classNode.methods) {
            if (method.name.equals(methodName) && (methodDesc == null || method.desc.equals(methodDesc))) {
                return method;
            }
        }
        return null;
    }
    
    public static FieldNode findFieldNodeOfClass(final ClassNode classNode, final String fieldName, final String fieldDesc) {
        for (final FieldNode field : classNode.fields) {
            if ((fieldName == null || field.name.equals(fieldName)) && (fieldDesc == null || field.desc.equals(fieldDesc))) {
                return field;
            }
        }
        return null;
    }
    
    public static boolean addAnnotationToField(final ClassNode classNode, final String fieldName, final String fieldDesc, final Class annotationClass, final Object... annotationFields) {
        final FieldNode fieldNode = findFieldNodeOfClass(classNode, fieldName, fieldDesc);
        if (fieldNode == null) {
            return false;
        }
        final AnnotationNode annotation = new AnnotationNode(Type.getDescriptor(annotationClass));
        final List<Object> values = new ArrayList<Object>();
        for (int i = 0; i < annotationFields.length; ++i) {
            values.add(i, annotationFields[i]);
        }
        annotation.values = values;
        if (fieldNode.visibleAnnotations == null) {
            final List<AnnotationNode> annotationList = new ArrayList<AnnotationNode>();
            annotationList.add(annotation);
            fieldNode.visibleAnnotations = annotationList;
        }
        else {
            fieldNode.visibleAnnotations.add(annotation);
        }
        return true;
    }
    
    public static boolean makeFieldTransient(final ClassNode classNode, final String fieldName, final String fieldDesc) {
        final FieldNode field = findFieldNodeOfClass(classNode, fieldName, fieldDesc);
        if (field == null) {
            return false;
        }
        field.access |= 0x80;
        return true;
    }
    
    public static boolean doesClassImplement(final ClassReader classReader, final String targetInterfaceInternalClassName) {
        final List<String> immediateInterfaces = Arrays.asList(classReader.getInterfaces());
        for (final String immediateInterface : immediateInterfaces) {
            if (immediateInterface.equals(targetInterfaceInternalClassName)) {
                return true;
            }
        }
        try {
            if (ASMHelper.classHasSuper(classReader)) {
                return doesClassImplement(ASMHelper.getClassReaderForClassName(ObfHelper.getInternalClassName(classReader.getSuperName())), targetInterfaceInternalClassName);
            }
        }
        catch (final IOException ex) {}
        return false;
    }
    
    public static LabelNode findLabelNode(final InsnList instructions, final int count) {
        final Iterator<AbstractInsnNode> iterator = instructions.iterator();
        int i = 0;
        while (iterator.hasNext()) {
            final AbstractInsnNode node = iterator.next();
            if (node.getType() == 8 && i++ == count) {
                return (LabelNode)node;
            }
        }
        return null;
    }
    
    public static LabelNode findPreviousLabelNode(final AbstractInsnNode start) {
        for (AbstractInsnNode node = start; node != null; node = node.getPrevious()) {
            if (node.getType() == 8) {
                return (LabelNode)node;
            }
        }
        return null;
    }
}
