// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.core.transformer;

import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.ClassNode;

public class WorldClientTransformer extends ClassNodeTransformer
{
    @Override
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        this.className = "net.minecraft.client.multiplayer.WorldClient";
        return super.transform(name, transformedName, basicClass);
    }
    
    @Override
    protected void transformNode(final ClassNode classNode, final boolean isObfuscated) {
        classNode.interfaces.add("xaero/common/minimap/mcworld/IXaeroMinimapClientWorld");
        classNode.fields.add(new FieldNode(2, "xaero_minimapData", "Lxaero/common/minimap/mcworld/MinimapClientWorldData;", (String)null, (Object)null));
        this.addGetter(classNode, "xaero_minimapData", "Lxaero/common/minimap/mcworld/MinimapClientWorldData;");
        this.addSetter(classNode, "xaero_minimapData", "Lxaero/common/minimap/mcworld/MinimapClientWorldData;");
    }
}
