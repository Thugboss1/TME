// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.ghostbuster;

import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandGhostBuster extends CommandBase
{
    public String func_71517_b() {
        return "ghostbuster";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/ghostbuster [on|off]";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length >= 1) {
            if ("on".equals(args[0])) {
                ChunkProviderServerWrapped.debugChunkProviding = true;
                sender.func_145747_a((ITextComponent)new TextComponentString("Ghost chunkload logging ON!"));
                return;
            }
            if ("off".equals(args[0])) {
                ChunkProviderServerWrapped.debugChunkProviding = false;
                sender.func_145747_a((ITextComponent)new TextComponentString("Ghost chunkload logging OFF!"));
                return;
            }
        }
        sender.func_145747_a((ITextComponent)new TextComponentString("Ghost chunkload logging status: " + (ChunkProviderServerWrapped.debugChunkProviding ? "ON" : "OFF")));
    }
}
