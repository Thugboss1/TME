// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.proxy;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.CustomModLoadingErrorDisplayException;
import net.minecraft.client.gui.GuiErrorScreen;
import codechicken.nei.init.NEIInitialization;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import codechicken.nei.config.KeyBindings;
import codechicken.nei.handler.KeyManager;
import codechicken.nei.client.render.WorldOverlayRenderer;
import codechicken.nei.ClientHandler;
import codechicken.nei.jei.gui.ContainerEventHandler;
import codechicken.lib.packet.ICustomPacketHandler;
import codechicken.lib.packet.PacketCustom;
import codechicken.nei.network.NEIClientPacketHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import codechicken.nei.handler.NEIClientEventHandler;
import net.minecraftforge.common.MinecraftForge;
import codechicken.nei.ItemMobSpawner;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class ProxyClient extends Proxy
{
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        ItemMobSpawner.register();
        MinecraftForge.EVENT_BUS.register((Object)NEIClientEventHandler.INSTANCE);
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        super.init(event);
        ItemMobSpawner.initRender();
        PacketCustom.assignHandler((Object)"NEI", (ICustomPacketHandler)new NEIClientPacketHandler());
        MinecraftForge.EVENT_BUS.register((Object)new ContainerEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)ClientHandler.INSTANCE);
        MinecraftForge.EVENT_BUS.register((Object)WorldOverlayRenderer.INSTANCE);
        KeyManager.trackers.add(WorldOverlayRenderer.INSTANCE);
        KeyBindings.register();
        NEIClientEventHandler.INSTANCE.init();
    }
    
    @Override
    public void loadComplete(final FMLLoadCompleteEvent event) {
        NEIInitialization.bootNEI();
    }
    
    @Override
    public RuntimeException throwCME(final String message) {
        final GuiScreen errorGui = (GuiScreen)new GuiErrorScreen(null, null) {
            public void func_146274_d() {
            }
            
            public void func_146282_l() {
            }
            
            public void func_73863_a(final int par1, final int par2, final float par3) {
                this.func_146276_q_();
                final String[] s_msg = message.split("\n");
                for (int i = 0; i < s_msg.length; ++i) {
                    this.func_73732_a(this.field_146289_q, s_msg[i], this.field_146294_l / 2, this.field_146295_m / 3 + 12 * i, -1);
                }
            }
        };
        final CustomModLoadingErrorDisplayException e = new CustomModLoadingErrorDisplayException() {
            public void initGui(final GuiErrorScreen errorScreen, final FontRenderer fontRenderer) {
                Minecraft.func_71410_x().func_147108_a(errorGui);
            }
            
            public void drawScreen(final GuiErrorScreen errorScreen, final FontRenderer fontRenderer, final int mouseRelX, final int mouseRelY, final float tickTime) {
            }
        };
        throw e;
    }
}
