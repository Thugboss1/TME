// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.core.data;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import java.util.HashMap;
import java.util.UUID;
import java.util.Map;
import net.minecraft.world.storage.WorldSavedData;

public class BMWorldSavedData extends WorldSavedData
{
    public static final String ID = "BloodMagic-SoulNetworks";
    private Map<UUID, SoulNetwork> soulNetworks;
    
    public BMWorldSavedData(final String id) {
        super(id);
        this.soulNetworks = new HashMap<UUID, SoulNetwork>();
    }
    
    public BMWorldSavedData() {
        this("BloodMagic-SoulNetworks");
    }
    
    public SoulNetwork getNetwork(final EntityPlayer player) {
        return this.getNetwork(PlayerHelper.getUUIDFromPlayer(player));
    }
    
    public SoulNetwork getNetwork(final UUID playerId) {
        if (!this.soulNetworks.containsKey(playerId)) {
            this.soulNetworks.put(playerId, SoulNetwork.newEmpty(playerId).setParent(this));
        }
        return this.soulNetworks.get(playerId);
    }
    
    public void func_76184_a(final NBTTagCompound tagCompound) {
        final NBTTagList networkData = tagCompound.func_150295_c("networkData", 10);
        for (int i = 0; i < networkData.func_74745_c(); ++i) {
            final NBTTagCompound data = networkData.func_150305_b(i);
            final SoulNetwork network = SoulNetwork.fromNBT(data);
            network.setParent(this);
            this.soulNetworks.put(network.getPlayerId(), network);
        }
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound tagCompound) {
        final NBTTagList networkData = new NBTTagList();
        for (final SoulNetwork soulNetwork : this.soulNetworks.values()) {
            networkData.func_74742_a((NBTBase)soulNetwork.serializeNBT());
        }
        tagCompound.func_74782_a("networkData", (NBTBase)networkData);
        return tagCompound;
    }
}
