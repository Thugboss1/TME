// 
// Decompiled by Procyon v0.6.0
// 

package net.blay09.mods.tcinventoryscan;

import net.minecraftforge.fml.common.network.NetworkCheckHandler;
import net.minecraftforge.fml.relauncher.Side;
import java.util.Map;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.blay09.mods.tcinventoryscan.net.NetworkHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "tcinventoryscan", name = "Thaumic Inventory Scanning", acceptableRemoteVersions = "*", dependencies = "required-after:thaumcraft", acceptedMinecraftVersions = "[1.12.2]")
public class TCInventoryScanning
{
    public static final String MOD_ID = "tcinventoryscan";
    @SidedProxy(clientSide = "net.blay09.mods.tcinventoryscan.client.ClientProxy", serverSide = "net.blay09.mods.tcinventoryscan.CommonProxy")
    public static CommonProxy proxy;
    public static boolean isServerSideInstalled;
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        TCInventoryScanning.proxy.init(event);
        NetworkHandler.init();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        TCInventoryScanning.proxy.postInit(event);
    }
    
    @NetworkCheckHandler
    public boolean checkNetwork(final Map<String, String> map, final Side side) {
        if (side == Side.SERVER) {
            TCInventoryScanning.isServerSideInstalled = map.containsKey("tcinventoryscan");
        }
        return true;
    }
}
