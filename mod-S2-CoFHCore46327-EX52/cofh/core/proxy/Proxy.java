// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.proxy;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IThreadListener;
import net.minecraft.world.World;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.text.ITextComponent;
import cofh.core.key.IKeyBinding;
import cofh.core.key.KeyHandlerCore;
import cofh.core.key.KeyBindingItemMultiMode;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class Proxy
{
    public void preInit(final FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)EventHandler.INSTANCE);
    }
    
    public void initialize(final FMLInitializationEvent event) {
        this.registerKeyBinds();
    }
    
    public void postInit(final FMLPostInitializationEvent event) {
    }
    
    public void registerKeyBinds() {
        KeyHandlerCore.addServerKeyBind(KeyBindingItemMultiMode.INSTANCE);
    }
    
    public int getKeyBind(final String key) {
        return 0;
    }
    
    public void addIndexedChatMessage(final ITextComponent chat, final int index) {
    }
    
    public boolean isOp(String playerName) {
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        playerName = playerName.trim();
        for (final String opName : server.func_184103_al().func_152606_n()) {
            if (playerName.equalsIgnoreCase(opName)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isClient() {
        return false;
    }
    
    public World getClientWorld() {
        return null;
    }
    
    public IThreadListener getClientListener() {
        return null;
    }
    
    public IThreadListener getServerListener() {
        return (IThreadListener)FMLCommonHandler.instance().getMinecraftServerInstance();
    }
    
    public EntityPlayer findPlayer(final String player) {
        return null;
    }
    
    public EntityPlayer getClientPlayer() {
        return null;
    }
    
    public List<EntityPlayer> getPlayerList() {
        final List<EntityPlayer> result = new LinkedList<EntityPlayer>();
        for (int i = 0; i < FMLCommonHandler.instance().getMinecraftServerInstance().field_71305_c.length; ++i) {
            if (FMLCommonHandler.instance().getMinecraftServerInstance().field_71305_c[i] != null) {
                result.addAll(FMLCommonHandler.instance().getMinecraftServerInstance().field_71305_c[i].field_73010_i);
            }
        }
        return result;
    }
    
    public void updateFriendListGui() {
    }
}
