// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator.proxy;

import xyz.vsngamer.elevator.ElevatorHandler;
import net.minecraftforge.common.MinecraftForge;

public class ClientProxy implements IProxy
{
    @Override
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)new ElevatorHandler());
    }
}
