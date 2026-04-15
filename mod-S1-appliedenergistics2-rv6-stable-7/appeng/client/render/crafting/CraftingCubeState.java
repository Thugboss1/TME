// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.crafting;

import net.minecraft.util.EnumFacing;
import java.util.EnumSet;

public final class CraftingCubeState
{
    private final EnumSet<EnumFacing> connections;
    
    public CraftingCubeState(final EnumSet<EnumFacing> connections) {
        this.connections = connections;
    }
    
    public EnumSet<EnumFacing> getConnections() {
        return this.connections;
    }
}
