// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.appeng.networking;

import appeng.api.IAppEngApi;
import com.mojang.authlib.GameProfile;
import appeng.api.networking.IGridBlock;
import appeng.api.AEApi;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.networking.IGridNode;
import appeng.me.helpers.MachineSource;
import appeng.api.networking.security.IActionHost;
import appeng.api.networking.IGridHost;
import thelm.packagedauto.tile.TileBase;

public class HostHelperTile<TILE extends TileBase & IGridHost & IActionHost>
{
    public final TILE tile;
    public GridBlockTileBase<TILE> gridBlock;
    public MachineSource source;
    public IGridNode gridNode;
    private NBTTagCompound data;
    
    public HostHelperTile(final TILE tile) {
        this.data = null;
        this.tile = tile;
        this.source = new MachineSource((IActionHost)tile);
        this.gridBlock = new GridBlockTileBase<TILE>(tile);
    }
    
    public IGridNode getNode() {
        if (this.gridNode == null && this.tile.func_145830_o() && !this.tile.func_145831_w().field_72995_K) {
            final IAppEngApi api = AEApi.instance();
            this.gridNode = api.grid().createGridNode((IGridBlock)this.gridBlock);
            if (this.tile.getOwnerUUID() != null) {
                this.gridNode.setPlayerID(api.registries().players().getID(new GameProfile(this.tile.getOwnerUUID(), "[UNKNOWN]")));
            }
            this.gridNode.updateState();
        }
        return this.gridNode;
    }
    
    public void invalidate() {
        if (this.gridNode != null) {
            this.gridNode.destroy();
        }
    }
    
    public boolean isActive() {
        return this.tile.func_145830_o() && this.getNode().isActive();
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        if (this.tile.func_145830_o() && nbt.func_74764_b("Node")) {
            this.getNode().loadFromNBT("Node", nbt);
        }
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.gridNode != null) {
            this.gridNode.saveToNBT("Node", nbt);
        }
        return nbt;
    }
}
