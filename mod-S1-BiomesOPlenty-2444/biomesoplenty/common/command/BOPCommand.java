// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.command;

import java.util.Collection;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.command.NumberInvalidException;
import biomesoplenty.common.util.biome.BiomeUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.biome.Biome;
import net.minecraft.command.CommandException;
import net.minecraft.command.WrongUsageException;
import javax.annotation.Nonnull;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.command.CommandBase;

public class BOPCommand extends CommandBase
{
    public static int blockCount;
    public static int itemCount;
    public static int entityCount;
    public static int biomeCount;
    
    public String func_71517_b() {
        return "biomesoplenty";
    }
    
    public List func_71514_a() {
        return Lists.newArrayList((Object[])new String[] { "bop", "biomesop" });
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "commands.biomesoplenty.usage";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) throws CommandException {
        if (args.length < 1) {
            throw new WrongUsageException("commands.biomesoplenty.usage", new Object[0]);
        }
        if (args[0].equals("biomename")) {
            this.getBiomeName(sender, args);
        }
        else if (args[0].equals("tpbiome")) {
            this.teleportFoundBiome(sender, args);
        }
        else if (args[0].equals("stats")) {
            this.printStats(sender, args);
        }
        else if (args[0].equals("stripchunk")) {
            this.stripChunk(sender, args);
        }
    }
    
    private void getBiomeName(final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 2) {
            throw new WrongUsageException("commands.biomesoplenty.biomename.usage", new Object[0]);
        }
        final int biomeId = func_175764_a(args[1], 0, 255);
        final Biome biome = Biome.func_150568_d(biomeId);
        sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.biomesoplenty.biomename.success", new Object[] { biomeId, (biome == null) ? "Undefined" : biome.func_185359_l() }));
    }
    
    private void teleportFoundBiome(final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 2) {
            throw new WrongUsageException("commands.biomesoplenty.tpbiome.usage", new Object[0]);
        }
        Biome biomeToFind = null;
        if (biomeToFind == null) {
            try {
                final int biomeId = func_175764_a(args[1], 0, 255);
                biomeToFind = Biome.func_150568_d(biomeId);
            }
            catch (final NumberInvalidException e) {
                biomeToFind = BiomeUtils.getBiomeForLoc(new ResourceLocation(args[1]));
            }
        }
        final EntityPlayerMP player = func_71521_c(sender);
        final World world = player.field_70170_p;
        final BlockPos closestBiomePos = (biomeToFind == null) ? null : BiomeUtils.spiralOutwardsLookingForBiome(world, biomeToFind, player.field_70165_t, player.field_70161_v);
        final String biomeName = (biomeToFind != null && FMLCommonHandler.instance().getSide() == Side.CLIENT) ? biomeToFind.func_185359_l() : biomeToFind.getRegistryName().toString();
        if (closestBiomePos != null) {
            final double x = closestBiomePos.func_177958_n();
            double y = world.func_175672_r(closestBiomePos).func_177956_o();
            final double z = closestBiomePos.func_177952_p();
            if (!world.field_73011_w.func_76569_d()) {
                y = this.getTopBlockNonOverworld(world, closestBiomePos).func_177956_o();
            }
            player.field_71135_a.func_147364_a(x, y, z, player.field_70177_z, player.field_70125_A);
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.biomesoplenty.tpbiome.success", new Object[] { player.func_70005_c_(), biomeName, x, y, z }));
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.biomesoplenty.tpbiome.error", new Object[] { biomeName }));
        }
    }
    
    public BlockPos getTopBlockNonOverworld(final World world, final BlockPos pos) {
        final Chunk chunk = world.func_175726_f(pos);
        BlockPos blockpos3;
        BlockPos blockpos2;
        BlockPos blockpos4;
        for (blockpos2 = (blockpos3 = new BlockPos(pos.func_177958_n(), chunk.func_76625_h() + 16, pos.func_177952_p())); blockpos3.func_177956_o() >= 0; blockpos3 = blockpos4) {
            blockpos4 = blockpos3.func_177977_b();
            final IBlockState state = chunk.func_177435_g(blockpos4);
            if (!state.func_185904_a().func_76230_c() && !world.func_175623_d(blockpos4.func_177977_b()) && !state.func_177230_c().isLeaves(state, (IBlockAccess)world, blockpos4) && !state.func_177230_c().isFoliage((IBlockAccess)world, blockpos4)) {
                return blockpos4;
            }
        }
        return blockpos2;
    }
    
    private void printStats(final ICommandSender sender, final String[] args) {
        TextComponentTranslation text = new TextComponentTranslation("commands.biomesoplenty.stats.blocks", new Object[] { BOPCommand.blockCount });
        text.func_150256_b().func_150238_a(TextFormatting.GREEN);
        sender.func_145747_a((ITextComponent)text);
        text = new TextComponentTranslation("commands.biomesoplenty.stats.items", new Object[] { BOPCommand.itemCount });
        text.func_150256_b().func_150238_a(TextFormatting.GREEN);
        sender.func_145747_a((ITextComponent)text);
        text = new TextComponentTranslation("commands.biomesoplenty.stats.entities", new Object[] { BOPCommand.entityCount });
        text.func_150256_b().func_150238_a(TextFormatting.GREEN);
        sender.func_145747_a((ITextComponent)text);
        text = new TextComponentTranslation("commands.biomesoplenty.stats.biomes", new Object[] { BOPCommand.biomeCount });
        text.func_150256_b().func_150238_a(TextFormatting.GREEN);
        sender.func_145747_a((ITextComponent)text);
    }
    
    private void stripChunk(final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 5) {
            throw new WrongUsageException("commands.biomesoplenty.stripchunk.usage", new Object[0]);
        }
        final int radius = func_175755_a(args[1]);
        final String mode = args[2];
        boolean blacklist;
        if (mode.equals("include")) {
            blacklist = false;
        }
        else {
            if (!mode.equals("exclude")) {
                throw new WrongUsageException("commands.biomesoplenty.stripchunk.usage", new Object[0]);
            }
            blacklist = true;
        }
        final List<IBlockState> stateList = Lists.newArrayList();
        for (int i = 0; i < (args.length - 3) / 2; ++i) {
            final Block block = func_147180_g(sender, args[i * 2 + 3]);
            final int metadata = func_175755_a(args[i * 2 + 3 + 1]);
            stateList.add(block.func_176203_a(metadata));
        }
        final BlockPos playerPos = sender.func_180425_c();
        final World world = sender.func_130014_f_();
        final int playerChunkX = playerPos.func_177958_n() >> 4;
        final int playerChunkZ = playerPos.func_177952_p() >> 4;
        for (int chunkX = -radius; chunkX < radius; ++chunkX) {
            for (int chunkZ = -radius; chunkZ < radius; ++chunkZ) {
                final Chunk chunk = world.func_72964_e(playerChunkX + chunkX, playerChunkZ + chunkZ);
                for (final ExtendedBlockStorage blockStorage : chunk.func_76587_i()) {
                    if (blockStorage != null) {
                        for (int x = 0; x < 16; ++x) {
                            for (int y = 0; y < 16; ++y) {
                                for (int z = 0; z < 16; ++z) {
                                    final BlockPos pos = new BlockPos(chunk.field_76635_g * 16 + x, blockStorage.func_76662_d() + y, chunk.field_76647_h * 16 + z);
                                    final IBlockState state = blockStorage.func_177485_a(x, y, z);
                                    if (((!blacklist && stateList.contains(state)) || (blacklist && !stateList.contains(state))) && pos.func_177956_o() > 0) {
                                        blockStorage.func_177484_a(x, y, z, Blocks.field_150350_a.func_176223_P());
                                        world.func_184138_a(pos, state, Blocks.field_150350_a.func_176223_P(), 3);
                                        world.func_175722_b(pos, Blocks.field_150350_a, false);
                                    }
                                }
                            }
                        }
                    }
                }
                chunk.func_76603_b();
            }
        }
    }
    
    @Nonnull
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
        if (args.length == 1) {
            return func_71530_a(args, new String[] { "biomename", "tpbiome", "stats", "stripchunk" });
        }
        for (final String command : args) {
            if (command.equals("tpbiome")) {
                return func_175762_a(args, (Collection)Biome.field_185377_q.func_148742_b());
            }
            if (command.equals("stripchunk") && args.length == 3) {
                return func_71530_a(args, new String[] { "include", "exclude" });
            }
        }
        return super.func_184883_a(server, sender, args, pos);
    }
    
    static {
        BOPCommand.blockCount = 0;
        BOPCommand.itemCount = 0;
        BOPCommand.entityCount = 0;
        BOPCommand.biomeCount = 0;
    }
}
