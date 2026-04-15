// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.command;

import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraft.command.CommandBase;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.math.ChunkPos;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.command.ICommand;
import java.util.HashSet;
import java.util.Set;
import net.minecraftforge.server.command.CommandTreeBase;

public class CommandChunk extends CommandTreeBase
{
    private Set<Long> chunkWatchers;
    
    public CommandChunk() {
        this.chunkWatchers = new HashSet<Long>();
        this.addSubcommand((ICommand)new CommandMek.Cmd("watch", "cmd.mek.chunk.watch", this::addWatcher));
        this.addSubcommand((ICommand)new CommandMek.Cmd("unwatch", "cmd.mek.chunk.unwatch", this::removeWatcher));
        this.addSubcommand((ICommand)new CommandMek.Cmd("clear", "cmd.mek.chunk.clear", this::clearWatchers));
        this.addSubcommand((ICommand)new CommandMek.Cmd("flush", "cmd.mek.chunk.flush", this::flushChunks));
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Nonnull
    public String func_71517_b() {
        return "chunk";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "cmd.mek.chunk.usage";
    }
    
    @SubscribeEvent
    public void onChunkLoad(final ChunkEvent.Load event) {
        this.handleChunkEvent((ChunkEvent)event, "Loaded");
    }
    
    @SubscribeEvent
    public void onChunkUnload(final ChunkEvent.Unload event) {
        this.handleChunkEvent((ChunkEvent)event, "Unloaded");
    }
    
    private void handleChunkEvent(final ChunkEvent event, final String direction) {
        if (event.getWorld().field_72995_K) {
            return;
        }
        final ChunkPos pos = event.getChunk().func_76632_l();
        final long key = ChunkPos.func_77272_a(pos.field_77276_a, pos.field_77275_b);
        if (this.chunkWatchers.contains(key)) {
            final String msg = String.format("%s chunk %d, %d", direction, pos.field_77276_a, pos.field_77275_b);
            final MinecraftServer server = event.getWorld().func_73046_m();
            if (server != null) {
                server.func_184103_al().func_148539_a((ITextComponent)new TextComponentString(msg));
            }
        }
    }
    
    public void addWatcher(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        final ChunkPos cpos = new ChunkPos(sender.func_180425_c());
        this.chunkWatchers.add(ChunkPos.func_77272_a(cpos.field_77276_a, cpos.field_77275_b));
        CommandBase.func_152373_a(sender, (ICommand)this, "cmd.mek.chunk.watch", new Object[] { cpos.field_77276_a, cpos.field_77275_b });
    }
    
    public void removeWatcher(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        final ChunkPos cpos = new ChunkPos(sender.func_180425_c());
        this.chunkWatchers.remove(ChunkPos.func_77272_a(cpos.field_77276_a, cpos.field_77275_b));
        CommandBase.func_152373_a(sender, (ICommand)this, "cmd.mek.chunk.unwatch", new Object[] { cpos.field_77276_a, cpos.field_77275_b });
    }
    
    public void clearWatchers(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        final int count = this.chunkWatchers.size();
        this.chunkWatchers.clear();
        CommandBase.func_152373_a(sender, (ICommand)this, "cmd.mek.chunk.clear", new Object[] { count });
    }
    
    public void flushChunks(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (sender.func_130014_f_().field_72995_K) {
            return;
        }
        final ChunkProviderServer sp = (ChunkProviderServer)sender.func_130014_f_().func_72863_F();
        final int startCount = sp.func_73152_e();
        sp.func_73240_a();
        sp.func_73156_b();
        func_152373_a(sender, (ICommand)this, "cmd.mek.chunk.flush", new Object[] { startCount - sp.func_73152_e() });
    }
}
