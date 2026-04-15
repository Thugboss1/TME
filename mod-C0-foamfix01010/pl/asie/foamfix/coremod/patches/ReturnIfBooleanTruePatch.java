// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.patches;

import java.util.Iterator;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.Label;
import com.google.common.collect.ImmutableSet;
import org.objectweb.asm.tree.InsnList;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import pl.asie.patchy.TransformerFunction;

public class ReturnIfBooleanTruePatch implements TransformerFunction<ClassNode>
{
    private final String optionName;
    private final Set<String> methods;
    private final InsnList list;
    
    public ReturnIfBooleanTruePatch(final String optionName, final String... methods) {
        this.optionName = optionName;
        this.methods = (Set<String>)ImmutableSet.copyOf((Object[])methods);
        this.list = new InsnList();
        final Label l = new Label();
        final LabelNode ln = new LabelNode(l);
        this.list.add((AbstractInsnNode)new FieldInsnNode(178, "pl/asie/foamfix/shared/FoamFixShared", "config", "Lpl/asie/foamfix/shared/FoamFixConfig;"));
        this.list.add((AbstractInsnNode)new FieldInsnNode(180, "pl/asie/foamfix/shared/FoamFixConfig", optionName, "Z"));
        this.list.add((AbstractInsnNode)new JumpInsnNode(153, ln));
        this.list.add((AbstractInsnNode)new InsnNode(177));
        this.list.add((AbstractInsnNode)ln);
        this.list.add((AbstractInsnNode)new FrameNode(3, 0, (Object[])null, 0, (Object[])null));
    }
    
    @Override
    public ClassNode apply(final ClassNode classNode) {
        for (final MethodNode methodNode : classNode.methods) {
            if (this.methods.contains(methodNode.name)) {
                methodNode.instructions.insertBefore(methodNode.instructions.getFirst(), this.list);
                System.out.println("Added return if option true in " + classNode.name + " " + methodNode.name);
            }
        }
        return classNode;
    }
}
