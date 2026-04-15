// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.transformer;

import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import java.util.ArrayList;
import net.minecraft.launchwrapper.IClassTransformer;

public abstract class CreativeTransformer implements IClassTransformer
{
    public final String modid;
    private final ArrayList<Transformer> transformers;
    
    public CreativeTransformer(final String modid) {
        this.transformers = new ArrayList<Transformer>();
        this.modid = modid;
        this.initTransformers();
    }
    
    protected abstract void initTransformers();
    
    protected void addTransformer(final Transformer transformer) {
        this.transformers.add(transformer);
    }
    
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (name.contains("com.creativemd")) {
            return basicClass;
        }
        return this.transform(transformedName, basicClass);
    }
    
    public byte[] transform(final String name, byte[] basicClass) {
        for (int i = 0; i < this.transformers.size(); ++i) {
            if (this.transformers.get(i).is(name)) {
                final ClassNode classNode = new ClassNode();
                final ClassReader classReader = new ClassReader(basicClass);
                classReader.accept((ClassVisitor)classNode, 0);
                this.transformers.get(i).transform(classNode);
                final ClassWriter writer = new ClassWriter(3);
                classNode.accept((ClassVisitor)writer);
                basicClass = writer.toByteArray();
                System.out.println("[" + this.modid + "] Patched " + this.transformers.get(i).className + " ...");
                this.transformers.get(i).done();
            }
            else {}
        }
        return basicClass;
    }
}
