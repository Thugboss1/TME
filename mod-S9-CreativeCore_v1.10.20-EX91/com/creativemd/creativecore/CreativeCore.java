// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.common.MinecraftForge;
import com.creativemd.creativecore.common.config.sync.ConfigurationClientPacket;
import com.creativemd.creativecore.common.config.sync.ConfigurationChangePacket;
import com.creativemd.creativecore.common.config.sync.ConfigurationPacket;
import com.creativemd.creativecore.common.packet.gui.GuiNBTPacket;
import com.creativemd.creativecore.common.packet.gui.ContainerControlUpdatePacket;
import com.creativemd.creativecore.common.packet.BlockUpdatePacket;
import com.creativemd.creativecore.common.packet.gui.OpenGuiPacket;
import com.creativemd.creativecore.common.packet.gui.GuiLayerPacket;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;
import com.creativemd.creativecore.common.packet.gui.GuiUpdatePacket;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import com.creativemd.creativecore.common.entity.EntitySit;
import net.minecraft.util.ResourceLocation;
import com.creativemd.creativecore.common.config.gui.SubGuiClientSync;
import com.creativemd.creativecore.common.config.holder.ICreativeConfigHolder;
import com.creativemd.creativecore.common.config.gui.SubGuiConfig;
import com.creativemd.creativecore.common.gui.premade.SubContainerEmpty;
import com.creativemd.creativecore.common.gui.container.SubContainer;
import com.n247s.api.eventapi.eventsystem.CustomEventSubscribe;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlClickEvent;
import com.creativemd.creativecore.client.avatar.Avatar;
import com.creativemd.creativecore.common.gui.controls.gui.GuiAvatarLabel;
import com.creativemd.creativecore.client.avatar.AvatarItemStack;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import com.creativemd.creativecore.common.gui.controls.gui.GuiStateButton;
import com.creativemd.creativecore.common.gui.controls.gui.GuiProgressBar;
import com.creativemd.creativecore.common.gui.controls.gui.GuiTextfield;
import com.creativemd.creativecore.common.gui.controls.gui.GuiCheckBox;
import com.creativemd.creativecore.common.gui.controls.gui.GuiButton;
import com.creativemd.creativecore.common.gui.controls.gui.GuiLabel;
import com.creativemd.creativecore.common.gui.controls.gui.GuiScrollBox;
import com.creativemd.creativecore.common.gui.container.SubGui;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import com.creativemd.creativecore.common.gui.opener.CustomGuiHandler;
import net.minecraftforge.fml.common.network.IGuiHandler;
import com.creativemd.creativecore.common.gui.opener.GuiHandler;
import com.creativemd.creativecore.common.packet.CreativeSplittedMessageHandler;
import com.creativemd.creativecore.common.packet.SplittedPacketReceiver;
import com.creativemd.creativecore.common.packet.CreativeMessageHandler;
import com.creativemd.creativecore.common.packet.PacketReciever;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.creativemd.creativecore.common.config.holder.CreativeConfigRegistry;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.client.CreativeCoreClient;
import net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent;
import com.creativemd.creativecore.server.command.ConfigCommand;
import net.minecraft.command.ICommand;
import com.creativemd.creativecore.server.command.GuiCommand;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.creativemd.creativecore.common.config.event.ConfigEventHandler;
import com.creativemd.creativecore.common.event.CreativeTickHandler;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "creativecore", version = "1.10.0", name = "CreativeCore", acceptedMinecraftVersions = "", guiFactory = "com.creativemd.creativecore.client.CreativeCoreSettings")
public class CreativeCore
{
    public static final String modid = "creativecore";
    public static final String version = "1.10.0";
    @Mod.Instance("creativecore")
    public static CreativeCore instance;
    public static final Logger LOGGER;
    public static SimpleNetworkWrapper network;
    public static CreativeTickHandler guiTickHandler;
    public static ConfigEventHandler configHandler;
    public static CreativeCoreConfig config;
    
    @Mod.EventHandler
    public void onServerStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new GuiCommand());
        event.registerServerCommand((ICommand)new ConfigCommand());
    }
    
    @Mod.EventHandler
    public void onBeforeServerStarting(final FMLServerAboutToStartEvent event) {
        CreativeCore.configHandler.serverStarting();
    }
    
    @SideOnly(Side.CLIENT)
    public void loadClientSide(final boolean late) {
        if (late) {
            CreativeCoreClient.doClientThingsLate();
        }
        else {
            CreativeCoreClient.doClientThings();
        }
    }
    
    @Mod.EventHandler
    public void PreInit(final FMLPreInitializationEvent event) {
        event.getModMetadata().version = "1.10.0";
        CreativeCore.configHandler = new ConfigEventHandler(event.getModConfigurationDirectory(), CreativeCore.LOGGER);
        CreativeCore.config = new CreativeCoreConfig();
        CreativeConfigRegistry.ROOT.registerValue("creativecore", CreativeCore.config);
        CreativeConfigRegistry.load("creativecore", Side.CLIENT);
        if (FMLCommonHandler.instance().getSide().isClient()) {
            this.loadClientSide(false);
        }
    }
    
    @Mod.EventHandler
    public void Init(final FMLInitializationEvent event) {
        (CreativeCore.network = NetworkRegistry.INSTANCE.newSimpleChannel("creativemd")).registerMessage((Class)PacketReciever.class, (Class)CreativeMessageHandler.class, 0, Side.CLIENT);
        CreativeCore.network.registerMessage((Class)PacketReciever.class, (Class)CreativeMessageHandler.class, 0, Side.SERVER);
        CreativeCore.network.registerMessage((Class)SplittedPacketReceiver.class, (Class)CreativeSplittedMessageHandler.class, 1, Side.CLIENT);
        CreativeCore.network.registerMessage((Class)SplittedPacketReceiver.class, (Class)CreativeSplittedMessageHandler.class, 1, Side.SERVER);
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)new GuiHandler());
        GuiHandler.registerGuiHandler("test-gui", new CustomGuiHandler() {
            @SideOnly(Side.CLIENT)
            @Override
            public SubGui getGui(final EntityPlayer player, final NBTTagCompound nbt) {
                return new SubGui("test-gui", 200, 200) {
                    @Override
                    public void createControls() {
                        final GuiScrollBox box = new GuiScrollBox("box", 0, 0, 150, 150);
                        box.controls.add(new GuiLabel("Test", 0, 0, 194, 20, -1));
                        box.controls.add(new GuiButton("dialog", 0, 20) {
                            @Override
                            public void onClicked(final int x, final int y, final int button) {
                                SubGui.this.openYesNoDialog("Really?");
                            }
                        });
                        box.controls.add(new GuiCheckBox("bad?", 0, 40, false).setCustomTooltip("Tooltip"));
                        box.controls.add(new GuiTextfield("example", 0, 60, 140, 14));
                        box.controls.add(new GuiProgressBar("progress", 0, 80, 120, 14, 100.0, 30.45));
                        box.controls.add(new GuiStateButton("states", 0, 0, 100, new String[] { "first entry", "second", "third" }));
                        box.controls.add(new GuiAvatarLabel("avatar", 0, 130, -1, new AvatarItemStack(new ItemStack(Blocks.field_150462_ai))) {
                            @Override
                            public void onClicked(final int x, final int y, final int button) {
                            }
                        });
                        this.controls.add(box);
                    }
                    
                    @CustomEventSubscribe
                    public void clicked(final GuiControlClickEvent event) {
                        if (event.source.is("bad?")) {
                            final GuiProgressBar guiProgressBar = (GuiProgressBar)this.get("progress");
                            ++guiProgressBar.pos;
                            if (((GuiProgressBar)this.get("progress")).pos > ((GuiProgressBar)this.get("progress")).max) {
                                ((GuiProgressBar)this.get("progress")).pos = 0.0;
                            }
                        }
                    }
                };
            }
            
            @Override
            public SubContainer getContainer(final EntityPlayer player, final NBTTagCompound nbt) {
                return new SubContainerEmpty(player);
            }
        });
        GuiHandler.registerGuiHandler("config", new CustomGuiHandler() {
            @Override
            public SubContainer getContainer(final EntityPlayer player, final NBTTagCompound nbt) {
                return new SubContainerEmpty(player);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public SubGui getGui(final EntityPlayer player, final NBTTagCompound nbt) {
                return new SubGuiConfig(CreativeConfigRegistry.ROOT, Side.SERVER);
            }
        });
        GuiHandler.registerGuiHandler("clientconfig", new CustomGuiHandler() {
            @Override
            public SubContainer getContainer(final EntityPlayer player, final NBTTagCompound nbt) {
                return new SubContainerEmpty(player);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public SubGui getGui(final EntityPlayer player, final NBTTagCompound nbt) {
                return new SubGuiClientSync(CreativeConfigRegistry.ROOT);
            }
        });
        EntityRegistry.registerModEntity(new ResourceLocation("creativecore", "sit"), (Class)EntitySit.class, "Sit", 0, (Object)this, 250, 250, true);
        CreativeCorePacket.registerPacket(GuiUpdatePacket.class);
        CreativeCorePacket.registerPacket(GuiLayerPacket.class);
        CreativeCorePacket.registerPacket(OpenGuiPacket.class);
        CreativeCorePacket.registerPacket(BlockUpdatePacket.class);
        CreativeCorePacket.registerPacket(ContainerControlUpdatePacket.class);
        CreativeCorePacket.registerPacket(GuiNBTPacket.class);
        CreativeCorePacket.registerPacket(ConfigurationPacket.class);
        CreativeCorePacket.registerPacket(ConfigurationChangePacket.class);
        CreativeCorePacket.registerPacket(ConfigurationClientPacket.class);
        MinecraftForge.EVENT_BUS.register((Object)CreativeCore.guiTickHandler);
        if (FMLCommonHandler.instance().getSide().isClient()) {
            this.loadClientSide(true);
        }
    }
    
    static {
        CreativeCore.instance = new CreativeCore();
        LOGGER = LogManager.getLogger("creativecore");
        CreativeCore.guiTickHandler = new CreativeTickHandler();
    }
}
