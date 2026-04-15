// 
// Decompiled by Procyon v0.6.0
// 

package assets.minecraft.optifine.client;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.common.MinecraftForge;

public abstract class SysTimer implements Runnable
{
    private final long stamp;
    
    public SysTimer(final long stamp) {
        this.stamp = stamp;
    }
    
    public void start() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        FMLCommonHandler.instance().bus().register((Object)this);
    }
    
    public void stop() {
        MinecraftForge.EVENT_BUS.unregister((Object)this);
        FMLCommonHandler.instance().bus().unregister((Object)this);
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.RenderTickEvent event) {
        if (Minecraft.func_71410_x().field_71439_g == null) {
            this.stop();
        }
        else if (Minecraft.func_71386_F() >= this.stamp) {
            this.stop();
            this.run();
        }
    }
}
