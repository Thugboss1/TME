// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.command;

import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.server.management.PlayerChunkMap;
import gnu.trove.iterator.hash.TObjectHashIterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketChunkData;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.WorldServer;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import com.google.common.base.Predicate;
import net.minecraft.block.state.pattern.BlockMatcher;
import net.minecraft.world.IBlockAccess;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import gnu.trove.set.hash.THashSet;
import com.google.common.base.Throwables;
import net.minecraft.command.CommandBase;
import net.minecraft.command.WrongUsageException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import cofh.CoFHCore;

public class CommandClearBlock implements ISubCommand
{
    public static CommandClearBlock INSTANCE;
    public static int permissionLevel;
    
    public static void config() {
        final String category = "Command." + CommandClearBlock.INSTANCE.getCommandName();
        final String comment = "Adjust this value to change the default permission level for the " + CommandClearBlock.INSTANCE.getCommandName() + " command.";
        CommandClearBlock.permissionLevel = CoFHCore.CONFIG_CORE.getConfiguration().getInt("PermissionLevel", category, CommandClearBlock.permissionLevel, -1, 4, comment);
    }
    
    @Override
    public String getCommandName() {
        return "clearblocks";
    }
    
    @Override
    public int getPermissionLevel() {
        return CommandClearBlock.permissionLevel;
    }
    
    @Override
    public void handleCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 6) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.syntaxError", new Object[0]));
            throw new WrongUsageException("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]);
        }
        final World world = sender.func_130014_f_();
        if (world.field_72995_K) {
            return;
        }
        BlockPos center = null;
        int i = 1;
        int xS;
        if ("@".equals(args[i])) {
            center = sender.func_180425_c();
            ++i;
            xS = CommandBase.func_175755_a(args[i++]);
        }
        else {
            try {
                xS = CommandBase.func_175755_a(args[i++]);
            }
            catch (final Throwable t) {
                center = CommandBase.func_184888_a(server, sender, args[i - 1]).func_180425_c();
                xS = CommandBase.func_175755_a(args[i++]);
            }
        }
        int yS = CommandBase.func_175755_a(args[i++]);
        int zS = CommandBase.func_175755_a(args[i++]);
        int t2 = i + 1;
        int xL;
        int yL;
        int zL;
        try {
            xL = CommandBase.func_175755_a(args[i++]);
            yL = CommandBase.func_175755_a(args[i++]);
            zL = CommandBase.func_175755_a(args[i++]);
        }
        catch (final Throwable e) {
            if (i > t2 || center == null) {
                throw Throwables.propagate(e);
            }
            --i;
            xL = xS;
            yL = yS;
            zL = zS;
        }
        if (center != null) {
            xS = center.func_177958_n() - xS;
            yS = center.func_177956_o() - yS;
            zS = center.func_177952_p() - zS;
            xL += center.func_177958_n();
            yL += center.func_177956_o();
            zL += center.func_177952_p();
        }
        yS &= ~yS >> 31;
        yL &= ~yL >> 31;
        if (xL < xS) {
            t2 = xS;
            xS = xL;
            xL = t2;
        }
        if (yL < yS) {
            t2 = yS;
            yS = yL;
            yL = t2;
        }
        if (zL < zS) {
            t2 = zS;
            zS = zL;
            zL = t2;
        }
        if (yS > 255) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.syntaxError", new Object[0]));
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]));
            return;
        }
        if (yL > 255) {
            yL = 255;
        }
        long blockCounter = (xL - (long)xS) * (yL - (long)yS) * (zL - (long)zS);
        CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.clearblocks.start", blockCounter, xS, yS, zS, xL, yL, zL);
        final THashSet<Chunk> set = (THashSet<Chunk>)new THashSet();
        blockCounter = 0L;
        for (int e2 = args.length; i < e2; ++i) {
            String blockRaw = args[i];
            if (blockRaw.charAt(0) == '*') {
                if (blockRaw.equals("*fluid")) {
                    for (int x = xS; x <= xL; ++x) {
                        for (int z = zS; z <= zL; ++z) {
                            final Chunk chunk = world.func_175726_f(new BlockPos(x, 0, z));
                            final int cX = x & 0xF;
                            final int cZ = z & 0xF;
                            for (int y = yS; y <= yL; ++y) {
                                final BlockPos pos = new BlockPos(cX, y, cZ);
                                final IBlockState state = chunk.func_177435_g(pos);
                                if (state.func_185904_a().func_76224_d() && chunk.func_177436_a(new BlockPos(x, y, z), Blocks.field_150350_a.func_176223_P()) != null) {
                                    ++blockCounter;
                                    set.add((Object)chunk);
                                }
                            }
                        }
                    }
                }
                else if (blockRaw.equals("*tree")) {
                    for (int x = xS; x <= xL; ++x) {
                        for (int z = zS; z <= zL; ++z) {
                            final Chunk chunk = world.func_175726_f(new BlockPos(x, 0, z));
                            final int cX = x & 0xF;
                            final int cZ = z & 0xF;
                            for (int y = yS; y <= yL; ++y) {
                                final BlockPos cPos = new BlockPos(cX, y, cZ);
                                final BlockPos bPos = new BlockPos(x, y, z);
                                final IBlockState state2 = chunk.func_177435_g(cPos);
                                if (state2.func_177230_c().isWood((IBlockAccess)world, bPos) || state2.func_177230_c().isLeaves(state2, (IBlockAccess)world, bPos)) {
                                    ++blockCounter;
                                    if (chunk.func_177436_a(bPos, Blocks.field_150350_a.func_176223_P()) != null) {
                                        set.add((Object)chunk);
                                    }
                                }
                            }
                        }
                    }
                }
                else if (blockRaw.startsWith("*repl")) {
                    for (int x = xS; x <= xL; ++x) {
                        for (int z = zS; z <= zL; ++z) {
                            final Chunk chunk = world.func_175726_f(new BlockPos(x, 0, z));
                            final int cX = x & 0xF;
                            final int cZ = z & 0xF;
                            for (int y = yS; y <= yL; ++y) {
                                final BlockPos pos = new BlockPos(cX, y, cZ);
                                final BlockPos bPos = new BlockPos(x, y, z);
                                final IBlockState state2 = chunk.func_177435_g(pos);
                                if (state2.func_177230_c().func_176200_f((IBlockAccess)world, bPos) && chunk.func_177436_a(bPos, Blocks.field_150350_a.func_176223_P()) != null) {
                                    ++blockCounter;
                                    set.add((Object)chunk);
                                }
                            }
                        }
                    }
                }
                else if (blockRaw.equals("*stone")) {
                    for (int x = xS; x <= xL; ++x) {
                        for (int z = zS; z <= zL; ++z) {
                            final Chunk chunk = world.func_175726_f(new BlockPos(x, 0, z));
                            final int cX = x & 0xF;
                            final int cZ = z & 0xF;
                            for (int y = yS; y <= yL; ++y) {
                                final BlockPos pos = new BlockPos(cX, y, cZ);
                                final BlockPos bPos = new BlockPos(x, y, z);
                                final IBlockState state2 = chunk.func_177435_g(pos);
                                final Block block = state2.func_177230_c();
                                if (block.isReplaceableOreGen(state2, (IBlockAccess)world, bPos, (Predicate)BlockMatcher.func_177642_a(Blocks.field_150348_b)) || block.isReplaceableOreGen(state2, (IBlockAccess)world, bPos, (Predicate)BlockMatcher.func_177642_a(Blocks.field_150424_aL)) || block.isReplaceableOreGen(state2, (IBlockAccess)world, bPos, (Predicate)BlockMatcher.func_177642_a(Blocks.field_150377_bs))) {
                                    ++blockCounter;
                                    if (chunk.func_177436_a(bPos, Blocks.field_150350_a.func_176223_P()) != null) {
                                        set.add((Object)chunk);
                                    }
                                }
                            }
                        }
                    }
                }
                else if (blockRaw.equals("*rock")) {
                    for (int x = xS; x <= xL; ++x) {
                        for (int z = zS; z <= zL; ++z) {
                            final Chunk chunk = world.func_175726_f(new BlockPos(x, 0, z));
                            final int cX = x & 0xF;
                            final int cZ = z & 0xF;
                            for (int y = yS; y <= yL; ++y) {
                                final BlockPos pos = new BlockPos(cX, y, cZ);
                                final BlockPos bPos = new BlockPos(x, y, z);
                                final IBlockState state2 = chunk.func_177435_g(pos);
                                if (state2.func_185904_a() == Material.field_151576_e && chunk.func_177436_a(bPos, Blocks.field_150350_a.func_176223_P()) != null) {
                                    ++blockCounter;
                                    set.add((Object)chunk);
                                }
                            }
                        }
                    }
                }
                else if (blockRaw.equals("*sand")) {
                    for (int x = xS; x <= xL; ++x) {
                        for (int z = zS; z <= zL; ++z) {
                            final Chunk chunk = world.func_175726_f(new BlockPos(x, 0, z));
                            final int cX = x & 0xF;
                            final int cZ = z & 0xF;
                            for (int y = yS; y <= yL; ++y) {
                                final BlockPos pos = new BlockPos(cX, y, cZ);
                                final BlockPos bPos = new BlockPos(x, y, z);
                                final IBlockState state2 = chunk.func_177435_g(pos);
                                if (state2.func_185904_a() == Material.field_151595_p && chunk.func_177436_a(bPos, Blocks.field_150350_a.func_176223_P()) != null) {
                                    ++blockCounter;
                                    set.add((Object)chunk);
                                }
                            }
                        }
                    }
                }
                else if (blockRaw.equals("*dirt")) {
                    for (int x = xS; x <= xL; ++x) {
                        for (int z = zS; z <= zL; ++z) {
                            final Chunk chunk = world.func_175726_f(new BlockPos(x, 0, z));
                            final int cX = x & 0xF;
                            final int cZ = z & 0xF;
                            for (int y = yS; y <= yL; ++y) {
                                final BlockPos pos = new BlockPos(cX, y, cZ);
                                final BlockPos bPos = new BlockPos(x, y, z);
                                final IBlockState state2 = chunk.func_177435_g(pos);
                                final Material m = state2.func_185904_a();
                                if ((m == Material.field_151577_b || m == Material.field_151578_c || m == Material.field_151571_B || m == Material.field_151597_y || m == Material.field_151596_z || m == Material.field_151588_w || m == Material.field_151598_x) && chunk.func_177436_a(bPos, Blocks.field_150350_a.func_176223_P()) != null) {
                                    ++blockCounter;
                                    set.add((Object)chunk);
                                }
                            }
                        }
                    }
                }
                else if (blockRaw.startsWith("*plant")) {
                    for (int x = xS; x <= xL; ++x) {
                        for (int z = zS; z <= zL; ++z) {
                            final Chunk chunk = world.func_175726_f(new BlockPos(x, 0, z));
                            final int cX = x & 0xF;
                            final int cZ = z & 0xF;
                            for (int y = yS; y <= yL; ++y) {
                                final BlockPos pos = new BlockPos(cX, y, cZ);
                                final BlockPos bPos = new BlockPos(x, y, z);
                                final IBlockState state2 = chunk.func_177435_g(pos);
                                final Material m = state2.func_185904_a();
                                if ((m == Material.field_151585_k || m == Material.field_151582_l || m == Material.field_151570_A || m == Material.field_151584_j) && chunk.func_177436_a(bPos, Blocks.field_150350_a.func_176223_P()) != null) {
                                    ++blockCounter;
                                    set.add((Object)chunk);
                                }
                            }
                        }
                    }
                }
                else if (blockRaw.equals("*fire")) {
                    for (int x = xS; x <= xL; ++x) {
                        for (int z = zS; z <= zL; ++z) {
                            final Chunk chunk = world.func_175726_f(new BlockPos(x, 0, z));
                            final int cX = x & 0xF;
                            final int cZ = z & 0xF;
                            for (int y = yS; y <= yL; ++y) {
                                final BlockPos pos = new BlockPos(cX, y, cZ);
                                final BlockPos bPos = new BlockPos(x, y, z);
                                final IBlockState state2 = chunk.func_177435_g(pos);
                                final Material m = state2.func_185904_a();
                                if ((m == Material.field_151581_o || m == Material.field_151587_i || state2.func_177230_c().isBurning((IBlockAccess)world, bPos)) && chunk.func_177436_a(bPos, Blocks.field_150350_a.func_176223_P()) != null) {
                                    ++blockCounter;
                                    set.add((Object)chunk);
                                }
                            }
                        }
                    }
                }
            }
            else {
                int meta = -1;
                t2 = blockRaw.indexOf(35);
                if (t2 > 0) {
                    meta = CommandBase.func_175755_a(blockRaw.substring(t2 + 1));
                    blockRaw = blockRaw.substring(0, t2);
                }
                final Block block2 = Block.func_149684_b(blockRaw);
                if (block2 != Blocks.field_150350_a) {
                    for (int x2 = xS; x2 <= xL; ++x2) {
                        for (int z2 = zS; z2 <= zL; ++z2) {
                            final Chunk chunk2 = world.func_175726_f(new BlockPos(x2, 0, z2));
                            final int cX2 = x2 & 0xF;
                            final int cZ2 = z2 & 0xF;
                            for (int y2 = yS; y2 <= yL; ++y2) {
                                final IBlockState state2 = chunk2.func_177435_g(new BlockPos(cX2, y2, cZ2));
                                final boolean v = meta == -1 || state2.func_177230_c().func_176201_c(state2) == meta;
                                if (v && state2.func_177230_c() == block2 && chunk2.func_177436_a(new BlockPos(x2, y2, z2), Blocks.field_150350_a.func_176223_P()) != null) {
                                    ++blockCounter;
                                    set.add((Object)chunk2);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!set.isEmpty()) {
            CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.clearblocks.success", blockCounter, xS, yS, zS, xL, yL, zL);
        }
        else {
            CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.clearblocks.failure", new Object[0]);
        }
        if (world instanceof WorldServer) {
            final TObjectHashIterator<Chunk> c = (TObjectHashIterator<Chunk>)set.iterator();
            for (int k = 0, e3 = set.size(); k < e3; ++k) {
                final Chunk chunk3 = (Chunk)c.next();
                final PlayerChunkMap manager = ((WorldServer)world).func_184164_w();
                if (manager == null) {
                    return;
                }
                final PlayerChunkMapEntry watcher = manager.func_187301_b(chunk3.field_76635_g, chunk3.field_76647_h);
                if (watcher != null) {
                    watcher.func_187267_a((Packet)new SPacketChunkData(chunk3, -1));
                }
            }
        }
    }
    
    @Override
    public List<String> addTabCompletionOptions(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 2) {
            return CommandBase.func_71530_a(args, server.func_71213_z());
        }
        return null;
    }
    
    static {
        CommandClearBlock.INSTANCE = new CommandClearBlock();
        CommandClearBlock.permissionLevel = 3;
    }
}
