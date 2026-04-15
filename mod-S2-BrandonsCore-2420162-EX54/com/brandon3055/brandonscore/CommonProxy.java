// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore;

import com.brandon3055.brandonscore.handlers.ProcessHandler;
import com.brandon3055.brandonscore.handlers.IProcess;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.server.MinecraftServer;
import codechicken.lib.packet.ICustomPacketHandler;
import codechicken.lib.packet.PacketCustom;
import com.brandon3055.brandonscore.network.ServerPacketHandler;
import com.brandon3055.brandonscore.integration.ModHelperBC;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import com.brandon3055.brandonscore.handlers.BCEventHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy
{
    public void preInit(final FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)new BCEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)new ModFeatureParser());
        ModHelperBC.init();
    }
    
    public void registerPacketHandlers() {
        PacketCustom.assignHandler((Object)"BCPCChannel", (ICustomPacketHandler)new ServerPacketHandler());
    }
    
    public boolean isDedicatedServer() {
        return true;
    }
    
    public MinecraftServer getMCServer() {
        return FMLCommonHandler.instance().getMinecraftServerInstance();
    }
    
    public World getClientWorld() {
        return null;
    }
    
    public boolean isOp(String paramString) {
        final MinecraftServer localMinecraftServer = FMLCommonHandler.instance().getMinecraftServerInstance();
        paramString = paramString.trim();
        for (final String str : localMinecraftServer.func_184103_al().func_152606_n()) {
            if (paramString.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isJumpKeyDown() {
        return false;
    }
    
    public boolean isSprintKeyDown() {
        return false;
    }
    
    public boolean isSneakKeyDown() {
        return false;
    }
    
    public boolean isCTRLKeyDown() {
        return false;
    }
    
    public EntityPlayer getClientPlayer() {
        return null;
    }
    
    public void setChatAtIndex(final ITextComponent chat, final int index) {
    }
    
    public void addProcess(final IProcess iProcess) {
        ProcessHandler.addProcess(iProcess);
    }
    
    public void registerModFeatures(final String modid) {
        ModFeatureParser.registerMod(modid);
    }
    
    public void runSidedProcess(final IProcess process) {
        ProcessHandler.addProcess(process);
    }
    
    public void resetEffectRenderer(final World world) {
    }
}
