// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.servers;

import java.util.HashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.net.UnknownHostException;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.multiplayer.ServerData;
import java.util.Map;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.network.ServerPinger;
import net.minecraft.client.gui.GuiMultiplayer;
import java.util.concurrent.ThreadPoolExecutor;

public class ServerCache
{
    private static final ThreadPoolExecutor EXECUTOR;
    protected static GuiMultiplayer guiMultiplayer;
    protected static ServerPinger pinger;
    protected static GuiScreen lastScreen;
    protected static Map<String, ServerData> servers;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new ServerCache());
        new Thread(() -> {
            while (true) {
                try {
                    if (Minecraft.func_71410_x().field_71462_r != null && MenuCustomization.isMenuCustomizable(Minecraft.func_71410_x().field_71462_r)) {
                        pingServers();
                    }
                }
                catch (final Exception ex) {}
                try {
                    Thread.sleep(30000L);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
    
    @SubscribeEvent
    public void onDrawScreen(final GuiScreenEvent.DrawScreenEvent.Post e) {
        if (ServerCache.lastScreen != Minecraft.func_71410_x().field_71462_r) {
            new Thread(() -> {
                try {
                    pingServers();
                }
                catch (final Exception ex) {}
                return;
            }).start();
        }
        ServerCache.lastScreen = Minecraft.func_71410_x().field_71462_r;
        ServerCache.pinger.func_147223_a();
    }
    
    public static void cacheServer(final ServerData server) {
        if (server.field_78845_b != null) {
            try {
                server.field_78844_e = -1L;
                ServerCache.servers.put(server.field_78845_b, server);
                pingServers();
            }
            catch (final Exception ex) {}
        }
    }
    
    public static ServerData getServer(final String ip) {
        if (!ServerCache.servers.containsKey(ip)) {
            cacheServer(new ServerData(ip, ip, false));
        }
        return ServerCache.servers.get(ip);
    }
    
    public static void removeServer(final String ip) {
        ServerCache.servers.remove(ip);
    }
    
    public static void clear() {
        ServerCache.servers.clear();
    }
    
    public static void pingServers() {
        final List<ServerData> l = new ArrayList<ServerData>();
        l.addAll(ServerCache.servers.values());
        for (final ServerData d : l) {
            try {
                new Thread(() -> {
                    try {
                        pingServer(d);
                    }
                    catch (final Exception ex2) {}
                }).start();
            }
            catch (final Exception ex) {}
        }
    }
    
    protected static void pingServer(final ServerData server) {
        if (server != null) {
            try {
                final Minecraft mc = Minecraft.func_71410_x();
                if (!server.field_78841_f) {
                    server.field_78841_f = true;
                    server.field_78844_e = -2L;
                    server.field_78843_d = "";
                    server.field_78846_c = "";
                    ServerCache.EXECUTOR.submit(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                ServerCache.pinger.func_147224_a(server);
                            }
                            catch (final UnknownHostException var2) {
                                server.field_78844_e = -1L;
                                server.field_78843_d = TextFormatting.DARK_RED + I18n.func_135052_a("multiplayer.status.cannot_resolve", new Object[0]);
                            }
                            catch (final Exception var3) {
                                server.field_78844_e = -1L;
                                server.field_78843_d = TextFormatting.DARK_RED + I18n.func_135052_a("multiplayer.status.cannot_connect", new Object[0]);
                            }
                        }
                    });
                }
                final long startTime = System.currentTimeMillis();
                while (true) {
                    final long curTime = System.currentTimeMillis();
                    if (startTime + 15000L <= curTime) {
                        break;
                    }
                    if (server.field_78841_f && server.field_78844_e != -2L) {
                        break;
                    }
                    Thread.sleep(100L);
                }
                server.field_78841_f = false;
            }
            catch (final Exception ex) {}
        }
    }
    
    static {
        EXECUTOR = new ScheduledThreadPoolExecutor(5, new ThreadFactoryBuilder().setNameFormat("Server Pinger #%d").setDaemon(true).build());
        ServerCache.guiMultiplayer = new GuiMultiplayer((GuiScreen)null);
        ServerCache.pinger = ServerCache.guiMultiplayer.func_146789_i();
        ServerCache.lastScreen = null;
        ServerCache.servers = new HashMap<String, ServerData>();
    }
}
