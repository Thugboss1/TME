// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.command;

import noppes.npcs.Server;
import noppes.npcs.constants.EnumPacketClient;
import java.util.Arrays;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.CommandException;
import noppes.npcs.controllers.ChunkController;
import net.minecraft.block.BlockIce;
import net.minecraft.block.BlockVine;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.block.BlockLeaves;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import noppes.npcs.CustomNpcs;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import noppes.npcs.api.CommandNoppesBase;

public class CmdConfig extends CommandNoppesBase
{
    public String func_71517_b() {
        return "config";
    }
    
    @Override
    public String getDescription() {
        return "Some config things you can set";
    }
    
    @SubCommand(desc = "Disable/Enable the natural leaves decay", usage = "[true/false]")
    public void leavesdecay(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 0) {
            this.sendMessage(sender, "LeavesDecay: " + CustomNpcs.LeavesDecayEnabled, new Object[0]);
        }
        else {
            CustomNpcs.LeavesDecayEnabled = Boolean.parseBoolean(args[0]);
            CustomNpcs.Config.updateConfig();
            final Set<ResourceLocation> names = Block.field_149771_c.func_148742_b();
            for (final ResourceLocation name : names) {
                final Block block = (Block)Block.field_149771_c.func_82594_a((Object)name);
                if (block instanceof BlockLeaves) {
                    block.func_149675_a(CustomNpcs.LeavesDecayEnabled);
                }
            }
            this.sendMessage(sender, "LeavesDecay is now " + CustomNpcs.LeavesDecayEnabled, new Object[0]);
        }
    }
    
    @SubCommand(desc = "Disable/Enable the vines growing", usage = "[true/false]")
    public void vinegrowth(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 0) {
            this.sendMessage(sender, "VineGrowth: " + CustomNpcs.VineGrowthEnabled, new Object[0]);
        }
        else {
            CustomNpcs.VineGrowthEnabled = Boolean.parseBoolean(args[0]);
            CustomNpcs.Config.updateConfig();
            final Set<ResourceLocation> names = Block.field_149771_c.func_148742_b();
            for (final ResourceLocation name : names) {
                final Block block = (Block)Block.field_149771_c.func_82594_a((Object)name);
                if (block instanceof BlockVine) {
                    block.func_149675_a(CustomNpcs.VineGrowthEnabled);
                }
            }
            this.sendMessage(sender, "VineGrowth is now " + CustomNpcs.VineGrowthEnabled, new Object[0]);
        }
    }
    
    @SubCommand(desc = "Disable/Enable the ice melting", usage = "[true/false]")
    public void icemelts(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 0) {
            this.sendMessage(sender, "IceMelts: " + CustomNpcs.IceMeltsEnabled, new Object[0]);
        }
        else {
            CustomNpcs.IceMeltsEnabled = Boolean.parseBoolean(args[0]);
            CustomNpcs.Config.updateConfig();
            final Set<ResourceLocation> names = Block.field_149771_c.func_148742_b();
            for (final ResourceLocation name : names) {
                final Block block = (Block)Block.field_149771_c.func_82594_a((Object)name);
                if (block instanceof BlockIce) {
                    block.func_149675_a(CustomNpcs.IceMeltsEnabled);
                }
            }
            this.sendMessage(sender, "IceMelts is now " + CustomNpcs.IceMeltsEnabled, new Object[0]);
        }
    }
    
    @SubCommand(desc = "Freezes/Unfreezes npcs", usage = "[true/false]")
    public void freezenpcs(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 0) {
            this.sendMessage(sender, "Frozen NPCs: " + CustomNpcs.FreezeNPCs, new Object[0]);
        }
        else {
            CustomNpcs.FreezeNPCs = Boolean.parseBoolean(args[0]);
            this.sendMessage(sender, "FrozenNPCs is now " + CustomNpcs.FreezeNPCs, new Object[0]);
        }
    }
    
    @SubCommand(desc = "Add debug info to log", usage = "<true/false>")
    public void debug(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        CustomNpcs.VerboseDebug = Boolean.parseBoolean(args[0]);
        this.sendMessage(sender, "Verbose debug is now " + CustomNpcs.VerboseDebug, new Object[0]);
    }
    
    @SubCommand(desc = "Enables/Disables scripting", usage = "[true/false]")
    public void scripting(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 0) {
            this.sendMessage(sender, "Scripting: " + CustomNpcs.EnableScripting, new Object[0]);
        }
        else {
            CustomNpcs.EnableScripting = Boolean.parseBoolean(args[0]);
            CustomNpcs.Config.updateConfig();
            this.sendMessage(sender, "Scripting is now " + CustomNpcs.EnableScripting, new Object[0]);
        }
    }
    
    @SubCommand(desc = "Set how many active chunkloaders you can have", usage = "<number>")
    public void chunkloaders(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length == 0) {
            this.sendMessage(sender, "ChunkLoaders: " + ChunkController.instance.size() + "/" + CustomNpcs.ChuckLoaders, new Object[0]);
        }
        else {
            try {
                CustomNpcs.ChuckLoaders = Integer.parseInt(args[0]);
            }
            catch (final NumberFormatException ex) {
                throw new CommandException("Didnt get a number", new Object[0]);
            }
            CustomNpcs.Config.updateConfig();
            final int size = ChunkController.instance.size();
            if (size > CustomNpcs.ChuckLoaders) {
                ChunkController.instance.unload(size - CustomNpcs.ChuckLoaders);
                this.sendMessage(sender, size - CustomNpcs.ChuckLoaders + " chunksloaders unloaded", new Object[0]);
            }
            this.sendMessage(sender, "ChunkLoaders: " + ChunkController.instance.size() + "/" + CustomNpcs.ChuckLoaders, new Object[0]);
        }
    }
    
    @SubCommand(desc = "Get/Set font", usage = "[type] [size]", permission = 2)
    public void font(final MinecraftServer server, final ICommandSender sender, String[] args) {
        if (!(sender instanceof EntityPlayerMP)) {
            return;
        }
        int size = 18;
        if (args.length > 1) {
            try {
                size = Integer.parseInt(args[args.length - 1]);
                args = Arrays.copyOfRange(args, 0, args.length - 1);
            }
            catch (final Exception ex) {}
        }
        String font = "";
        for (int i = 0; i < args.length; ++i) {
            font = font + " " + args[i];
        }
        Server.sendData((EntityPlayerMP)sender, EnumPacketClient.CONFIG, 0, font.trim(), size);
    }
}
