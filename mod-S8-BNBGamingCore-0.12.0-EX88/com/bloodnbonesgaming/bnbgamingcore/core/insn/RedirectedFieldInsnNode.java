// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.insn;

import java.util.Iterator;
import java.util.Map;
import org.objectweb.asm.tree.FieldNode;
import java.util.List;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMAdditionRegistry;
import com.bloodnbonesgaming.bnbgamingcore.core.util.BNBGamingClassTransformer;
import com.bloodnbonesgaming.bnbgamingcore.core.module.IClassTransformerModule;
import org.objectweb.asm.tree.FieldInsnNode;

public class RedirectedFieldInsnNode extends FieldInsnNode
{
    public RedirectedFieldInsnNode(final int opcode, final String owner, final String name, final String desc, final IClassTransformerModule module) {
        super(opcode, owner, name, desc);
        final BNBGamingClassTransformer transformer = BNBGamingClassTransformer.lookupOwner(module);
        final String wrap = transformer.getName();
        final ASMAdditionRegistry.ASMAdditionRegistryWrapper wrapper = ASMAdditionRegistry.getWrapper(wrap);
        final Map<String, List<FieldNode>> fieldAdds = wrapper.getWrapperFieldAdditions();
        if (fieldAdds.containsKey(owner)) {
            final List<FieldNode> fields = fieldAdds.get(owner);
            for (final FieldNode fNode : fields) {
                if (fNode.name.replaceFirst(wrap, "").equals(name)) {
                    this.name = wrap + this.name;
                    break;
                }
            }
        }
    }
}
