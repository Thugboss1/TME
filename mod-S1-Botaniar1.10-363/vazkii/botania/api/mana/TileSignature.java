// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraft.tileentity.TileEntity;

public class TileSignature
{
    private final TileEntity tile;
    private final boolean remoteWorld;
    
    public TileSignature(final TileEntity tile, final boolean remoteWorld) {
        this.tile = tile;
        this.remoteWorld = remoteWorld;
    }
    
    public TileEntity getTile() {
        return this.tile;
    }
    
    public boolean isRemote() {
        return this.remoteWorld;
    }
    
    @Override
    public int hashCode() {
        return Boolean.hashCode(this.remoteWorld) ^ System.identityHashCode(this.tile);
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof TileSignature && this.tile == ((TileSignature)o).tile && this.remoteWorld == ((TileSignature)o).remoteWorld;
    }
}
