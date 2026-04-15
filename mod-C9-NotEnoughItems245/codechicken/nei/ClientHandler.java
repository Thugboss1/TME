// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import codechicken.nei.client.render.WorldOverlayRenderer;
import codechicken.nei.handler.MagnetModeHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.gui.GuiWorldSelection;
import net.minecraft.client.gui.GuiMainMenu;
import codechicken.nei.handler.KeyManager;
import codechicken.lib.util.ClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientHandler
{
    public static final ClientHandler INSTANCE;
    private World lastworld;
    private GuiScreen lastGui;
    
    @SubscribeEvent
    public void tickEvent(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71441_e != null) {
            if (this.loadWorld((World)mc.field_71441_e)) {
                NEIClientConfig.setHasSMPCounterPart(false);
                NEIClientConfig.setInternalEnabled(false);
                if (!Minecraft.func_71410_x().func_71356_B() && ClientUtils.inWorld()) {
                    NEIClientConfig.loadWorld("remote/" + ClientUtils.getServerIP().replace(':', '~'));
                }
            }
            if (!NEIClientConfig.isEnabled()) {
                return;
            }
            KeyManager.tickKeyStates();
            if (mc.field_71462_r == null) {
                NEIController.processCreativeCycling(mc.field_71439_g.field_71071_by);
            }
        }
        final GuiScreen gui = mc.field_71462_r;
        if (gui != this.lastGui) {
            if (gui instanceof GuiMainMenu) {
                this.lastworld = null;
            }
            else if (gui instanceof GuiWorldSelection) {
                NEIClientConfig.reloadSaves();
            }
        }
        this.lastGui = gui;
    }
    
    public boolean loadWorld(final World world) {
        if (world != this.lastworld) {
            MagnetModeHandler.INSTANCE.nukeClientMagnetTracker();
            WorldOverlayRenderer.reset();
            this.lastworld = world;
            return true;
        }
        return false;
    }
    
    static {
        INSTANCE = new ClientHandler();
    }
}
