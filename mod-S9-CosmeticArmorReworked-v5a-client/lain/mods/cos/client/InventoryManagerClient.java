// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.client;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraft.client.Minecraft;
import java.nio.charset.StandardCharsets;
import net.minecraftforge.fml.client.FMLClientHandler;
import com.google.common.collect.Maps;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import java.util.Map;
import lain.mods.cos.inventory.InventoryCosArmor;
import java.util.UUID;
import com.google.common.cache.LoadingCache;
import lain.mods.cos.InventoryManager;

public class InventoryManagerClient extends InventoryManager
{
    LoadingCache<UUID, InventoryCosArmor> cacheClient;
    Map<UUID, UUID> map;
    
    public InventoryManagerClient() {
        this.cacheClient = (LoadingCache<UUID, InventoryCosArmor>)CacheBuilder.newBuilder().build((CacheLoader)new CacheLoader<UUID, InventoryCosArmor>() {
            public InventoryCosArmor load(final UUID owner) throws Exception {
                return new InventoryCosArmor();
            }
        });
        this.map = Maps.newHashMap();
    }
    
    @Override
    public InventoryCosArmor getCosArmorInventoryClient(UUID uuid) {
        if (this.map.isEmpty()) {
            final Minecraft mc = FMLClientHandler.instance().getClient();
            if (mc.field_71439_g != null) {
                this.map.put(UUID.nameUUIDFromBytes(("OfflinePlayer:" + mc.field_71439_g.func_146103_bH().getName()).getBytes(StandardCharsets.UTF_8)), mc.field_71439_g.func_110124_au());
            }
        }
        if (this.map.containsKey(uuid)) {
            uuid = this.map.get(uuid);
        }
        return (InventoryCosArmor)this.cacheClient.getUnchecked((Object)uuid);
    }
    
    @SubscribeEvent
    public void handleEvent(final FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        PlayerRenderHandler.HideCosArmor = false;
        this.cacheClient.invalidateAll();
        this.map.clear();
    }
}
