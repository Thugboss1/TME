// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.grid;

import appeng.api.util.AECableType;
import appeng.api.networking.IGridNode;
import appeng.api.util.AEPartLocation;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import net.minecraft.nbt.NBTTagCompound;
import appeng.me.helpers.AENetworkProxy;
import appeng.me.helpers.IGridProxyable;
import appeng.api.networking.security.IActionHost;
import appeng.tile.powersink.AEBasePoweredTile;

public abstract class AENetworkPowerTile extends AEBasePoweredTile implements IActionHost, IGridProxyable
{
    private final AENetworkProxy gridProxy;
    
    public AENetworkPowerTile() {
        this.gridProxy = new AENetworkProxy(this, "proxy", this.getItemFromTile(this), true);
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.getProxy().readFromNBT(data);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        this.getProxy().writeToNBT(data);
        return data;
    }
    
    @Override
    public AENetworkProxy getProxy() {
        return this.gridProxy;
    }
    
    @Override
    public DimensionalCoord getLocation() {
        return new DimensionalCoord(this);
    }
    
    @Override
    public void gridChanged() {
    }
    
    @Override
    public IGridNode getGridNode(final AEPartLocation dir) {
        return this.getProxy().getNode();
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.SMART;
    }
    
    public void func_145829_t() {
        super.func_145829_t();
        this.getProxy().validate();
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        this.getProxy().invalidate();
    }
    
    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        this.getProxy().onChunkUnload();
    }
    
    @Override
    public void onReady() {
        super.onReady();
        this.getProxy().onReady();
    }
    
    @Override
    public IGridNode getActionableNode() {
        return this.getProxy().getNode();
    }
}
