// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.security;

import mekanism.common.PacketHandler;
import mekanism.api.TileNetworkList;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import java.util.UUID;
import mekanism.common.HashList;
import mekanism.common.frequency.Frequency;

public class SecurityFrequency extends Frequency
{
    public static final String SECURITY = "Security";
    public boolean override;
    public HashList<String> trusted;
    public ISecurityTile.SecurityMode securityMode;
    
    public SecurityFrequency(final UUID uuid) {
        super("Security", uuid);
        this.trusted = new HashList<String>();
        this.securityMode = ISecurityTile.SecurityMode.PUBLIC;
    }
    
    public SecurityFrequency(final NBTTagCompound nbtTags) {
        super(nbtTags);
    }
    
    public SecurityFrequency(final ByteBuf dataStream) {
        super(dataStream);
    }
    
    @Override
    public void write(final NBTTagCompound nbtTags) {
        super.write(nbtTags);
        nbtTags.func_74757_a("override", this.override);
        nbtTags.func_74768_a("securityMode", this.securityMode.ordinal());
        if (!this.trusted.isEmpty()) {
            final NBTTagList trustedList = new NBTTagList();
            for (final String s : this.trusted) {
                trustedList.func_74742_a((NBTBase)new NBTTagString(s));
            }
            nbtTags.func_74782_a("trusted", (NBTBase)trustedList);
        }
    }
    
    @Override
    protected void read(final NBTTagCompound nbtTags) {
        super.read(nbtTags);
        this.trusted = new HashList<String>();
        this.securityMode = ISecurityTile.SecurityMode.PUBLIC;
        this.override = nbtTags.func_74767_n("override");
        this.securityMode = ISecurityTile.SecurityMode.values()[nbtTags.func_74762_e("securityMode")];
        if (nbtTags.func_74764_b("trusted")) {
            final NBTTagList trustedList = nbtTags.func_150295_c("trusted", 8);
            for (int i = 0; i < trustedList.func_74745_c(); ++i) {
                this.trusted.add(trustedList.func_150307_f(i));
            }
        }
    }
    
    @Override
    public void write(final TileNetworkList data) {
        super.write(data);
        data.add((Object)this.override);
        data.add((Object)this.securityMode.ordinal());
        data.add((Object)this.trusted.size());
        for (final String s : this.trusted) {
            data.add((Object)s);
        }
    }
    
    @Override
    protected void read(final ByteBuf dataStream) {
        super.read(dataStream);
        this.trusted = new HashList<String>();
        this.securityMode = ISecurityTile.SecurityMode.PUBLIC;
        this.override = dataStream.readBoolean();
        this.securityMode = ISecurityTile.SecurityMode.values()[dataStream.readInt()];
        for (int size = dataStream.readInt(), i = 0; i < size; ++i) {
            this.trusted.add(PacketHandler.readString(dataStream));
        }
    }
}
