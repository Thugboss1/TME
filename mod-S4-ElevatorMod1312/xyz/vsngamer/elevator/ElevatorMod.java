// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator;

import xyz.vsngamer.elevator.network.NetworkHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import xyz.vsngamer.elevator.proxy.IProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "elevatorid", name = "Elevator Mod", version = "1.3.12", acceptedMinecraftVersions = "[1.12.2]")
public class ElevatorMod
{
    @Mod.Instance
    public static ElevatorMod instance;
    @SidedProxy(clientSide = "xyz.vsngamer.elevator.proxy.ClientProxy", serverSide = "xyz.vsngamer.elevator.proxy.ServerProxy")
    public static IProxy proxy;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ElevatorMod.proxy.preInit();
        NetworkHandler.init();
    }
}
