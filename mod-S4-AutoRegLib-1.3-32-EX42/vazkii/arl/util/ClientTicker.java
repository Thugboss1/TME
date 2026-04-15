// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.util;

import java.util.ArrayDeque;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.Queue;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "autoreglib")
public final class ClientTicker
{
    public static int ticksInGame;
    public static float partialTicks;
    public static float delta;
    public static float total;
    private static Queue<Runnable> pendingActions;
    
    public static void addAction(final Runnable action) {
        if (FMLCommonHandler.instance().getSide().isClient()) {
            ClientTicker.pendingActions.add(action);
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static void calcDelta() {
        final float oldTotal = ClientTicker.total;
        ClientTicker.total = ClientTicker.ticksInGame + ClientTicker.partialTicks;
        ClientTicker.delta = ClientTicker.total - oldTotal;
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void renderTick(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            ClientTicker.partialTicks = event.renderTickTime;
        }
        else {
            calcDelta();
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void clientTickEnd(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            final GuiScreen gui = Minecraft.func_71410_x().field_71462_r;
            if (gui == null || !gui.func_73868_f()) {
                ++ClientTicker.ticksInGame;
                ClientTicker.partialTicks = 0.0f;
            }
            while (!ClientTicker.pendingActions.isEmpty()) {
                final Runnable action = ClientTicker.pendingActions.poll();
                if (action != null) {
                    action.run();
                }
            }
            calcDelta();
        }
    }
    
    static {
        ClientTicker.ticksInGame = 0;
        ClientTicker.partialTicks = 0.0f;
        ClientTicker.delta = 0.0f;
        ClientTicker.total = 0.0f;
        ClientTicker.pendingActions = new ArrayDeque<Runnable>();
    }
}
