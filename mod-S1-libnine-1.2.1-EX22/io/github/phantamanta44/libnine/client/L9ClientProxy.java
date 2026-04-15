// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client;

import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.server.MinecraftServer;
import java.util.Collections;
import java.util.List;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.ICommand;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import io.github.phantamanta44.libnine.client.event.MultiBlockDebugRenderHandler;
import io.github.phantamanta44.libnine.client.event.ClientTickHandler;
import net.minecraftforge.common.MinecraftForge;
import io.github.phantamanta44.libnine.util.render.shader.ShaderUtils;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.world.World;
import io.github.phantamanta44.libnine.tile.L9TileEntity;
import io.github.phantamanta44.libnine.Registrar;
import io.github.phantamanta44.libnine.client.model.L9Models;
import io.github.phantamanta44.libnine.L9CommonProxy;

public class L9ClientProxy extends L9CommonProxy
{
    public L9ClientProxy() {
        L9Models.registerModels();
    }
    
    @Override
    protected Registrar initRegistrar() {
        return new ClientRegistrar();
    }
    
    @Override
    public void dispatchTileUpdate(final L9TileEntity tile) {
        if (!tile.func_145831_w().field_72995_K) {
            super.dispatchTileUpdate(tile);
        }
    }
    
    @Override
    public World getAnySidedWorld() {
        return (World)(FMLCommonHandler.instance().getEffectiveSide().isClient() ? Minecraft.func_71410_x().field_71441_e : super.getAnySidedWorld());
    }
    
    @Nullable
    @Override
    public World getDimensionWorld(final int dim) {
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final World world = (World)Minecraft.func_71410_x().field_71441_e;
            return (world.field_73011_w.getDimension() == dim) ? world : null;
        }
        return super.getDimensionWorld(dim);
    }
    
    @Override
    protected void onPreInit(final FMLPreInitializationEvent event) {
        ShaderUtils.registerReloadHook();
        super.onPreInit(event);
        MinecraftForge.EVENT_BUS.register((Object)new ClientTickHandler());
        MinecraftForge.EVENT_BUS.register((Object)new MultiBlockDebugRenderHandler());
    }
    
    @Override
    protected void onInit(final FMLInitializationEvent event) {
        super.onInit(event);
        this.getRegistrar().onRegisterColourHandlers();
    }
    
    @Override
    protected void onPostInit(final FMLPostInitializationEvent event) {
        super.onPostInit(event);
        ClientCommandHandler.instance.func_71560_a((ICommand)new Command9S());
    }
    
    private static class Command9S implements ICommand
    {
        public String func_71517_b() {
            return "9s";
        }
        
        public String func_71518_a(final ICommandSender sender) {
            return "/9s <rs>";
        }
        
        public List<String> func_71514_a() {
            return Collections.emptyList();
        }
        
        public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            if (args.length == 1) {
                final String s = args[0];
                switch (s) {
                    case "rs": {
                        ShaderUtils.reloadShaders();
                        sender.func_145747_a((ITextComponent)new TextComponentString("ok"));
                        break;
                    }
                    case "mbv": {
                        MultiBlockDebugRenderHandler.toggle();
                        sender.func_145747_a((ITextComponent)new TextComponentString("ok"));
                        break;
                    }
                }
                return;
            }
            throw new CommandException("invalid", new Object[0]);
        }
        
        public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
            return true;
        }
        
        public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
            return Collections.emptyList();
        }
        
        public boolean func_82358_a(final String[] args, final int index) {
            return false;
        }
        
        public int compareTo(final ICommand o) {
            return this.func_71517_b().compareTo(o.func_71517_b());
        }
    }
}
