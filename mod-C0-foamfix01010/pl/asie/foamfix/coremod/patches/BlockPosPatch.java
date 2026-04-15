// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.patches;

import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.FieldVisitor;
import com.google.common.collect.HashBiMap;
import org.objectweb.asm.ClassVisitor;
import java.util.Iterator;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.ClassNode;
import java.util.HashSet;
import com.google.common.collect.BiMap;

public class BlockPosPatch
{
    private static final BiMap<String, String> mutableFieldSwaps;
    private static final HashSet<String> mutableDeletedMethods;
    private static final HashSet<String> mutableOwners;
    
    public static ClassNode patchVec3i(final ClassNode node) {
        for (final FieldNode fn : node.fields) {
            if ("I".equals(fn.desc) && fn.access == 18) {
                fn.access = 4;
            }
        }
        return node;
    }
    
    public static ClassVisitor patchOtherClass(final ClassVisitor next) {
        return new BlockPosClassVisitor(327680, next);
    }
    
    static {
        mutableFieldSwaps = (BiMap)HashBiMap.create();
        mutableDeletedMethods = new HashSet<String>();
        mutableOwners = new HashSet<String>();
        BlockPosPatch.mutableFieldSwaps.put((Object)"x", (Object)"x");
        BlockPosPatch.mutableFieldSwaps.put((Object)"y", (Object)"y");
        BlockPosPatch.mutableFieldSwaps.put((Object)"z", (Object)"z");
        BlockPosPatch.mutableFieldSwaps.put((Object)"field_177997_b", (Object)"field_177962_a");
        BlockPosPatch.mutableFieldSwaps.put((Object)"field_177998_c", (Object)"field_177960_b");
        BlockPosPatch.mutableFieldSwaps.put((Object)"field_177996_d", (Object)"field_177961_c");
        BlockPosPatch.mutableDeletedMethods.add("getX");
        BlockPosPatch.mutableDeletedMethods.add("getY");
        BlockPosPatch.mutableDeletedMethods.add("getZ");
        BlockPosPatch.mutableDeletedMethods.add("func_177958_n");
        BlockPosPatch.mutableDeletedMethods.add("func_177956_o");
        BlockPosPatch.mutableDeletedMethods.add("func_177952_p");
        BlockPosPatch.mutableOwners.add("net/minecraft/util/math/BlockPos$MutableBlockPos");
    }
    
    private static class BlockPosClassVisitor extends ClassVisitor
    {
        private boolean isMutable;
        private boolean isVec3i;
        private boolean hasChanged;
        
        public BlockPosClassVisitor(final int api, final ClassVisitor next) {
            super(api, next);
            this.hasChanged = false;
        }
        
        public void setCV(final ClassVisitor visitor) {
            this.cv = visitor;
        }
        
        public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
            this.isMutable = "net/minecraft/util/math/BlockPos$MutableBlockPos".equals(name);
            this.isVec3i = "net/minecraft/util/math/Vec3i".equals(name);
            if (BlockPosPatch.mutableOwners.contains(superName)) {
                BlockPosPatch.mutableOwners.add(name);
            }
            if (this.cv != null) {
                this.cv.visit(version, access, name, signature, superName, interfaces);
            }
        }
        
        public FieldVisitor visitField(final int access, final String name, final String desc, final String signature, final Object value) {
            if (this.cv == null) {
                return null;
            }
            if (this.isVec3i && BlockPosPatch.mutableFieldSwaps.containsValue((Object)name)) {
                return this.cv.visitField((access & 0xFFFFFFE8) | 0x4, name, desc, signature, value);
            }
            if (!this.isMutable || !BlockPosPatch.mutableFieldSwaps.containsKey((Object)name)) {
                return this.cv.visitField(access, name, desc, signature, value);
            }
            return null;
        }
        
        public MethodVisitor visitMethod(final int access, final String name, final String desc, final String signature, final String[] exceptions) {
            if (!this.isMutable || !BlockPosPatch.mutableDeletedMethods.contains(name)) {
                return new BlockPosMethodVisitor(this.api, this, (this.cv != null) ? this.cv.visitMethod(access, name, desc, signature, exceptions) : null);
            }
            return null;
        }
    }
    
    private static class BlockPosMethodVisitor extends MethodVisitor
    {
        private final BlockPosClassVisitor classVisitor;
        
        public BlockPosMethodVisitor(final int api, final BlockPosClassVisitor cv, final MethodVisitor mv) {
            super(api, mv);
            this.classVisitor = cv;
        }
        
        public void visitFieldInsn(final int opcode, final String owner, final String name, final String desc) {
            if (BlockPosPatch.mutableOwners.contains(owner)) {
                final String dst = (String)BlockPosPatch.mutableFieldSwaps.get((Object)name);
                if (dst != null) {
                    if (this.mv != null) {
                        this.mv.visitFieldInsn(opcode, "net/minecraft/util/math/Vec3i", dst, desc);
                    }
                    this.classVisitor.hasChanged = true;
                }
                else if (this.mv != null) {
                    this.mv.visitFieldInsn(opcode, owner, name, desc);
                }
            }
            else if (this.mv != null) {
                this.mv.visitFieldInsn(opcode, owner, name, desc);
            }
        }
    }
}
