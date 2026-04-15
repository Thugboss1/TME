// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore;

import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.internal.opts.PacketCHCOpts;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.entity.player.EntityPlayer;
import java.util.HashMap;
import com.zeitheron.hammercore.client.HCClientOptions;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import java.util.EnumMap;

public class ServerHCClientPlayerData
{
    public static final EnumMap<Side, ServerHCClientPlayerData> DATAS;
    public final Side side;
    public Map<String, HCClientOptions> playerMap;
    
    private ServerHCClientPlayerData(final Side s) {
        this.playerMap = new HashMap<String, HCClientOptions>();
        this.side = s;
    }
    
    public static HCClientOptions getOptionsFor(final EntityPlayer player) {
        return ServerHCClientPlayerData.DATAS.get(player.field_70170_p.field_72995_K ? Side.CLIENT : Side.SERVER).getOptionsForPlayer(player);
    }
    
    public void assign(final String player, final HCClientOptions opts) {
        this.playerMap.put(player, opts);
    }
    
    public HCClientOptions opts(final String player) {
        HCClientOptions hc = this.playerMap.get(player);
        if (hc == null) {
            this.playerMap.put(player, hc = new HCClientOptions());
        }
        if (hc.def && this.side == Side.CLIENT) {
            hc.def = false;
            HCNet.INSTANCE.sendToServer(new PacketCHCOpts().setLPlayer(player));
        }
        return hc;
    }
    
    public HCClientOptions getOptionsForPlayer(final EntityPlayer player) {
        return this.opts(player.func_146103_bH().getId().toString());
    }
    
    static {
        (DATAS = new EnumMap<Side, ServerHCClientPlayerData>(Side.class)).put(Side.SERVER, new ServerHCClientPlayerData(Side.SERVER));
        ServerHCClientPlayerData.DATAS.put(Side.CLIENT, new ServerHCClientPlayerData(Side.CLIENT));
    }
}
