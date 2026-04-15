// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod;

import pl.asie.foamfix.shared.FoamFixShared;
import java.io.IOException;
import net.minecraftforge.fml.common.asm.transformers.AccessTransformer;

public class FoamFixAT extends AccessTransformer
{
    public FoamFixAT() throws IOException {
        super("foamfix_runtime_at.cfg");
    }
    
    public byte[] transform(final String name, final String transformedName, final byte[] bytes) {
        if (!FoamFixShared.isCoremod) {
            return bytes;
        }
        return super.transform(name, transformedName, bytes);
    }
}
