// 
// Decompiled by Procyon v0.6.0
// 

package appeng.debug;

import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import appeng.api.networking.IGridNode;
import appeng.api.util.AEPartLocation;
import appeng.me.helpers.AENetworkProxy;
import appeng.tile.grid.AENetworkTile;

public class TilePhantomNode extends AENetworkTile
{
    private AENetworkProxy proxy;
    private boolean crashMode;
    
    public TilePhantomNode() {
        this.proxy = null;
        this.crashMode = false;
    }
    
    @Override
    public IGridNode getGridNode(final AEPartLocation dir) {
        if (!this.crashMode) {
            return super.getGridNode(dir);
        }
        return this.proxy.getNode();
    }
    
    @Override
    public void onReady() {
        super.onReady();
        (this.proxy = this.createProxy()).onReady();
        this.crashMode = true;
    }
    
    void triggerCrashMode() {
        if (this.proxy != null) {
            this.crashMode = true;
            this.proxy.setValidSides(EnumSet.allOf(EnumFacing.class));
        }
    }
}
