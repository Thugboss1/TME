// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.frequency;

import javax.annotation.Nullable;
import mekanism.common.PacketHandler;
import mekanism.common.util.MekanismUtils;
import mekanism.api.TileNetworkList;
import java.util.Iterator;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashSet;
import mekanism.api.Coord4D;
import java.util.Set;
import java.util.UUID;

public class Frequency
{
    public static final String TELEPORTER = "Teleporter";
    public String name;
    public UUID ownerUUID;
    public String clientOwner;
    public boolean valid;
    public boolean publicFreq;
    public Set<Coord4D> activeCoords;
    
    public Frequency(final String n, final UUID uuid) {
        this.valid = true;
        this.activeCoords = new HashSet<Coord4D>();
        this.name = n;
        this.ownerUUID = uuid;
    }
    
    public Frequency(final NBTTagCompound nbtTags) {
        this.valid = true;
        this.activeCoords = new HashSet<Coord4D>();
        this.read(nbtTags);
    }
    
    public Frequency(final ByteBuf dataStream) {
        this.valid = true;
        this.activeCoords = new HashSet<Coord4D>();
        this.read(dataStream);
    }
    
    public boolean isPublic() {
        return this.publicFreq;
    }
    
    public Frequency setPublic(final boolean isPublic) {
        this.publicFreq = isPublic;
        return this;
    }
    
    public boolean isPrivate() {
        return !this.publicFreq;
    }
    
    public Coord4D getClosestCoords(final Coord4D coord) {
        Coord4D closest = null;
        for (final Coord4D iterCoord : this.activeCoords) {
            if (iterCoord.equals(coord)) {
                continue;
            }
            if (closest == null) {
                closest = iterCoord;
            }
            else if (coord.dimensionId != closest.dimensionId && coord.dimensionId == iterCoord.dimensionId) {
                closest = iterCoord;
            }
            else {
                if ((coord.dimensionId == closest.dimensionId && coord.dimensionId != iterCoord.dimensionId) || coord.distanceTo(closest) <= coord.distanceTo(iterCoord)) {
                    continue;
                }
                closest = iterCoord;
            }
        }
        return closest;
    }
    
    public void write(final NBTTagCompound nbtTags) {
        nbtTags.func_74778_a("name", this.name);
        nbtTags.func_74778_a("ownerUUID", this.ownerUUID.toString());
        nbtTags.func_74757_a("publicFreq", this.publicFreq);
    }
    
    protected void read(final NBTTagCompound nbtTags) {
        this.name = nbtTags.func_74779_i("name");
        this.ownerUUID = UUID.fromString(nbtTags.func_74779_i("ownerUUID"));
        this.publicFreq = nbtTags.func_74767_n("publicFreq");
    }
    
    public void write(final TileNetworkList data) {
        data.add((Object)this.name);
        data.add((Object)this.ownerUUID.toString());
        data.add((Object)MekanismUtils.getLastKnownUsername(this.ownerUUID));
        data.add((Object)this.publicFreq);
    }
    
    protected void read(final ByteBuf dataStream) {
        this.name = PacketHandler.readString(dataStream);
        this.ownerUUID = UUID.fromString(PacketHandler.readString(dataStream));
        this.clientOwner = PacketHandler.readString(dataStream);
        this.publicFreq = dataStream.readBoolean();
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + this.name.hashCode();
        code = 31 * code + this.ownerUUID.hashCode();
        code = 31 * code + (this.publicFreq ? 1 : 0);
        return code;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Frequency && ((Frequency)obj).name.equals(this.name) && ((Frequency)obj).ownerUUID.equals(this.ownerUUID) && ((Frequency)obj).publicFreq == this.publicFreq;
    }
    
    public Identity getIdentity() {
        return new Identity(this.name, this.publicFreq);
    }
    
    public static class Identity
    {
        public String name;
        public boolean publicFreq;
        
        private Identity(final String name, final boolean publicFreq) {
            this.name = name;
            this.publicFreq = publicFreq;
        }
        
        @Nullable
        public static Identity load(final NBTTagCompound data) {
            if (!data.func_74779_i("name").isEmpty()) {
                return new Identity(data.func_74779_i("name"), data.func_74767_n("publicFreq"));
            }
            return null;
        }
        
        public NBTTagCompound serialize() {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74778_a("name", this.name);
            tag.func_74757_a("publicFreq", this.publicFreq);
            return tag;
        }
    }
}
