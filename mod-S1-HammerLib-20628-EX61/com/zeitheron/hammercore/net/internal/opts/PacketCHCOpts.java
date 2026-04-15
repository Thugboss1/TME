// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal.opts;

import com.zeitheron.hammercore.lib.zlib.json.JSONTokener;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.UUID;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.hammercore.ServerHCClientPlayerData;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.client.HCClientOptions;
import com.zeitheron.hammercore.net.IPacket;

public class PacketCHCOpts implements IPacket
{
    public HCClientOptions opts;
    public String player;
    
    public PacketCHCOpts setOpts(final HCClientOptions opts) {
        this.opts = opts;
        return this;
    }
    
    public PacketCHCOpts setPlayer(final EntityPlayer player) {
        this.player = player.func_146103_bH().getId().toString();
        return this;
    }
    
    public PacketCHCOpts setLPlayer(final String player) {
        this.player = player;
        return this;
    }
    
    @Override
    public IPacket execute(final Side side, final PacketContext net) {
        final ServerHCClientPlayerData dat = ServerHCClientPlayerData.DATAS.get(side);
        if (this.opts != null) {
            dat.assign(this.player, this.opts);
            if (dat.side == Side.SERVER) {
                final EntityPlayerMP sender = net.getSender();
                if (sender != null) {
                    HCNet.INSTANCE.sendToAll(new PacketCHCOpts().setOpts(this.opts).setLPlayer(sender.func_146103_bH().getName()));
                }
                HCNet.INSTANCE.sendToAll(new PacketCHCOpts().setOpts(this.opts).setLPlayer(this.player));
            }
        }
        else if (this.player != null && net.server != null) {
            EntityPlayerMP mp;
            if (this.player.contains("-")) {
                mp = net.server.func_184103_al().func_177451_a(UUID.fromString(this.player));
            }
            else {
                mp = net.server.func_184103_al().func_152612_a(this.player);
            }
            if (mp != null) {
                return new PacketCHCOpts().setLPlayer(this.player).setOpts(dat.getOptionsForPlayer((EntityPlayer)mp));
            }
        }
        return null;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74778_a("Options", (this.opts != null) ? this.opts.serialize() : "-");
        if (this.player != null) {
            nbt.func_74778_a("Player", this.player);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        final String os = nbt.func_74779_i("Options");
        if (!os.equals("-")) {
            this.opts = new HCClientOptions();
            try {
                this.opts.load((JSONObject)new JSONTokener(os).nextValue());
            }
            catch (final Throwable t) {}
        }
        if (nbt.func_74764_b("Player")) {
            this.player = nbt.func_74779_i("Player");
        }
    }
    
    static {
        IPacket.handle(PacketCHCOpts.class, () -> new PacketCHCOpts());
    }
}
