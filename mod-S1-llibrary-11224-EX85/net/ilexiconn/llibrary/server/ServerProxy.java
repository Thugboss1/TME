// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.ilexiconn.llibrary.server.network.SnackbarMessage;
import net.ilexiconn.llibrary.server.snackbar.Snackbar;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.world.WorldServer;
import net.ilexiconn.llibrary.server.network.AbstractMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.ilexiconn.llibrary.server.update.UpdateHandler;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraftforge.common.capabilities.Capability;
import net.ilexiconn.llibrary.server.capability.EntityDataCapabilityImplementation;
import net.ilexiconn.llibrary.server.capability.EntityDataCapabilityStorage;
import net.ilexiconn.llibrary.server.capability.IEntityDataCapability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.ilexiconn.llibrary.server.entity.EntityPropertiesHandler;
import net.minecraftforge.common.MinecraftForge;

public class ServerProxy
{
    public void onPreInit() {
        MinecraftForge.EVENT_BUS.register((Object)ServerEventHandler.INSTANCE);
        MinecraftForge.EVENT_BUS.register((Object)EntityPropertiesHandler.INSTANCE);
        CapabilityManager.INSTANCE.register((Class)IEntityDataCapability.class, (Capability.IStorage)new EntityDataCapabilityStorage(), (Class)EntityDataCapabilityImplementation.class);
    }
    
    public void onInit() {
    }
    
    public void onPostInit() {
        if (LLibrary.CONFIG.hasVersionCheck()) {
            UpdateHandler.INSTANCE.searchForUpdates();
        }
    }
    
    public <T extends AbstractMessage<T>> void handleMessage(final T message, final MessageContext messageContext) {
        final WorldServer world = (WorldServer)messageContext.getServerHandler().field_147369_b.field_70170_p;
        world.func_152344_a(() -> message.onServerReceived(FMLCommonHandler.instance().getMinecraftServerInstance(), message, (EntityPlayer)messageContext.getServerHandler().field_147369_b, messageContext));
    }
    
    public float getPartialTicks() {
        return 0.0f;
    }
    
    public void showSnackbar(final Snackbar snackbar) {
        LLibrary.NETWORK_WRAPPER.sendToAll((IMessage)new SnackbarMessage(snackbar));
    }
    
    public void setTPS(final float tickRate) {
    }
}
