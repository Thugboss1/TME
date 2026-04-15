// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.hooklib.asm;

import org.objectweb.asm.MethodVisitor;
import java.util.List;
import java.util.Collections;
import org.objectweb.asm.Type;
import java.util.ArrayList;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import java.io.IOException;
import org.apache.commons.io.IOUtils;
import java.lang.reflect.Method;

public class ClassMetadataReader
{
    private static Method m;
    
    public byte[] getClassData(final String className) throws IOException {
        final String classResourceName = '/' + className.replace('.', '/') + ".class";
        return IOUtils.toByteArray(ClassMetadataReader.class.getResourceAsStream(classResourceName));
    }
    
    public void acceptVisitor(final byte[] classData, final ClassVisitor visitor) {
        new ClassReader(classData).accept(visitor, 0);
    }
    
    public void acceptVisitor(final String className, final ClassVisitor visitor) throws IOException {
        this.acceptVisitor(this.getClassData(className), visitor);
    }
    
    public MethodReference findVirtualMethod(final String owner, final String name, final String desc) {
        final ArrayList<String> superClasses = this.getSuperClasses(owner);
        for (int i = superClasses.size() - 1; i > 0; --i) {
            final String className = superClasses.get(i);
            final MethodReference methodReference = this.getMethodReference(className, name, desc);
            if (methodReference != null) {
                System.out.println("found virtual method: " + methodReference);
                return methodReference;
            }
        }
        return null;
    }
    
    private MethodReference getMethodReference(final String type, final String methodName, final String desc) {
        try {
            return this.getMethodReferenceASM(type, methodName, desc);
        }
        catch (final Exception e) {
            return this.getMethodReferenceReflect(type, methodName, desc);
        }
    }
    
    protected MethodReference getMethodReferenceASM(final String type, final String methodName, final String desc) throws IOException {
        final FindMethodClassVisitor cv = new FindMethodClassVisitor(methodName, desc);
        this.acceptVisitor(type, cv);
        if (cv.found) {
            return new MethodReference(type, cv.targetName, cv.targetDesc);
        }
        return null;
    }
    
    protected MethodReference getMethodReferenceReflect(final String type, final String methodName, final String desc) {
        final Class loadedClass = this.getLoadedClass(type);
        if (loadedClass != null) {
            for (final Method m : loadedClass.getDeclaredMethods()) {
                if (this.checkSameMethod(methodName, desc, m.getName(), Type.getMethodDescriptor(m))) {
                    return new MethodReference(type, m.getName(), Type.getMethodDescriptor(m));
                }
            }
        }
        return null;
    }
    
    protected boolean checkSameMethod(final String sourceName, final String sourceDesc, final String targetName, final String targetDesc) {
        return sourceName.equals(targetName) && sourceDesc.equals(targetDesc);
    }
    
    public ArrayList<String> getSuperClasses(String type) {
        final ArrayList<String> superclasses = new ArrayList<String>(1);
        superclasses.add(type);
        while ((type = this.getSuperClass(type)) != null) {
            superclasses.add(type);
        }
        Collections.reverse(superclasses);
        return superclasses;
    }
    
    private Class getLoadedClass(final String type) {
        if (ClassMetadataReader.m != null) {
            try {
                final ClassLoader classLoader = ClassMetadataReader.class.getClassLoader();
                return (Class)ClassMetadataReader.m.invoke(classLoader, type.replace('/', '.'));
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
    
    public String getSuperClass(final String type) {
        try {
            return this.getSuperClassASM(type);
        }
        catch (final Exception e) {
            return this.getSuperClassReflect(type);
        }
    }
    
    protected String getSuperClassASM(final String type) throws IOException {
        final CheckSuperClassVisitor cv = new CheckSuperClassVisitor();
        this.acceptVisitor(type, cv);
        return cv.superClassName;
    }
    
    protected String getSuperClassReflect(final String type) {
        final Class loadedClass = this.getLoadedClass(type);
        if (loadedClass == null) {
            return "java/lang/Object";
        }
        if (loadedClass.getSuperclass() == null) {
            return null;
        }
        return loadedClass.getSuperclass().getName().replace('.', '/');
    }
    
    static {
        try {
            (ClassMetadataReader.m = ClassLoader.class.getDeclaredMethod("findLoadedClass", String.class)).setAccessible(true);
        }
        catch (final NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
    
    private class CheckSuperClassVisitor extends ClassVisitor
    {
        String superClassName;
        
        public CheckSuperClassVisitor() {
            super(327680);
        }
        
        public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
            this.superClassName = superName;
        }
    }
    
    protected class FindMethodClassVisitor extends ClassVisitor
    {
        public String targetName;
        public String targetDesc;
        public boolean found;
        
        public FindMethodClassVisitor(final String name, final String desc) {
            super(327680);
            this.targetName = name;
            this.targetDesc = desc;
        }
        
        public MethodVisitor visitMethod(final int access, final String name, final String desc, final String signature, final String[] exceptions) {
            System.out.println("visiting " + name + "#" + desc);
            if ((access & 0x2) == 0x0 && ClassMetadataReader.this.checkSameMethod(name, desc, this.targetName, this.targetDesc)) {
                this.found = true;
                this.targetName = name;
                this.targetDesc = desc;
            }
            return null;
        }
    }
    
    public static class MethodReference
    {
        public final String owner;
        public final String name;
        public final String desc;
        
        public MethodReference(final String owner, final String name, final String desc) {
            this.owner = owner;
            this.name = name;
            this.desc = desc;
        }
        
        public Type getType() {
            return Type.getMethodType(this.desc);
        }
        
        @Override
        public String toString() {
            return "MethodReference{owner='" + this.owner + '\'' + ", name='" + this.name + '\'' + ", desc='" + this.desc + '\'' + '}';
        }
    }
}
