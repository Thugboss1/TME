// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import hellfirepvp.modularmachinery.common.command.CommandHand;
import net.minecraft.command.ICommand;
import hellfirepvp.modularmachinery.common.command.CommandSyntax;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import hellfirepvp.modularmachinery.common.network.PktInteractFluidTankGui;
import hellfirepvp.modularmachinery.common.network.PktSyncSelection;
import net.minecraftforge.fml.relauncher.Side;
import hellfirepvp.modularmachinery.common.network.PktCopyToClipboard;
import net.minecraft.launchwrapper.Launch;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import hellfirepvp.modularmachinery.common.CommonProxy;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "modularmachinery", name = "Modular Machinery", version = "1.11.1", dependencies = "required-after:forge@[14.21.0.2371,);after:crafttweaker@[4.0.4,);after:jei@[4.13.1.222,)", certificateFingerprint = "a0f0b759d895c15ceb3e3bcb5f3c2db7c582edf0", acceptedMinecraftVersions = "[1.12, 1.13)")
public class ModularMachinery
{
    public static final String MODID = "modularmachinery";
    public static final String NAME = "Modular Machinery";
    public static final String VERSION = "1.11.1";
    public static final String CLIENT_PROXY = "hellfirepvp.modularmachinery.client.ClientProxy";
    public static final String COMMON_PROXY = "hellfirepvp.modularmachinery.common.CommonProxy";
    public static final SimpleNetworkWrapper NET_CHANNEL;
    private static boolean devEnvChache;
    @Mod.Instance("modularmachinery")
    public static ModularMachinery instance;
    public static Logger log;
    @SidedProxy(clientSide = "hellfirepvp.modularmachinery.client.ClientProxy", serverSide = "hellfirepvp.modularmachinery.common.CommonProxy")
    public static CommonProxy proxy;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        event.getModMetadata().version = "1.11.1";
        ModularMachinery.log = event.getModLog();
        ModularMachinery.devEnvChache = Launch.blackboard.get("fml.deobfuscatedEnvironment");
        ModularMachinery.NET_CHANNEL.registerMessage((Class)PktCopyToClipboard.class, (Class)PktCopyToClipboard.class, 0, Side.CLIENT);
        ModularMachinery.NET_CHANNEL.registerMessage((Class)PktSyncSelection.class, (Class)PktSyncSelection.class, 1, Side.CLIENT);
        ModularMachinery.NET_CHANNEL.registerMessage((Class)PktInteractFluidTankGui.class, (Class)PktInteractFluidTankGui.class, 2, Side.SERVER);
        ModularMachinery.proxy.loadModData(event.getModConfigurationDirectory());
        ModularMachinery.proxy.preInit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        ModularMachinery.proxy.init();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ModularMachinery.proxy.postInit();
    }
    
    @Mod.EventHandler
    public void onServerStart(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandSyntax());
        event.registerServerCommand((ICommand)new CommandHand());
    }
    
    public static boolean isRunningInDevEnvironment() {
        return ModularMachinery.devEnvChache;
    }
    
    static {
        NET_CHANNEL = NetworkRegistry.INSTANCE.newSimpleChannel("modularmachinery");
        ModularMachinery.devEnvChache = false;
        FluidRegistry.enableUniversalBucket();
    }
}
