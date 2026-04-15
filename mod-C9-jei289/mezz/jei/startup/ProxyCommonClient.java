// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.startup;

import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.event.TextureStitchEvent;
import mezz.jei.util.Log;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import net.minecraftforge.fml.client.FMLClientHandler;
import mezz.jei.network.packets.PacketJei;
import mezz.jei.gui.overlay.IngredientListOverlay;
import mezz.jei.runtime.JeiRuntime;
import mezz.jei.Internal;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.network.NetworkManager;
import net.minecraftforge.fml.common.eventhandler.Event;
import mezz.jei.config.ServerInfo;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import com.google.common.base.Preconditions;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.Minecraft;
import mezz.jei.config.KeyBindings;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import mezz.jei.plugins.jei.JEIInternalPlugin;
import java.util.Iterator;
import mezz.jei.plugins.vanilla.VanillaPlugin;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import net.minecraftforge.common.MinecraftForge;
import mezz.jei.config.Config;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import mezz.jei.network.PacketHandlerClient;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import javax.annotation.Nullable;
import mezz.jei.gui.textures.Textures;
import mezz.jei.gui.textures.JeiTextureMap;
import mezz.jei.api.IModPlugin;
import java.util.List;

public class ProxyCommonClient extends ProxyCommon
{
    private List<IModPlugin> plugins;
    private final JeiStarter starter;
    private final JeiTextureMap textureMap;
    @Nullable
    private Textures textures;
    
    public ProxyCommonClient() {
        this.plugins = new ArrayList<IModPlugin>();
        this.starter = new JeiStarter();
        this.textureMap = new JeiTextureMap("textures");
    }
    
    private static void initVersionChecker() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("curseProjectName", "jei");
        compound.func_74778_a("curseFilenameParser", "jei_1.12.2-[].jar");
        FMLInterModComms.sendRuntimeMessage((Object)"jei", "VersionChecker", "addCurseCheck", compound);
    }
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        final PacketHandlerClient packetHandler = new PacketHandlerClient();
        (this.channel = NetworkRegistry.INSTANCE.newEventDrivenChannel("jei")).register((Object)packetHandler);
        Config.preInit(event);
        initVersionChecker();
        final ASMDataTable asmDataTable = event.getAsmData();
        this.plugins = AnnotatedInstanceUtil.getModPlugins(asmDataTable);
        final IModPlugin vanillaPlugin = this.getVanillaPlugin(this.plugins);
        if (vanillaPlugin != null) {
            this.plugins.remove(vanillaPlugin);
            this.plugins.add(0, vanillaPlugin);
        }
        final IModPlugin jeiInternalPlugin = this.getJeiInternalPlugin(this.plugins);
        if (jeiInternalPlugin != null) {
            this.plugins.remove(jeiInternalPlugin);
            this.plugins.add(jeiInternalPlugin);
        }
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Nullable
    private IModPlugin getVanillaPlugin(final List<IModPlugin> modPlugins) {
        for (final IModPlugin modPlugin : modPlugins) {
            if (modPlugin instanceof VanillaPlugin) {
                return modPlugin;
            }
        }
        return null;
    }
    
    @Nullable
    private IModPlugin getJeiInternalPlugin(final List<IModPlugin> modPlugins) {
        for (final IModPlugin modPlugin : modPlugins) {
            if (modPlugin instanceof JEIInternalPlugin) {
                return modPlugin;
            }
        }
        return null;
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        KeyBindings.init();
        final Minecraft minecraft = Minecraft.func_71410_x();
        minecraft.field_71446_o.func_110580_a(this.textureMap.getLocation(), (ITickableTextureObject)this.textureMap);
    }
    
    @Override
    public void loadComplete(final FMLLoadCompleteEvent event) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final IReloadableResourceManager reloadableResourceManager = (IReloadableResourceManager)minecraft.func_110442_L();
        reloadableResourceManager.func_110542_a(resourceManager -> {
            if (this.starter.hasStarted()) {
                if (Config.isDebugModeEnabled()) {
                    Log.get().info("Restarting JEI.", (Throwable)new RuntimeException("Stack trace for debugging"));
                }
                else {
                    Log.get().info("Restarting JEI.");
                }
                Preconditions.checkNotNull((Object)this.textures);
                this.starter.start(this.plugins, this.textures);
            }
        });
        Preconditions.checkNotNull((Object)this.textures);
        this.starter.start(this.plugins, this.textures);
    }
    
    @SubscribeEvent
    public void onClientConnectedToServer(final FMLNetworkEvent.ClientConnectedToServerEvent event) {
        if (!event.isLocal() && !event.getConnectionType().equals("MODDED")) {
            ServerInfo.onConnectedToServer(false);
        }
        final NetworkManager networkManager = event.getManager();
        Config.syncWorldConfig(networkManager);
        MinecraftForge.EVENT_BUS.post((Event)new PlayerJoinedWorldEvent());
    }
    
    private static void reloadItemList() {
        final JeiRuntime runtime = Internal.getRuntime();
        if (runtime != null) {
            final IngredientListOverlay ingredientListOverlay = runtime.getIngredientListOverlay();
            ingredientListOverlay.rebuildItemFilter();
        }
    }
    
    @Override
    public void sendPacketToServer(final PacketJei packet) {
        final NetHandlerPlayClient netHandler = FMLClientHandler.instance().getClient().func_147114_u();
        if (netHandler != null && ServerInfo.isJeiOnServer()) {
            netHandler.func_147297_a((Packet)packet.getPacket());
        }
    }
    
    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent eventArgs) {
        if ("jei".equals(eventArgs.getModID())) {
            if (Config.syncAllConfig()) {
                reloadItemList();
            }
        }
        else if (this.starter.hasStarted()) {
            Config.checkForModNameFormatOverride();
        }
    }
    
    @SubscribeEvent
    public void onWorldSave(final WorldEvent.Save event) {
        try {
            Config.saveFilterText();
        }
        catch (final RuntimeException e) {
            Log.get().error("Failed to save filter text.", (Throwable)e);
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void handleTextureRemap(final TextureStitchEvent.Pre event) {
        this.textures = new Textures(this.textureMap);
    }
}
