// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos;

import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import net.minecraft.command.ICommand;
import lain.mods.cos.command.CommandClearCosArmor;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import lain.mods.cos.client.GuiEvents;
import lain.mods.cos.client.PlayerRenderHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import lain.mods.cos.network.packet.PacketOpenNormalInventory;
import lain.mods.cos.network.packet.PacketOpenCosArmorInventory;
import lain.mods.cos.network.packet.PacketSetSkinArmor;
import lain.mods.cos.network.NetworkPacket;
import lain.mods.cos.network.packet.PacketSyncCosArmor;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import lain.mods.cos.network.NetworkManager;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import lain.mods.cos.client.KeyHandler;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "cosmeticarmorreworked", useMetadata = true, acceptedMinecraftVersions = "[1.12.1, 1.13)", guiFactory = "lain.mods.cos.client.GuiFactoryCos")
public class CosmeticArmorReworked
{
    @Mod.Instance("cosmeticarmorreworked")
    public static CosmeticArmorReworked instance;
    @SideOnly(Side.CLIENT)
    public static KeyHandler keyHandler;
    @SidedProxy(serverSide = "lain.mods.cos.InventoryManager", clientSide = "lain.mods.cos.client.InventoryManagerClient")
    public static InventoryManager invMan;
    public static final NetworkManager network;
    
    @Mod.EventHandler
    public void init(final FMLPreInitializationEvent event) {
        CosmeticArmorReworked.network.registerPacket(1, PacketSyncCosArmor.class);
        CosmeticArmorReworked.network.registerPacket(2, PacketSetSkinArmor.class);
        CosmeticArmorReworked.network.registerPacket(3, PacketOpenCosArmorInventory.class);
        CosmeticArmorReworked.network.registerPacket(4, PacketOpenNormalInventory.class);
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)new GuiHandler());
        final Configuration config = new Configuration(event.getSuggestedConfigurationFile());
        config.load();
        ModConfigs.loadConfigs(config);
        if (event.getSide().isClient()) {
            MinecraftForge.EVENT_BUS.register((Object)new PlayerRenderHandler());
            MinecraftForge.EVENT_BUS.register((Object)(CosmeticArmorReworked.keyHandler = new KeyHandler()));
            MinecraftForge.EVENT_BUS.register((Object)new GuiEvents());
        }
        MinecraftForge.EVENT_BUS.register((Object)CosmeticArmorReworked.invMan);
    }
    
    @Mod.EventHandler
    public void onServerStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandClearCosArmor());
        CosmeticArmorReworked.invMan.onServerStarting();
    }
    
    @Mod.EventHandler
    public void onServerStopping(final FMLServerStoppingEvent event) {
        CosmeticArmorReworked.invMan.onServerStopping();
    }
    
    static {
        network = new NetworkManager("lain|nm|cos");
    }
}
