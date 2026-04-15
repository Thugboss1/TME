// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.hooklib.minecraft;

import net.minecraftforge.fml.common.asm.transformers.deobf.FMLDeobfuscatingRemapper;
import org.objectweb.asm.Type;
import java.util.HashMap;
import com.zuxelus.hooklib.asm.HookInjectorClassVisitor;
import org.objectweb.asm.ClassWriter;
import com.zuxelus.hooklib.asm.AsmHook;
import java.util.List;
import java.util.Map;
import net.minecraft.launchwrapper.IClassTransformer;
import com.zuxelus.hooklib.asm.HookClassTransformer;

public class PrimaryClassTransformer extends HookClassTransformer implements IClassTransformer
{
    static PrimaryClassTransformer instance;
    boolean registeredSecondTransformer;
    
    public PrimaryClassTransformer() {
        this.classMetadataReader = HookLoader.getDeobfuscationMetadataReader();
        if (PrimaryClassTransformer.instance != null) {
            this.hooksMap.putAll(PrimaryClassTransformer.instance.getHooksMap());
            PrimaryClassTransformer.instance.getHooksMap().clear();
        }
        else {
            this.registerHookContainer(SecondaryTransformerHook.class.getName());
        }
        PrimaryClassTransformer.instance = this;
    }
    
    public byte[] transform(final String oldName, final String newName, final byte[] bytecode) {
        return this.transform(newName, bytecode);
    }
    
    @Override
    protected HookInjectorClassVisitor createInjectorClassVisitor(final ClassWriter cw, final List<AsmHook> hooks) {
        return new HookInjectorClassVisitor(this, cw, hooks) {
            @Override
            protected boolean isTargetMethod(final AsmHook hook, final String name, final String desc) {
                return super.isTargetMethod(hook, name, PrimaryClassTransformer.mapDesc(desc));
            }
        };
    }
    
    HashMap<String, List<AsmHook>> getHooksMap() {
        return this.hooksMap;
    }
    
    static String mapDesc(final String desc) {
        if (!HookLibPlugin.getObfuscated()) {
            return desc;
        }
        final Type methodType = Type.getMethodType(desc);
        final Type mappedReturnType = map(methodType.getReturnType());
        final Type[] argTypes = methodType.getArgumentTypes();
        final Type[] mappedArgTypes = new Type[argTypes.length];
        for (int i = 0; i < mappedArgTypes.length; ++i) {
            mappedArgTypes[i] = map(argTypes[i]);
        }
        return Type.getMethodDescriptor(mappedReturnType, mappedArgTypes);
    }
    
    static Type map(final Type type) {
        if (!HookLibPlugin.getObfuscated()) {
            return type;
        }
        if (type.getSort() < 9) {
            return type;
        }
        if (type.getSort() == 9) {
            final StringBuilder sb = new StringBuilder();
            for (int i = 0; i < type.getDimensions(); ++i) {
                sb.append("[");
            }
            final boolean isPrimitiveArray = type.getSort() < 9;
            if (!isPrimitiveArray) {
                sb.append("L");
            }
            sb.append(map(type.getElementType()).getInternalName());
            if (!isPrimitiveArray) {
                sb.append(";");
            }
            return Type.getType(sb.toString());
        }
        if (type.getSort() == 10) {
            final String unmappedName = FMLDeobfuscatingRemapper.INSTANCE.map(type.getInternalName());
            return Type.getType("L" + unmappedName + ";");
        }
        throw new IllegalArgumentException("Can not map method type!");
    }
    
    static {
        PrimaryClassTransformer.instance = new PrimaryClassTransformer();
    }
}
