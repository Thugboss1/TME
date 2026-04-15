// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.hooklib.minecraft;

import net.minecraft.launchwrapper.LaunchClassLoader;
import net.minecraftforge.fml.common.asm.transformers.DeobfuscationTransformer;
import net.minecraftforge.fml.common.asm.transformers.deobf.FMLDeobfuscatingRemapper;
import net.minecraft.launchwrapper.Launch;
import org.objectweb.asm.ClassVisitor;
import java.io.IOException;
import java.lang.reflect.Method;
import com.zuxelus.hooklib.asm.ClassMetadataReader;

public class DeobfuscationMetadataReader extends ClassMetadataReader
{
    private static Method runTransformers;
    
    @Override
    public byte[] getClassData(final String className) throws IOException {
        final byte[] bytes = super.getClassData(unmap(className.replace('.', '/')));
        return deobfuscateClass(className, bytes);
    }
    
    @Override
    protected boolean checkSameMethod(final String sourceName, final String sourceDesc, final String targetName, final String targetDesc) {
        return checkSameMethod(sourceName, targetName) && sourceDesc.equals(targetDesc);
    }
    
    @Override
    protected MethodReference getMethodReferenceASM(final String type, final String methodName, final String desc) throws IOException {
        final FindMethodClassVisitor cv = new FindMethodClassVisitor(methodName, desc);
        final byte[] bytes = getTransformedBytes(type);
        this.acceptVisitor(bytes, cv);
        return cv.found ? new MethodReference(type, cv.targetName, cv.targetDesc) : null;
    }
    
    static byte[] deobfuscateClass(final String className, final byte[] bytes) {
        return HookLoader.deobfuscationTransformer().map(deobfuscationTransformer -> deobfuscationTransformer.transform(className, className, bytes)).orElse(bytes);
    }
    
    private static byte[] getTransformedBytes(final String type) throws IOException {
        final String obfName = unmap(type);
        byte[] bytes = Launch.classLoader.getClassBytes(obfName);
        if (bytes == null) {
            throw new RuntimeException("Bytes for " + obfName + " not found");
        }
        try {
            bytes = (byte[])DeobfuscationMetadataReader.runTransformers.invoke(Launch.classLoader, obfName, type, bytes);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return bytes;
    }
    
    private static String unmap(final String type) {
        if (HookLibPlugin.getObfuscated()) {
            return FMLDeobfuscatingRemapper.INSTANCE.unmap(type);
        }
        return type;
    }
    
    private static boolean checkSameMethod(final String srgName, final String mcpName) {
        if (HookLibPlugin.getObfuscated() && MinecraftClassTransformer.instance != null) {
            final int methodId = MinecraftClassTransformer.getMethodId(srgName);
            final String remappedName = MinecraftClassTransformer.instance.getMethodNames().get(methodId);
            if (remappedName != null && remappedName.equals(mcpName)) {
                return true;
            }
        }
        return srgName.equals(mcpName);
    }
    
    static {
        try {
            (DeobfuscationMetadataReader.runTransformers = LaunchClassLoader.class.getDeclaredMethod("runTransformers", String.class, String.class, byte[].class)).setAccessible(true);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
