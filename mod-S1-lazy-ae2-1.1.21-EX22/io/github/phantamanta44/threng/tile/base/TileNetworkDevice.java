// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.tile.base;

import io.github.phantamanta44.libnine.util.data.ByteUtils;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import io.github.phantamanta44.libnine.util.data.serialization.AutoSerialize;
import net.minecraft.util.EnumFacing;
import io.github.phantamanta44.libnine.util.data.serialization.IDatum;

public abstract class TileNetworkDevice extends TileAENetworked implements IDirectionable, IActivable
{
    @AutoSerialize
    private final IDatum<EnumFacing> frontFace;
    @AutoSerialize
    private final IDatum.OfBool active;
    private EnumFacing clientFace;
    private boolean clientActive;
    
    public TileNetworkDevice() {
        this.frontFace = (IDatum<EnumFacing>)IDatum.of((Object)EnumFacing.NORTH);
        this.active = IDatum.ofBool(false);
        this.clientFace = EnumFacing.NORTH;
        this.clientActive = false;
    }
    
    @Override
    public boolean isActive() {
        return this.active.isTrue();
    }
    
    @Override
    public EnumFacing getFrontFace() {
        return (EnumFacing)this.frontFace.get();
    }
    
    @Override
    public void setFrontFace(final EnumFacing face) {
        this.frontFace.set((Object)face);
        this.setDirty();
    }
    
    @MENetworkEventSubscribe
    public void onPowerStatusChange(final MENetworkPowerStatusChange event) {
        this.updateActiveState();
    }
    
    @MENetworkEventSubscribe
    public void onNetworkChannelsChange(final MENetworkChannelsChanged event) {
        this.updateActiveState();
    }
    
    private void updateActiveState() {
        final boolean nowActive = this.getProxy().isActive();
        if (this.active.isTrue() != nowActive) {
            this.active.setBool(nowActive);
            this.setDirty();
        }
    }
    
    public void deserBytes(final ByteUtils.Reader data) {
        super.deserBytes(data);
        boolean needsRenderUpdate = false;
        final EnumFacing front = (EnumFacing)this.frontFace.get();
        if (this.clientFace != front) {
            this.clientFace = front;
            needsRenderUpdate = true;
        }
        final boolean isActive = this.active.isTrue();
        if (this.clientActive != isActive) {
            this.clientActive = isActive;
            needsRenderUpdate = true;
        }
        if (needsRenderUpdate) {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }
}
