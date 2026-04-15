// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.tile.base;

import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.threng.ThrEng;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import appeng.api.util.AECableType;
import java.util.function.Function;
import appeng.api.networking.IGrid;
import java.util.Optional;
import appeng.api.networking.IGridNode;
import javax.annotation.Nonnull;
import appeng.api.util.AEPartLocation;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import appeng.util.Platform;
import appeng.me.helpers.MachineSource;
import appeng.me.helpers.AENetworkProxy;
import appeng.api.networking.security.IActionSource;
import appeng.me.helpers.IGridProxyable;
import appeng.api.networking.security.IActionHost;
import io.github.phantamanta44.libnine.tile.L9TileEntityTicking;

public abstract class TileAENetworked extends L9TileEntityTicking implements IActionHost, IGridProxyable, IReadyable
{
    protected final IActionSource actionSource;
    private final AENetworkProxy aeProxy;
    
    public TileAENetworked() {
        this.actionSource = (IActionSource)new MachineSource((IActionHost)this);
        this.aeProxy = new AENetworkProxy((IGridProxyable)this, "aeproxy", this.getNetworkRepresentation(), true);
        this.setInitialized();
    }
    
    public void onReady() {
        if (!this.func_145837_r()) {
            this.getProxy().onReady();
            this.initProxy(this.getProxy());
            Platform.notifyBlocksOfNeighbors(this.field_145850_b, this.field_174879_c);
        }
    }
    
    @Nullable
    protected abstract ItemStack getNetworkRepresentation();
    
    protected void initProxy(final AENetworkProxy proxy) {
    }
    
    public AENetworkProxy getProxy() {
        return this.aeProxy;
    }
    
    @Nullable
    public IGridNode getGridNode(@Nonnull final AEPartLocation aePartLocation) {
        return this.getProxy().getNode();
    }
    
    public Optional<IGrid> aeGrid() {
        return Optional.ofNullable(this.getProxy().getNode()).map((Function<? super IGridNode, ? extends IGrid>)IGridNode::getGrid);
    }
    
    @Nonnull
    public AECableType getCableConnectionType(@Nonnull final AEPartLocation aePartLocation) {
        return AECableType.SMART;
    }
    
    @Nonnull
    public DimensionalCoord getLocation() {
        return new DimensionalCoord((TileEntity)this);
    }
    
    public void gridChanged() {
    }
    
    public void securityBreak() {
        this.field_145850_b.func_175655_b(this.field_174879_c, true);
    }
    
    public IGridNode getActionableNode() {
        return this.getProxy().getNode();
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        this.getProxy().onChunkUnload();
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        this.getProxy().invalidate();
    }
    
    public void func_145829_t() {
        super.func_145829_t();
        this.getProxy().validate();
        ThrEng.PROXY.getTileReadyHandler().enqueue(this);
    }
    
    public void deserNBT(final NBTTagCompound nbt) {
        super.deserNBT(nbt);
        this.getProxy().readFromNBT(nbt);
    }
    
    public void serNBT(final NBTTagCompound tag) {
        super.serNBT(tag);
        this.getProxy().writeToNBT(tag);
    }
}
