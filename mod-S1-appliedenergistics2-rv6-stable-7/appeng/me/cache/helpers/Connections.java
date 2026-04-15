// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cache.helpers;

import net.minecraft.world.World;
import appeng.parts.p2p.PartP2PTunnelME;
import appeng.api.networking.IGridNode;
import java.util.HashMap;
import appeng.util.IWorldCallable;

public class Connections implements IWorldCallable<Void>
{
    private final HashMap<IGridNode, TunnelConnection> connections;
    private final PartP2PTunnelME me;
    private boolean create;
    private boolean destroy;
    
    public Connections(final PartP2PTunnelME o) {
        this.connections = new HashMap<IGridNode, TunnelConnection>();
        this.create = false;
        this.destroy = false;
        this.me = o;
    }
    
    @Override
    public Void call(final World world) throws Exception {
        this.me.updateConnections(this);
        return null;
    }
    
    public void markDestroy() {
        this.setCreate(false);
        this.setDestroy(true);
    }
    
    public void markCreate() {
        this.setCreate(true);
        this.setDestroy(false);
    }
    
    public HashMap<IGridNode, TunnelConnection> getConnections() {
        return this.connections;
    }
    
    public boolean isCreate() {
        return this.create;
    }
    
    private void setCreate(final boolean create) {
        this.create = create;
    }
    
    public boolean isDestroy() {
        return this.destroy;
    }
    
    private void setDestroy(final boolean destroy) {
        this.destroy = destroy;
    }
}
