// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.command;

import java.util.Arrays;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import com.zeitheron.hammercore.internal.chunk.ChunkLoaderHC;
import com.zeitheron.hammercore.internal.chunk.ChunkPredicate;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandLoadChunk extends CommandBase
{
    public String func_71517_b() {
        return "hc_loadchunk";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Use /hc_loadchunk <dim:int> <chunk x:int> <chunk z:int> <time:string(or -1t for unlimited time)>";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final ChunkPredicate.LoadableChunk chunk = new ChunkPredicate.LoadableChunk(func_175755_a(args[0]), func_175755_a(args[1]), func_175755_a(args[2]));
        final long time = CommandTimeToTicks.formatTimeToTicksWithCommandException(args[3]);
        ChunkLoaderHC.INSTANCE.registerChunkWithTimeout(chunk, time);
        if (time != -1L) {
            sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.GREEN + "Added force-chunk-loaded Chunk: x: " + chunk.x + ", z: " + chunk.z + ", dimension: " + chunk.dim + " for " + CommandTimeToTicks.fancyFormat(time) + " ticks (or until next server restart)."));
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.GREEN + "Added force-chunk-loaded Chunk: x: " + chunk.x + ", z: " + chunk.z + ", dimension: " + chunk.dim + " until next server restart."));
        }
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, BlockPos targetPos) {
        targetPos = sender.func_180425_c();
        return (args.length == 1) ? Arrays.asList(sender.func_130014_f_().field_73011_w.getDimension() + "") : ((args.length == 2) ? Arrays.asList((targetPos.func_177958_n() >> 4) + "") : ((args.length == 3) ? Arrays.asList((targetPos.func_177952_p() >> 4) + "") : Arrays.asList(new String[0])));
    }
}
