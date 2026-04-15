// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import java.util.HashMap;
import net.minecraft.client.particle.Particle;
import com.feed_the_beast.ftblib.lib.client.ParticleColoredDust;
import net.minecraft.world.World;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.FTBLibConfig;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;
import com.feed_the_beast.ftblib.command.client.CommandListAdvancements;
import com.feed_the_beast.ftblib.command.client.CommandPrintState;
import com.feed_the_beast.ftblib.command.client.CommandPrintItem;
import com.feed_the_beast.ftblib.command.client.CommandSimulateButton;
import net.minecraft.command.ICommand;
import com.feed_the_beast.ftblib.command.client.CommandClientConfig;
import net.minecraftforge.client.ClientCommandHandler;
import org.lwjgl.opengl.Display;
import com.feed_the_beast.ftblib.lib.gui.misc.ChunkSelectorMap;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IReloadableResourceManager;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import com.feed_the_beast.ftblib.lib.icon.PlayerHeadIcon;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.util.Map;
import com.feed_the_beast.ftblib.FTBLibCommon;

public class FTBLibClient extends FTBLibCommon
{
    public static final Map<String, ClientConfig> CLIENT_CONFIG_MAP;
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        FTBLibClientConfig.sync();
        ClientUtils.localPlayerHead = new PlayerHeadIcon(Minecraft.func_71410_x().func_110432_I().func_148256_e().getId());
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)FTBLibClientConfigManager.INSTANCE);
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)SidebarButtonManager.INSTANCE);
        ChunkSelectorMap.setMap(new BuiltinChunkMap());
        if (System.getProperty("ftbdevenvironment", "0").equals("1")) {
            Display.setTitle(Minecraft.func_71410_x().func_175600_c() + " Dev :: " + Minecraft.func_71410_x().func_110432_I().func_111285_a());
        }
    }
    
    @Override
    public void postInit() {
        super.postInit();
        ClientCommandHandler.instance.func_71560_a((ICommand)new CommandClientConfig());
        ClientCommandHandler.instance.func_71560_a((ICommand)new CommandSimulateButton());
        ClientCommandHandler.instance.func_71560_a((ICommand)new CommandPrintItem());
        ClientCommandHandler.instance.func_71560_a((ICommand)new CommandPrintState());
        ClientCommandHandler.instance.func_71560_a((ICommand)new CommandListAdvancements());
    }
    
    @Override
    public void handleClientMessage(final MessageToClient message) {
        if (FTBLibConfig.debugging.log_network) {
            FTBLib.LOGGER.info("Net RX: " + message.getClass().getName());
        }
        message.onMessage();
    }
    
    @Override
    public void spawnDust(final World world, final double x, final double y, final double z, final float r, final float g, final float b, final float a) {
        ClientUtils.spawnParticle((Particle)new ParticleColoredDust(world, x, y, z, r, g, b, a));
    }
    
    @Override
    public long getWorldTime() {
        return (Minecraft.func_71410_x().field_71441_e == null) ? super.getWorldTime() : Minecraft.func_71410_x().field_71441_e.func_82737_E();
    }
    
    static {
        CLIENT_CONFIG_MAP = new HashMap<String, ClientConfig>();
    }
}
