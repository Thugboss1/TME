// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.entity.block;

import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.ilexiconn.llibrary.server.network.BlockEntityMessage;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public abstract class BlockEntity extends TileEntity implements ITickable
{
    private NBTTagCompound lastCompound;
    private int trackingUpdateTimer;
    
    public BlockEntity() {
        this.trackingUpdateTimer = 0;
    }
    
    public final void func_73660_a() {
        final int trackingUpdateFrequency = this.getTrackingUpdateTime();
        if (this.trackingUpdateTimer < trackingUpdateFrequency) {
            ++this.trackingUpdateTimer;
        }
        if (this.trackingUpdateTimer >= trackingUpdateFrequency) {
            this.trackingUpdateTimer = 0;
            final NBTTagCompound compound = new NBTTagCompound();
            this.saveTrackingSensitiveData(compound);
            if (!compound.equals((Object)this.lastCompound)) {
                if (!this.field_145850_b.field_72995_K) {
                    this.onSync();
                    final NetworkRegistry.TargetPoint point = new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 0.0);
                    LLibrary.NETWORK_WRAPPER.sendToAllTracking((IMessage)new BlockEntityMessage(this), point);
                }
                this.lastCompound = compound;
            }
        }
        this.onUpdate();
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, super.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager networkManager, final SPacketUpdateTileEntity packet) {
        this.func_145839_a(packet.func_148857_g());
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound compound = new NBTTagCompound();
        this.saveNBTData(compound);
        return compound;
    }
    
    public final void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.loadNBTData(compound);
    }
    
    public final NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        this.saveNBTData(compound);
        return compound;
    }
    
    public void saveTrackingSensitiveData(final NBTTagCompound compound) {
        this.saveNBTData(compound);
    }
    
    public void loadTrackingSensitiveData(final NBTTagCompound compound) {
        this.loadNBTData(compound);
    }
    
    public abstract void saveNBTData(final NBTTagCompound p0);
    
    public abstract void loadNBTData(final NBTTagCompound p0);
    
    public void onUpdate() {
    }
    
    public void onSync() {
    }
    
    public int getTrackingUpdateTime() {
        return 0;
    }
}
