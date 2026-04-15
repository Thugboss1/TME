// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.core.transformer;

import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.ClassNode;

public class ChunkTransformer extends ClassNodeTransformer
{
    @Override
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        this.className = "net.minecraft.world.chunk.Chunk";
        return super.transform(name, transformedName, basicClass);
    }
    
    @Override
    protected void transformNode(final ClassNode classNode, final boolean isObfuscated) {
        classNode.fields.add(new FieldNode(1, "xaero_chunkClean", "Z", (String)null, (Object)0));
    }
}
