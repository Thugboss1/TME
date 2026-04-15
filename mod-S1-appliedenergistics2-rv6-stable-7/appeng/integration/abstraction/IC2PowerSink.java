// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.abstraction;

import net.minecraft.util.EnumFacing;
import java.util.Set;

public interface IC2PowerSink
{
    default void invalidate() {
    }
    
    default void onChunkUnload() {
    }
    
    default void onLoad() {
    }
    
    default void setValidFaces(final Set<EnumFacing> faces) {
    }
}
