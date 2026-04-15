// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.component;

import mekanism.api.TileNetworkList;
import net.minecraft.nbt.NBTBase;
import mekanism.common.PacketHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.config.MekanismConfig;
import java.util.Iterator;
import mekanism.common.frequency.FrequencyManager;
import mekanism.common.util.MekanismUtils;
import mekanism.common.frequency.Frequency;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import mekanism.common.security.SecurityFrequency;
import mekanism.common.security.ISecurityTile;
import java.util.UUID;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.base.ITileComponent;

public class TileComponentSecurity implements ITileComponent
{
    public TileEntityContainerBlock tileEntity;
    private UUID ownerUUID;
    private String clientOwner;
    private ISecurityTile.SecurityMode securityMode;
    private SecurityFrequency frequency;
    
    public TileComponentSecurity(final TileEntityContainerBlock tile) {
        this.securityMode = ISecurityTile.SecurityMode.PUBLIC;
        this.tileEntity = tile;
        tile.components.add(this);
    }
    
    public void readFrom(final TileComponentSecurity security) {
        this.ownerUUID = security.ownerUUID;
        this.securityMode = security.securityMode;
    }
    
    public SecurityFrequency getFrequency() {
        return this.frequency;
    }
    
    public void setFrequency(final UUID owner) {
        final FrequencyManager manager = Mekanism.securityFrequencies;
        manager.deactivate(Coord4D.get(this.tileEntity));
        for (final Frequency freq : manager.getFrequencies()) {
            if (freq.ownerUUID.equals(owner)) {
                this.frequency = (SecurityFrequency)freq;
                this.frequency.activeCoords.add(Coord4D.get(this.tileEntity));
                return;
            }
        }
        final Frequency freq2 = new SecurityFrequency(owner).setPublic(true);
        freq2.activeCoords.add(Coord4D.get(this.tileEntity));
        manager.addFrequency(freq2);
        this.frequency = (SecurityFrequency)freq2;
        MekanismUtils.saveChunk(this.tileEntity);
        this.tileEntity.func_70296_d();
    }
    
    public UUID getOwnerUUID() {
        return this.ownerUUID;
    }
    
    public void setOwnerUUID(final UUID uuid) {
        this.frequency = null;
        this.ownerUUID = uuid;
    }
    
    public String getClientOwner() {
        return this.clientOwner;
    }
    
    public ISecurityTile.SecurityMode getMode() {
        if (MekanismConfig.current().general.allowProtection.val()) {
            return this.securityMode;
        }
        return ISecurityTile.SecurityMode.PUBLIC;
    }
    
    public void setMode(final ISecurityTile.SecurityMode mode) {
        this.securityMode = mode;
    }
    
    public FrequencyManager getManager(final Frequency freq) {
        if (this.ownerUUID == null || freq == null) {
            return null;
        }
        return Mekanism.securityFrequencies;
    }
    
    @Override
    public void tick() {
        if (!this.tileEntity.func_145831_w().field_72995_K) {
            if (this.frequency == null && this.ownerUUID != null) {
                this.setFrequency(this.ownerUUID);
            }
            final FrequencyManager manager = this.getManager(this.frequency);
            if (manager != null) {
                if (this.frequency != null && !this.frequency.valid) {
                    this.frequency = (SecurityFrequency)manager.validateFrequency(this.ownerUUID, Coord4D.get(this.tileEntity), this.frequency);
                }
                if (this.frequency != null) {
                    this.frequency = (SecurityFrequency)manager.update(Coord4D.get(this.tileEntity), this.frequency);
                }
            }
            else {
                this.frequency = null;
            }
        }
    }
    
    @Override
    public void read(final NBTTagCompound nbtTags) {
        this.securityMode = ISecurityTile.SecurityMode.values()[nbtTags.func_74762_e("securityMode")];
        if (nbtTags.func_74764_b("ownerUUID")) {
            this.ownerUUID = UUID.fromString(nbtTags.func_74779_i("ownerUUID"));
        }
        if (nbtTags.func_74764_b("securityFreq")) {
            this.frequency = new SecurityFrequency(nbtTags.func_74775_l("securityFreq"));
            this.frequency.valid = false;
        }
    }
    
    @Override
    public void read(final ByteBuf dataStream) {
        this.securityMode = ISecurityTile.SecurityMode.values()[dataStream.readInt()];
        if (dataStream.readBoolean()) {
            this.ownerUUID = UUID.fromString(PacketHandler.readString(dataStream));
            this.clientOwner = PacketHandler.readString(dataStream);
        }
        else {
            this.ownerUUID = null;
            this.clientOwner = null;
        }
        if (dataStream.readBoolean()) {
            this.frequency = new SecurityFrequency(dataStream);
        }
        else {
            this.frequency = null;
        }
    }
    
    @Override
    public void write(final NBTTagCompound nbtTags) {
        nbtTags.func_74768_a("securityMode", this.securityMode.ordinal());
        if (this.ownerUUID != null) {
            nbtTags.func_74778_a("ownerUUID", this.ownerUUID.toString());
        }
        if (this.frequency != null) {
            final NBTTagCompound frequencyTag = new NBTTagCompound();
            this.frequency.write(frequencyTag);
            nbtTags.func_74782_a("securityFreq", (NBTBase)frequencyTag);
        }
    }
    
    @Override
    public void write(final TileNetworkList data) {
        data.add((Object)this.securityMode.ordinal());
        if (this.ownerUUID != null) {
            data.add((Object)true);
            data.add((Object)this.ownerUUID.toString());
            data.add((Object)MekanismUtils.getLastKnownUsername(this.ownerUUID));
        }
        else {
            data.add((Object)false);
        }
        if (this.frequency != null) {
            data.add((Object)true);
            this.frequency.write(data);
        }
        else {
            data.add((Object)false);
        }
    }
    
    @Override
    public void invalidate() {
        if (!this.tileEntity.func_145831_w().field_72995_K && this.frequency != null) {
            final FrequencyManager manager = this.getManager(this.frequency);
            if (manager != null) {
                manager.deactivate(Coord4D.get(this.tileEntity));
            }
        }
    }
}
