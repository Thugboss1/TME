// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client;

import com.brandon3055.brandonscore.registry.ModFeatureParser;
import com.brandon3055.brandonscore.handlers.IProcess;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.world.World;
import net.minecraft.server.MinecraftServer;
import codechicken.lib.packet.ICustomPacketHandler;
import codechicken.lib.packet.PacketCustom;
import com.brandon3055.brandonscore.network.ClientPacketHandler;
import net.minecraft.command.ICommand;
import com.brandon3055.brandonscore.command.BCClientCommands;
import net.minecraftforge.client.ClientCommandHandler;
import com.brandon3055.brandonscore.utils.BCProfiler;
import com.brandon3055.brandonscore.lib.DLRSCache;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import com.brandon3055.brandonscore.utils.ModelUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.brandon3055.brandonscore.CommonProxy;

public class ClientProxy extends CommonProxy
{
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        BCEffectHandler.iniEffectRenderer();
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)new ModelUtils());
        MinecraftForge.EVENT_BUS.register((Object)new BCClientEventHandler());
        DLRSCache.initialize();
        ProcessHandlerClient.init();
        BCProfiler.init();
        ClientCommandHandler.instance.func_71560_a((ICommand)new BCClientCommands());
    }
    
    @Override
    public void registerPacketHandlers() {
        super.registerPacketHandlers();
        PacketCustom.assignHandler((Object)"BCPCChannel", (ICustomPacketHandler)new ClientPacketHandler());
    }
    
    @Override
    public boolean isDedicatedServer() {
        return false;
    }
    
    @Override
    public MinecraftServer getMCServer() {
        return super.getMCServer();
    }
    
    @Override
    public World getClientWorld() {
        return (World)Minecraft.func_71410_x().field_71441_e;
    }
    
    @Override
    public boolean isJumpKeyDown() {
        return Minecraft.func_71410_x().field_71474_y.field_74314_A.func_151470_d();
    }
    
    @Override
    public boolean isSneakKeyDown() {
        return Minecraft.func_71410_x().field_71474_y.field_74311_E.func_151470_d();
    }
    
    @Override
    public boolean isSprintKeyDown() {
        return Minecraft.func_71410_x().field_71474_y.field_151444_V.func_151470_d();
    }
    
    @Override
    public boolean isCTRLKeyDown() {
        return GuiScreen.func_146271_m();
    }
    
    @Override
    public EntityPlayer getClientPlayer() {
        return (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
    }
    
    @Override
    public void setChatAtIndex(final ITextComponent chat, final int index) {
        if (chat == null) {
            Minecraft.func_71410_x().field_71456_v.func_146158_b().func_146242_c(index);
        }
        else {
            Minecraft.func_71410_x().field_71456_v.func_146158_b().func_146234_a(chat, index);
        }
    }
    
    @Override
    public void addProcess(final IProcess iProcess) {
        ProcessHandlerClient.addProcess(iProcess);
    }
    
    @Override
    public void registerModFeatures(final String modid) {
        super.registerModFeatures(modid);
        ModFeatureParser.registerModRendering(modid);
    }
    
    @Override
    public void runSidedProcess(final IProcess process) {
        ProcessHandlerClient.addProcess(process);
    }
    
    @Override
    public void resetEffectRenderer(final World world) {
        BCEffectHandler.effectRenderer.clearEffects(world);
    }
}
