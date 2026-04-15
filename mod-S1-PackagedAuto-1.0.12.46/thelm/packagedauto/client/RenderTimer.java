// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.client;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.Minecraft;

public class RenderTimer
{
    public static final RenderTimer INSTANCE;
    private Minecraft mc;
    private int ticks;
    
    private RenderTimer() {
        this.mc = Minecraft.func_71410_x();
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public int getTicks() {
        return this.ticks;
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START || this.mc.field_71441_e == null || this.mc.field_71439_g == null || this.mc.func_147113_T()) {
            return;
        }
        this.ticks = (this.ticks + 1 & 0x1FFFFF);
    }
    
    static {
        INSTANCE = new RenderTimer();
    }
}
