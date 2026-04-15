// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.tile;

import thaumicenergistics.api.storage.IEssentiaStorageChannel;
import appeng.api.util.DimensionalCoord;
import appeng.api.networking.IGridBlock;
import appeng.api.AEApi;
import thaumicenergistics.util.ForgeUtil;
import appeng.api.util.AECableType;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import appeng.api.util.AEPartLocation;
import net.minecraft.tileentity.TileEntity;
import thaumicenergistics.integration.appeng.util.ThEActionSource;
import appeng.api.networking.IGridNode;
import thaumicenergistics.integration.appeng.grid.ThEGridBlock;
import appeng.api.networking.security.IActionHost;
import thaumicenergistics.integration.appeng.grid.IThEGridHost;

public abstract class TileNetwork extends TileBase implements IThEGridHost, IActionHost
{
    private ThEGridBlock gridBlock;
    private IGridNode gridNode;
    protected ThEActionSource src;
    
    public TileNetwork() {
        this.gridBlock = new ThEGridBlock(this, this, true);
        this.src = new ThEActionSource((IActionHost)this);
    }
    
    public ThEGridBlock getGridBlock() {
        return this.gridBlock;
    }
    
    public void func_145843_s() {
        if (this.gridNode != null) {
            this.gridNode.destroy();
            this.gridNode = null;
        }
        super.func_145843_s();
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        this.func_145843_s();
    }
    
    @Nullable
    public IGridNode getGridNode(@Nonnull final AEPartLocation aePartLocation) {
        return this.getActionableNode();
    }
    
    @Nonnull
    public AECableType getCableConnectionType(@Nonnull final AEPartLocation aePartLocation) {
        return AECableType.SMART;
    }
    
    @Nonnull
    public IGridNode getActionableNode() {
        if (this.gridNode == null && ForgeUtil.isServer()) {
            (this.gridNode = AEApi.instance().grid().createGridNode((IGridBlock)this.getGridBlock())).updateState();
        }
        return this.gridNode;
    }
    
    @Override
    public DimensionalCoord getLocation() {
        return new DimensionalCoord((TileEntity)this);
    }
    
    protected IEssentiaStorageChannel getChannel() {
        return (IEssentiaStorageChannel)AEApi.instance().storage().getStorageChannel((Class)IEssentiaStorageChannel.class);
    }
    
    @Override
    public void gridChanged() {
    }
    
    public void securityBreak() {
        this.func_145831_w().func_175655_b(this.func_174877_v(), true);
    }
}
