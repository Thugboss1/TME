// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos;

import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import lain.mods.cos.network.NetworkPacket;
import lain.mods.cos.network.packet.PacketSyncCosArmor;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.fml.common.eventhandler.Event;
import lain.mods.cos.api.event.CosArmorDeathDrops;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.player.PlayerDropsEvent;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.io.File;
import java.io.OutputStream;
import java.io.FileOutputStream;
import net.minecraft.nbt.NBTTagCompound;
import java.io.FileNotFoundException;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import java.io.IOException;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import lain.mods.cos.inventory.InventoryCosArmor;
import java.util.UUID;
import com.google.common.cache.LoadingCache;

public class InventoryManager
{
    LoadingCache<UUID, InventoryCosArmor> cache;
    
    public InventoryManager() {
        this.cache = (LoadingCache<UUID, InventoryCosArmor>)CacheBuilder.newBuilder().build((CacheLoader)new CacheLoader<UUID, InventoryCosArmor>() {
            public InventoryCosArmor load(final UUID owner) throws Exception {
                InventoryCosArmor inv = new InventoryCosArmor();
                try {
                    InventoryManager.this.forceLoad(owner, inv);
                }
                catch (final IOException e) {
                    System.err.println("Error loading CosmeticArmor data file: " + e.getMessage());
                    e.printStackTrace();
                    inv = new InventoryCosArmor();
                }
                return inv;
            }
        });
    }
    
    void forceLoad(final UUID uuid, final InventoryCosArmor inv) throws IOException {
        try {
            inv.readFromNBT(CompressedStreamTools.func_74796_a((InputStream)new FileInputStream(this.getDataFile(uuid))));
        }
        catch (final FileNotFoundException ex) {}
    }
    
    void forceSave(final UUID uuid, final InventoryCosArmor inv) throws IOException {
        final NBTTagCompound compound = new NBTTagCompound();
        inv.writeToNBT(compound);
        CompressedStreamTools.func_74799_a(compound, (OutputStream)new FileOutputStream(this.getDataFile(uuid)));
    }
    
    public InventoryCosArmor getCosArmorInventory(final UUID uuid) {
        return (InventoryCosArmor)this.cache.getUnchecked((Object)uuid);
    }
    
    public InventoryCosArmor getCosArmorInventoryClient(final UUID uuid) {
        throw new UnsupportedOperationException();
    }
    
    File getDataFile(final UUID uuid) {
        return new File(new File(this.getSavesDirectory(), "playerdata"), uuid + ".cosarmor");
    }
    
    File getSavesDirectory() {
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (FMLCommonHandler.instance().getSide().isClient()) {
            return server.func_71218_a(0).func_72860_G().func_75765_b();
        }
        return server.func_71209_f(server.func_71270_I());
    }
    
    @SubscribeEvent
    public void handleEvent(final PlayerDropsEvent event) {
        if (event.getEntityPlayer() instanceof EntityPlayerMP && !event.getEntityPlayer().field_70170_p.field_72995_K && !event.getEntityPlayer().field_70170_p.func_82736_K().func_82766_b("keepInventory")) {
            if (ModConfigs.CosArmorKeepThroughDeath) {
                return;
            }
            final InventoryCosArmor inv = this.getCosArmorInventory(event.getEntityPlayer().func_110124_au());
            if (MinecraftForge.EVENT_BUS.post((Event)new CosArmorDeathDrops(event.getEntityPlayer(), inv.getStacks()))) {
                return;
            }
            for (int i = 0; i < inv.func_70302_i_(); ++i) {
                final ItemStack stack = inv.func_70301_a(i);
                if (!stack.func_190926_b()) {
                    final EntityItem ent = new EntityItem(event.getEntityPlayer().field_70170_p, event.getEntityPlayer().field_70165_t, event.getEntityPlayer().field_70163_u + event.getEntityPlayer().func_70047_e(), event.getEntityPlayer().field_70161_v, stack.func_77946_l());
                    ent.func_174867_a(40);
                    final float f1 = event.getEntityPlayer().field_70170_p.field_73012_v.nextFloat() * 0.5f;
                    final float f2 = event.getEntityPlayer().field_70170_p.field_73012_v.nextFloat() * 3.1415927f * 2.0f;
                    ent.field_70159_w = -MathHelper.func_76126_a(f2) * f1;
                    ent.field_70179_y = MathHelper.func_76134_b(f2) * f1;
                    ent.field_70181_x = 0.20000000298023224;
                    event.getDrops().add(ent);
                    inv.func_70299_a(i, ItemStack.field_190927_a);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void handleEvent(final PlayerEvent.LoadFromFile event) {
        final UUID uuid = UUID.fromString(event.getPlayerUUID());
        InventoryCosArmor inv = this.getCosArmorInventory(uuid);
        try {
            inv.readFromNBT(CompressedStreamTools.func_74796_a((InputStream)new FileInputStream(this.getDataFile(uuid))));
        }
        catch (final FileNotFoundException ex) {}
        catch (final IOException e) {
            System.err.println("Error loading CosmeticArmor data file: " + e.getMessage());
            e.printStackTrace();
            this.cache.refresh((Object)uuid);
            inv = this.getCosArmorInventory(uuid);
        }
    }
    
    @SubscribeEvent
    public void handleEvent(final PlayerEvent.SaveToFile event) {
        final UUID uuid = UUID.fromString(event.getPlayerUUID());
        final InventoryCosArmor inv = this.getCosArmorInventory(uuid);
        final NBTTagCompound compound = new NBTTagCompound();
        inv.writeToNBT(compound);
        try {
            CompressedStreamTools.func_74799_a(compound, (OutputStream)new FileOutputStream(this.getDataFile(uuid)));
        }
        catch (final IOException e) {
            System.err.println("Error saving CosmeticArmor data file: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @SubscribeEvent
    public void handleEvent(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent event) {
        if (event.player instanceof EntityPlayerMP) {
            InventoryCosArmor inv = this.getCosArmorInventory(event.player.func_110124_au());
            for (int i = 0; i < inv.func_70302_i_(); ++i) {
                CosmeticArmorReworked.network.sendToAll(new PacketSyncCosArmor(event.player, i));
            }
            inv.markClean();
            for (final EntityPlayerMP other : FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v()) {
                if (other == event.player) {
                    continue;
                }
                inv = this.getCosArmorInventory(other.func_110124_au());
                for (int j = 0; j < inv.func_70302_i_(); ++j) {
                    CosmeticArmorReworked.network.sendTo(new PacketSyncCosArmor((EntityPlayer)other, j), (EntityPlayerMP)event.player);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void handleEvent(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.player instanceof EntityPlayerMP) {
            final UUID uuid = event.player.func_110124_au();
            try {
                this.forceSave(uuid, this.getCosArmorInventory(uuid));
            }
            catch (final IOException e) {
                System.err.println("Error saving CosmeticArmor data file: " + e.getMessage());
                e.printStackTrace();
            }
            this.cache.invalidate((Object)uuid);
        }
    }
    
    @SubscribeEvent
    public void handleEvent(final TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.START && event.player instanceof EntityPlayerMP) {
            final InventoryCosArmor inv = this.getCosArmorInventory(event.player.func_110124_au());
            if (inv.isDirty()) {
                for (int i = 0; i < inv.func_70302_i_(); ++i) {
                    CosmeticArmorReworked.network.sendToAll(new PacketSyncCosArmor(event.player, i));
                }
                inv.markClean();
            }
        }
    }
    
    void onServerStarting() {
        this.cache.invalidateAll();
    }
    
    void onServerStopping() {
        System.out.println("Server is stopping... force saving all loaded CosmeticArmor data.");
        for (final UUID uuid : this.cache.asMap().keySet()) {
            System.out.println(uuid);
            try {
                this.forceSave(uuid, this.getCosArmorInventory(uuid));
            }
            catch (final IOException e) {
                System.err.println("Error saving CosmeticArmor data file: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
