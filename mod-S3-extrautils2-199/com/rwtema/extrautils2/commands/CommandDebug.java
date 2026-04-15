// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.commands;

import gnu.trove.iterator.TObjectLongIterator;
import java.util.Iterator;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import java.util.List;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.chunk.Chunk;
import gnu.trove.map.hash.TObjectLongHashMap;
import net.minecraft.world.WorldServer;
import com.rwtema.extrautils2.achievements.AchievementHelper;
import java.util.Collection;
import com.rwtema.extrautils2.utils.LogHelper;
import com.rwtema.extrautils2.chunkloading.XUChunkLoaderManager;
import com.rwtema.extrautils2.power.PowerManager;
import com.google.common.collect.Lists;
import net.minecraft.command.CommandException;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraft.command.CommandBase;

public class CommandDebug extends CommandBase
{
    @Nonnull
    public String func_71517_b() {
        return "xudebug";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "xudebug";
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return ExtraUtils2.deobf || ExtraUtils2.version.contains("fc1-build");
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) throws CommandException {
        if (args.length == 0) {
            throw new CommandException("Unknown Command", new Object[0]);
        }
        final String t = args[0];
        final List<String> info = Lists.newArrayList();
        final String s2 = t;
        switch (s2) {
            case "power": {
                PowerManager.instance.getDebug(info);
                break;
            }
            case "chunks": {
                XUChunkLoaderManager.instance.getDebug(info);
                break;
            }
            case "packethandler": {
                break;
            }
            case "onetime": {
                info.addAll(LogHelper.getOneTimeStrings());
                break;
            }
            case "ach": {
                AchievementHelper.bake();
                break;
            }
            case "tpx": {
                break;
            }
            case "checkBlockContents": {
                final World world = sender.func_130014_f_();
                if (world instanceof WorldServer) {
                    final TObjectLongHashMap<IBlockState> types = (TObjectLongHashMap<IBlockState>)new TObjectLongHashMap();
                    final ChunkProviderServer chunkProvider = ((WorldServer)world).func_72863_F();
                    final Collection<Chunk> loadedChunks = chunkProvider.func_189548_a();
                    final long total = 0L;
                    for (final Chunk chunk : loadedChunks) {
                        for (int y = 0; y < 256; ++y) {
                            for (int x = 0; x < 16; ++x) {
                                for (int z = 0; z < 16; ++z) {
                                    final IBlockState blockState = chunk.func_186032_a(x, y, z);
                                    types.adjustOrPutValue((Object)blockState, 1L, 1L);
                                }
                            }
                        }
                    }
                    info.add("Block Component Results:");
                    final TObjectLongIterator<IBlockState> iterator = (TObjectLongIterator<IBlockState>)types.iterator();
                    while (iterator.hasNext()) {
                        iterator.advance();
                        info.add(iterator.key().toString() + ": " + iterator.value() + "  (" + iterator.value() / (double)loadedChunks.size() + ")");
                    }
                    break;
                }
                break;
            }
            default: {
                throw new CommandException("Unknown Command", new Object[0]);
            }
        }
        for (final String s : info) {
            sender.func_145747_a((ITextComponent)new TextComponentString(s));
        }
    }
}
