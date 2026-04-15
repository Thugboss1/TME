// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.quarry;

import java.util.HashSet;
import java.lang.reflect.Method;
import java.util.Iterator;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import com.rwtema.extrautils2.utils.LogHelper;
import net.minecraft.block.BlockStructureVoid;
import net.minecraft.block.BlockStructure;
import net.minecraft.block.BlockCommandBlock;
import net.minecraft.launchwrapper.LaunchClassLoader;
import java.util.Map;
import java.util.Set;
import net.minecraft.block.Block;
import java.util.HashMap;

public class BlockBreakingRegistry
{
    public static final BlockBreakingRegistry instance;
    public static final HashMap<Block, entry> entries;
    public static final Set<String> methodNames;
    public static final Map<String, Boolean> names;
    public static final LaunchClassLoader cl;
    
    public static boolean blackList(final Block id) {
        return BlockBreakingRegistry.entries.get(id).blackList;
    }
    
    public static boolean isSpecial(final Block id) {
        return BlockBreakingRegistry.entries.get(id).isSpecial;
    }
    
    public static boolean isFence(final Block id) {
        return BlockBreakingRegistry.entries.get(id).isFence;
    }
    
    public static boolean isFluid(final Block id) {
        return BlockBreakingRegistry.entries.get(id).isFluid;
    }
    
    public void setupBreaking() {
    }
    
    public boolean hasSpecialBreaking(final Class clazz) {
        if (clazz == null || clazz.equals(Block.class)) {
            return false;
        }
        if (clazz == BlockCommandBlock.class) {
            return true;
        }
        if (clazz == BlockStructure.class) {
            return true;
        }
        if (clazz == BlockStructureVoid.class) {
            return true;
        }
        if (BlockBreakingRegistry.names.containsKey(clazz.getName())) {
            return BlockBreakingRegistry.names.get(clazz.getName());
        }
        LogHelper.fine("Checking class for special block breaking code: " + clazz.getName(), new Object[0]);
        try {
            byte[] bytes;
            if (clazz.getClassLoader() instanceof LaunchClassLoader) {
                bytes = ((LaunchClassLoader)clazz.getClassLoader()).getClassBytes(clazz.getName());
            }
            else {
                bytes = BlockBreakingRegistry.cl.getClassBytes(clazz.getName());
            }
            final ClassNode classNode = new ClassNode();
            final ClassReader classReader = new ClassReader(bytes);
            classReader.accept((ClassVisitor)classNode, 0);
            for (final MethodNode method : classNode.methods) {
                if (BlockBreakingRegistry.methodNames.contains(method.name)) {
                    LogHelper.fine("Detected special block breaking code in class: " + clazz.getName(), new Object[0]);
                    BlockBreakingRegistry.names.put(clazz.getName(), true);
                    return true;
                }
            }
        }
        catch (final Throwable e) {
            try {
                for (final Method m : clazz.getDeclaredMethods()) {
                    if (BlockBreakingRegistry.methodNames.contains(m.getName())) {
                        LogHelper.fine("Detected special block breaking code in class: " + clazz.getName(), new Object[0]);
                        BlockBreakingRegistry.names.put(clazz.getName(), true);
                        return true;
                    }
                }
            }
            catch (final Throwable e2) {
                LogHelper.error("Error checking block class code: " + clazz.getName(), new Object[0]);
                e.printStackTrace();
                e2.printStackTrace();
                BlockBreakingRegistry.names.put(clazz.getName(), true);
                return true;
            }
        }
        final boolean result = this.hasSpecialBreaking(clazz.getSuperclass());
        BlockBreakingRegistry.names.put(clazz.getName(), result);
        return result;
    }
    
    static {
        instance = new BlockBreakingRegistry();
        entries = new HashMap<Block, entry>();
        names = new HashMap<String, Boolean>();
        cl = (LaunchClassLoader)BlockBreakingRegistry.class.getClassLoader();
        methodNames = new HashSet<String>();
        for (final Method m : BlockDummy.class.getDeclaredMethods()) {
            BlockBreakingRegistry.methodNames.add(m.getName());
        }
    }
    
    public static class entry
    {
        public boolean isSpecial;
        public boolean blackList;
        public boolean isFence;
        public boolean isFluid;
        
        public entry() {
            this.isSpecial = false;
            this.blackList = false;
            this.isFence = false;
            this.isFluid = false;
        }
    }
}
