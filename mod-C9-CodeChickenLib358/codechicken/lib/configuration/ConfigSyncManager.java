// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.configuration;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import codechicken.lib.data.MCDataInput;
import org.apache.logging.log4j.Level;
import java.util.Iterator;
import net.minecraft.network.Packet;
import com.google.common.base.Joiner;
import codechicken.lib.data.MCDataOutput;
import codechicken.lib.packet.PacketCustom;
import codechicken.lib.internal.network.PacketDispatcher;
import net.minecraft.network.NetHandlerPlayServer;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "codechickenlib")
public class ConfigSyncManager
{
    private static final Logger logger;
    private static Map<String, IConfigTag<IConfigTag>> syncMap;
    private static Map<String, SyncState> clientRollbackMap;
    
    public static void registerSync(final String modId, final IConfigTag tag) {
        ConfigSyncManager.syncMap.put(modId, tag);
    }
    
    public static void handshakeReceived(final NetHandlerPlayServer netHandler) {
        if (ConfigSyncManager.syncMap.isEmpty()) {
            ConfigSyncManager.logger.info("Skipping config sync, No mods have registered a syncable config.");
            return;
        }
        final PacketCustom packet = new PacketCustom(PacketDispatcher.NET_CHANNEL, 20);
        packet.writeVarInt(ConfigSyncManager.syncMap.size());
        for (final Map.Entry<String, IConfigTag<IConfigTag>> entry : ConfigSyncManager.syncMap.entrySet()) {
            packet.writeString(entry.getKey());
            SyncState.create(entry.getValue()).write(packet);
        }
        final String mods = Joiner.on(", ").join((Iterable)ConfigSyncManager.syncMap.keySet());
        ConfigSyncManager.logger.info("Sending config sync packet to player. Mods: " + mods);
        netHandler.func_147359_a((Packet)packet.toPacket());
    }
    
    public static void readSyncPacket(final PacketCustom packet) {
        for (int numStates = packet.readVarInt(), i = 0; i < numStates; ++i) {
            final String ident = packet.readString();
            ConfigSyncManager.logger.log(Level.INFO, "Applying config sync for {}.", (Object)ident);
            final IConfigTag<IConfigTag> found = ConfigSyncManager.syncMap.get(ident);
            final SyncState state = SyncState.create((IConfigTag<IConfigTag>)found.copy());
            ConfigSyncManager.clientRollbackMap.put(ident, state);
            SyncState.applyTo(packet, found);
        }
    }
    
    @SubscribeEvent
    public static void onClientDisconnected(final FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        for (final Map.Entry<String, SyncState> entry : ConfigSyncManager.clientRollbackMap.entrySet()) {
            ConfigSyncManager.logger.log(Level.INFO, "Client disconnect, rolling back config for {}.", (Object)entry.getKey());
            entry.getValue().revert(ConfigSyncManager.syncMap.get(entry.getKey()));
        }
        ConfigSyncManager.clientRollbackMap.clear();
    }
    
    static {
        logger = LogManager.getLogger("CodeChickenLib-ConfigSync");
        ConfigSyncManager.syncMap = new HashMap<String, IConfigTag<IConfigTag>>();
        ConfigSyncManager.clientRollbackMap = new HashMap<String, SyncState>();
    }
    
    public static class SyncState
    {
        public List<IConfigTag<IConfigTag>> syncTags;
        
        public SyncState() {
            this.syncTags = new ArrayList<IConfigTag<IConfigTag>>();
        }
        
        public static SyncState create(final IConfigTag<IConfigTag> tag) {
            final SyncState state = new SyncState();
            tag.walkTags(e -> {
                if (!e.isCategory() && e.requiresSync()) {
                    state.syncTags.add(e);
                }
                return;
            });
            return state;
        }
        
        public static void applyTo(final MCDataInput in, final IConfigTag<IConfigTag> parent) {
            final SyncState master = create(parent);
            final Map<String, IConfigTag<IConfigTag>> lookup = new HashMap<String, IConfigTag<IConfigTag>>();
            for (final IConfigTag<IConfigTag> tag : master.syncTags) {
                lookup.put(tag.getUnlocalizedName(), tag);
            }
            for (int numTags = in.readVarInt(), i = 0; i < numTags; ++i) {
                final String ident = in.readString();
                final IConfigTag<IConfigTag> found = lookup.get(ident);
                if (found == null) {
                    throw new RuntimeException("Unable to apply server sync, tag does not exist! " + ident);
                }
                found.read(in);
            }
            try {
                parent.runSync(IConfigTag.SyncType.CONNECT);
            }
            catch (final IConfigTag.SyncException e) {
                throw new RuntimeException("Unable to apply server sync, SyncException thrown!", e);
            }
        }
        
        public void revert(final IConfigTag<IConfigTag> parent) {
            final SyncState master = create(parent);
            final Map<String, IConfigTag<IConfigTag>> lookup = new HashMap<String, IConfigTag<IConfigTag>>();
            for (final IConfigTag<IConfigTag> tag : master.syncTags) {
                lookup.put(tag.getUnlocalizedName(), tag);
            }
            for (final IConfigTag<IConfigTag> tag : this.syncTags) {
                final IConfigTag<IConfigTag> found = lookup.get(tag.getUnlocalizedName());
                if (found == null) {
                    throw new RuntimeException("Unable to revert config state, tag no longer exists.. " + tag.getUnlocalizedName());
                }
                found.copyFrom(tag);
            }
            try {
                parent.runSync(IConfigTag.SyncType.DISCONNECT);
            }
            catch (final IConfigTag.SyncException e) {
                throw new RuntimeException("Unable to revert server sync, SyncException thrown!", e);
            }
        }
        
        public void write(final MCDataOutput out) {
            out.writeVarInt(this.syncTags.size());
            for (final IConfigTag<?> tag : this.syncTags) {
                out.writeString(tag.getUnlocalizedName());
                tag.write(out);
            }
        }
    }
}
