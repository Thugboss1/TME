// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.owner;

import net.minecraft.nbt.NBTBase;
import forestry.core.utils.PlayerUtil;
import net.minecraft.nbt.NBTTagCompound;
import java.util.UUID;
import forestry.core.network.PacketBufferForestry;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import forestry.api.core.INbtReadable;
import forestry.api.core.INbtWritable;
import forestry.core.network.IStreamable;

public class OwnerHandler implements IOwnerHandler, IStreamable, INbtWritable, INbtReadable
{
    @Nullable
    private GameProfile owner;
    
    public OwnerHandler() {
        this.owner = null;
    }
    
    @Nullable
    @Override
    public GameProfile getOwner() {
        return this.owner;
    }
    
    @Override
    public void setOwner(final GameProfile owner) {
        this.owner = owner;
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        if (this.owner == null) {
            data.writeBoolean(false);
        }
        else {
            data.writeBoolean(true);
            data.writeLong(this.owner.getId().getMostSignificantBits());
            data.writeLong(this.owner.getId().getLeastSignificantBits());
            data.func_180714_a(this.owner.getName());
        }
    }
    
    @Override
    public void readData(final PacketBufferForestry data) {
        if (data.readBoolean()) {
            final GameProfile owner = new GameProfile(new UUID(data.readLong(), data.readLong()), data.readString());
            this.setOwner(owner);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        if (data.func_74764_b("owner")) {
            final GameProfile owner = PlayerUtil.readGameProfileFromNBT(data.func_74775_l("owner"));
            if (owner != null) {
                this.setOwner(owner);
            }
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound data) {
        if (this.owner != null) {
            final NBTTagCompound nbt = new NBTTagCompound();
            PlayerUtil.writeGameProfile(nbt, this.owner);
            data.func_74782_a("owner", (NBTBase)nbt);
        }
        return data;
    }
}
