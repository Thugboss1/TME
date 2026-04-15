// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.FTBLibConfig;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.lib.util.SidedUtils;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import java.util.Iterator;
import com.feed_the_beast.ftblib.events.SyncGamerulesEvent;
import java.util.HashMap;
import net.minecraft.nbt.NBTBase;
import com.feed_the_beast.ftblib.lib.data.ISyncData;
import com.feed_the_beast.ftblib.FTBLibCommon;
import com.feed_the_beast.ftblib.lib.io.Bits;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import java.util.UUID;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageSyncData extends MessageToClient
{
    private static final int LOGIN = 1;
    private int flags;
    private UUID universeId;
    private NBTTagCompound syncData;
    private Map<String, String> gamerules;
    
    public MessageSyncData() {
    }
    
    public MessageSyncData(final boolean login, final EntityPlayerMP player, final ForgePlayer forgePlayer) {
        this.flags = Bits.setFlag(0, 1, login);
        this.universeId = forgePlayer.team.universe.getUUID();
        this.syncData = new NBTTagCompound();
        for (final Map.Entry<String, ISyncData> entry : FTBLibCommon.SYNCED_DATA.entrySet()) {
            this.syncData.func_74782_a((String)entry.getKey(), (NBTBase)entry.getValue().writeSyncData(player, forgePlayer));
        }
        this.gamerules = new HashMap<String, String>();
        new SyncGamerulesEvent(gamerule -> {
            final String s = this.gamerules.put(gamerule, player.field_70170_p.func_82736_K().func_82767_a(gamerule));
        }).post();
    }
    
    @Override
    public NetworkWrapper getWrapper() {
        return FTBLibNetHandler.GENERAL;
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeVarInt(this.flags);
        data.writeUUID(this.universeId);
        data.writeNBT(this.syncData);
        data.writeMap(this.gamerules, DataOut.STRING, DataOut.STRING);
    }
    
    @Override
    public void readData(final DataIn data) {
        this.flags = data.readVarInt();
        this.universeId = data.readUUID();
        this.syncData = data.readNBT();
        this.gamerules = data.readMap(DataIn.STRING, DataIn.STRING);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onMessage() {
        SidedUtils.UNIVERSE_UUID_CLIENT = this.universeId;
        for (final String key : this.syncData.func_150296_c()) {
            final ISyncData nbt = FTBLibCommon.SYNCED_DATA.get(key);
            if (nbt != null) {
                nbt.readSyncData(this.syncData.func_74775_l(key));
            }
        }
        for (final Map.Entry<String, String> entry : this.gamerules.entrySet()) {
            Minecraft.func_71410_x().field_71441_e.func_82736_K().func_82764_b((String)entry.getKey(), (String)entry.getValue());
        }
        if (FTBLibConfig.debugging.print_more_info && Bits.getFlag(this.flags, 1)) {
            FTBLib.LOGGER.info("Synced data from universe " + StringUtils.fromUUID(SidedUtils.UNIVERSE_UUID_CLIENT));
        }
    }
}
