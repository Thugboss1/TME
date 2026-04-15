// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.config;

import java.io.File;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import slimeknights.mantle.network.AbstractPacket;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.mantle.network.NetworkWrapper;

class ExampleSync
{
    static NetworkWrapper networkWrapper;
    static ExampleSync INSTANCE;
    @SideOnly(Side.CLIENT)
    private static boolean needsRestart;
    
    static void setup() {
        (ExampleSync.networkWrapper = new NetworkWrapper("mantle:example")).registerPacketClient(ExampleSyncPacketImpl.class);
        ExampleSync.INSTANCE = new ExampleSync();
    }
    
    @SubscribeEvent
    @SideOnly(Side.SERVER)
    public void playerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        if (event.player instanceof EntityPlayerMP && FMLCommonHandler.instance().getSide().isServer()) {
            final ExampleSyncPacketImpl packet = new ExampleSyncPacketImpl();
            ExampleSync.networkWrapper.network.sendTo((IMessage)packet, (EntityPlayerMP)event.player);
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void playerJoinedWorld(final TickEvent.ClientTickEvent event) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (ExampleSync.needsRestart) {
            player.func_145747_a((ITextComponent)new TextComponentString("Configs synced with server. Configs require a restart"));
        }
        else {
            player.func_145747_a((ITextComponent)new TextComponentString("Configs synced with server."));
        }
        MinecraftForge.EVENT_BUS.unregister((Object)this);
    }
    
    static class ExampleConfig extends AbstractConfig
    {
        static ExampleConfig INSTANCE;
        ExampleConfigFile exampleConfigFile;
        
        public void onPreInit(final FMLPreInitializationEvent event) {
            this.exampleConfigFile = this.load(new ExampleConfigFile(event.getModConfigurationDirectory()), ExampleConfigFile.class);
            if (event.getSide().isServer()) {
                MinecraftForge.EVENT_BUS.register((Object)ExampleConfig.INSTANCE);
            }
        }
        
        static {
            ExampleConfig.INSTANCE = new ExampleConfig();
        }
    }
    
    static class ExampleConfigFile extends AbstractConfigFile
    {
        public ExampleConfigFile(final File configFolder) {
            super(configFolder, "exampleconfigfile");
        }
        
        @Override
        public void insertDefaults() {
        }
        
        @Override
        protected int getConfigVersion() {
            return 1;
        }
    }
    
    static class ExampleSyncPacketImpl extends AbstractConfigSyncPacket
    {
        @Override
        protected AbstractConfig getConfig() {
            return ExampleConfig.INSTANCE;
        }
        
        @Override
        protected boolean sync() {
            if (super.sync()) {
                MinecraftForge.EVENT_BUS.register((Object)ExampleSync.INSTANCE);
                return true;
            }
            return false;
        }
    }
}
