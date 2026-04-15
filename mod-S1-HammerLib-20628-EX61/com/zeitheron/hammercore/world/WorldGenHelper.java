// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.world;

import net.minecraft.init.Blocks;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.FileOutputStream;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.zeitheron.hammercore.event.WorldEventsHC;
import net.minecraftforge.common.MinecraftForge;
import java.io.Serializable;
import com.zeitheron.hammercore.HammerCore;
import java.io.FileNotFoundException;
import com.zeitheron.hammercore.lib.zlib.utils.IndexedMap;
import java.io.ObjectInputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.FileInputStream;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.CommandGameRule;
import net.minecraftforge.event.CommandEvent;
import com.zeitheron.hammercore.api.GameRules;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.world.WorldEvent;
import com.zeitheron.hammercore.api.CustomMonsterAttributes;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.world.gen.WorldRetroGen;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.ForgeModContainer;
import javax.annotation.Nullable;
import java.io.File;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import java.util.Random;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import java.util.UUID;
import net.minecraft.block.state.IBlockState;
import java.util.function.Predicate;
import com.zeitheron.hammercore.internal.chunk.ChunkPredicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class WorldGenHelper
{
    public static final Map<Integer, List<Long>> CHUNKLOADERS;
    private static final ArrayList<ChunkPredicate.LoadableChunk> LOADED_CHUNKS;
    public static final Predicate<IBlockState> GRASS_OR_DIRT_CHECKER;
    public static final Predicate<IBlockState> NETHERRACK_CHECKER;
    public static final Predicate<IBlockState> END_STONE_CHECKER;
    public static final UUID FLIGHT_SPEED_UUID;
    public static final UUID MOVE_SPEED_UUID;
    
    public static void loadChunk(final int world, final BlockPos chunkloader) {
        List<Long> longs = WorldGenHelper.CHUNKLOADERS.get(world);
        if (longs == null) {
            WorldGenHelper.CHUNKLOADERS.put(world, longs = new ArrayList<Long>());
        }
        if (!longs.contains(chunkloader.func_177986_g())) {
            longs.add(chunkloader.func_177986_g());
        }
        reloadChunks();
    }
    
    public static ChunkPredicate.IChunkLoader chunkLoader() {
        return () -> WorldGenHelper.LOADED_CHUNKS;
    }
    
    public static void unloadChunk(final int world, final BlockPos chunkloader) {
        List<Long> longs = WorldGenHelper.CHUNKLOADERS.get(world);
        if (longs == null) {
            WorldGenHelper.CHUNKLOADERS.put(world, longs = new ArrayList<Long>());
        }
        if (longs.contains(chunkloader.func_177986_g())) {
            longs.remove(chunkloader.func_177986_g());
        }
        reloadChunks();
    }
    
    public static void reloadChunks() {
        WorldGenHelper.LOADED_CHUNKS.clear();
        for (final Integer i : WorldGenHelper.CHUNKLOADERS.keySet()) {
            for (final Long l : WorldGenHelper.CHUNKLOADERS.get(i)) {
                final BlockPos pos = BlockPos.func_177969_a((long)l);
                WorldGenHelper.LOADED_CHUNKS.add(new ChunkPredicate.LoadableChunk(i, pos.func_177958_n() >> 4, pos.func_177952_p() >> 4));
            }
        }
    }
    
    public static void generateFlowerOnSameY(final IBlockState flower, final Random rand, final World world, final BlockPos basePos, final int maxSpawnRad, final int minFlowers, final int maxFlowers, final boolean oneChunkOnly, final Predicate<IBlockState> soilChecker) {
        int count = minFlowers + rand.nextInt(maxFlowers - minFlowers);
        int fails = 0;
        while (count > 0) {
            boolean planted = false;
            final int x = basePos.func_177958_n() + rand.nextInt(maxSpawnRad) - rand.nextInt(maxSpawnRad);
            final int z = basePos.func_177952_p() + rand.nextInt(maxSpawnRad) - rand.nextInt(maxSpawnRad);
            final BlockPos pos = new BlockPos(x, basePos.func_177956_o() - 1, z);
            if (oneChunkOnly && (pos.func_177958_n() >> 4 != basePos.func_177958_n() >> 4 || pos.func_177952_p() >> 4 != basePos.func_177952_p() >> 4)) {
                planted = false;
            }
            else if (soilChecker.test(world.func_180495_p(pos)) && world.func_180495_p(pos.func_177984_a()).func_177230_c().func_176200_f((IBlockAccess)world, pos.func_177984_a())) {
                setBlockState(world, pos.func_177984_a(), flower, null);
                planted = true;
            }
            if (!planted) {
                ++fails;
            }
            if (fails >= 10 || planted) {
                fails = 0;
                --count;
            }
        }
    }
    
    public static void generateFlower(final IBlockState flower, final Random rand, final World world, final BlockPos basePos, final int maxSpawnRad, final int minFlowers, final int maxFlowers, final boolean oneChunkOnly, final Predicate<IBlockState> soilChecker) {
        int count = minFlowers + rand.nextInt(maxFlowers - minFlowers);
        int fails = 0;
        while (count > 0) {
            boolean planted = false;
            final int x = basePos.func_177958_n() + rand.nextInt(maxSpawnRad) - rand.nextInt(maxSpawnRad);
            final int z = basePos.func_177952_p() + rand.nextInt(maxSpawnRad) - rand.nextInt(maxSpawnRad);
            final BlockPos pos = new BlockPos(x, world.func_189649_b(x, z) - 1, z);
            if (oneChunkOnly && (pos.func_177958_n() >> 4 != basePos.func_177958_n() >> 4 || pos.func_177952_p() >> 4 != basePos.func_177952_p() >> 4)) {
                planted = false;
            }
            else if (soilChecker.test(world.func_180495_p(pos)) && world.func_180495_p(pos.func_177984_a()).func_177230_c().func_176200_f((IBlockAccess)world, pos.func_177984_a())) {
                setBlockState(world, pos.func_177984_a(), flower, null);
                planted = true;
            }
            if (!planted) {
                ++fails;
            }
            if (fails >= 10 || planted) {
                fails = 0;
                --count;
            }
        }
    }
    
    public static File getBlockSaveFile(final World world) {
        return new File(world.func_72860_G().func_75765_b(), "world_data.hc");
    }
    
    public static void setBlockState(final World world, final BlockPos pos, final IBlockState state, @Nullable final TileEntity tile) {
        final boolean logCascade = ForgeModContainer.logCascadingWorldGeneration;
        ForgeModContainer.logCascadingWorldGeneration = false;
        world.func_175656_a(pos, state);
        world.func_175690_a(pos, tile);
        ForgeModContainer.logCascadingWorldGeneration = logCascade;
    }
    
    public static void setBlockState(final World world, final BlockPos pos, final IBlockState state) {
        setBlockState(world, pos, state, null);
    }
    
    public static void setBlockState(final World world, final BlockPos pos, final IBlockState state, final int marker, @Nullable final TileEntity tile) {
        final boolean logCascade = ForgeModContainer.logCascadingWorldGeneration;
        ForgeModContainer.logCascadingWorldGeneration = false;
        world.func_180501_a(pos, state, marker);
        world.func_175690_a(pos, tile);
        ForgeModContainer.logCascadingWorldGeneration = logCascade;
    }
    
    public static void setBlockState(final World world, final BlockPos pos, final IBlockState state, final int marker) {
        setBlockState(world, pos, state, marker, null);
    }
    
    @SubscribeEvent
    public static void chunkLoad(final TickEvent.PlayerTickEvent e) {
        final EntityPlayer player = e.player;
        if (e.phase != TickEvent.Phase.END || e.side != Side.SERVER) {
            return;
        }
        if (player != null && !player.field_70170_p.field_72995_K && player.field_70173_aa % 10 == 0) {
            for (int x = -4; x < 4; ++x) {
                for (int z = -4; z < 4; ++z) {
                    final BlockPos pos = player.func_180425_c().func_177982_a(x * 16, 0, z * 16);
                    if (player.field_70170_p.func_175667_e(pos)) {
                        WorldRetroGen.generateChunk(player.field_70170_p.func_175726_f(pos));
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void entityInit(final EntityEvent.EntityConstructing e) {
        if (e.getEntity() instanceof EntityPlayer) {
            final EntityPlayer p = (EntityPlayer)e.getEntity();
            p.func_110140_aT().func_111150_b(CustomMonsterAttributes.FLIGHT_SPEED);
            p.func_110140_aT().func_111150_b(CustomMonsterAttributes.WALK_SPEED);
        }
    }
    
    @SubscribeEvent
    public static void worldSaveEvt(final WorldEvent.Save evt) {
        threadSaveCustomData(evt.getWorld());
    }
    
    @SubscribeEvent
    public static void worldLoadEvt(final WorldEvent.Load evt) {
        threadLoadCustomData(evt.getWorld());
    }
    
    public static void threadSaveCustomData(final World world) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_0         /* world */
        //     5: invokedynamic   BootstrapMethod #1, run:(Lnet/minecraft/world/World;)Ljava/lang/Runnable;
        //    10: invokespecial   java/lang/Thread.<init>:(Ljava/lang/Runnable;)V
        //    13: invokevirtual   java/lang/Thread.start:()V
        //    16: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Could not infer any expression.
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:382)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static void threadLoadCustomData(final World world) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_0         /* world */
        //     5: invokedynamic   BootstrapMethod #2, run:(Lnet/minecraft/world/World;)Ljava/lang/Runnable;
        //    10: invokespecial   java/lang/Thread.<init>:(Ljava/lang/Runnable;)V
        //    13: invokevirtual   java/lang/Thread.start:()V
        //    16: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Could not infer any expression.
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:382)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @SubscribeEvent
    public static void livingFall(final LivingFallEvent e) {
        e.setDamageMultiplier(e.getDamageMultiplier() * GameRules.getEntry("hc_falldamagemult").getFloat(e.getEntity().field_70170_p));
    }
    
    @SubscribeEvent
    public static void commandEvent(final CommandEvent ce) {
        if (ce.getCommand() instanceof CommandGameRule) {
            final String[] args = ce.getParameters();
            if (args.length == 1) {
                final MinecraftServer mcs = ce.getSender().func_184102_h();
                if (mcs != null) {
                    final String rule = args[0];
                    if (GameRules.getEntry(rule).name.equals(rule)) {
                        ce.getSender().func_145747_a((ITextComponent)new TextComponentTranslation(GameRules.getEntry(rule).i18nDesc, new Object[0]));
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void worldUpdate(final TickEvent.WorldTickEvent e) {
        if (e.phase == TickEvent.Phase.START) {
            final World w = e.world;
            if (!GameRules.getEntry("hc_rainfall").getBool(w)) {
                final WorldInfo info = w.func_72912_H();
                info.func_176142_i(1000000);
                info.func_76080_g(0);
                info.func_76090_f(0);
                info.func_76084_b(false);
                info.func_76069_a(false);
            }
        }
    }
    
    static {
        CHUNKLOADERS = new IndexedMap<Integer, List<Long>>();
        LOADED_CHUNKS = new ArrayList<ChunkPredicate.LoadableChunk>();
        GRASS_OR_DIRT_CHECKER = (state -> state != null && (state.func_177230_c() == Blocks.field_150349_c || state.func_177230_c() == Blocks.field_150346_d || state.func_177230_c() == Blocks.field_150458_ak));
        NETHERRACK_CHECKER = (state -> state != null && state.func_177230_c() == Blocks.field_150424_aL);
        END_STONE_CHECKER = (state -> state != null && state.func_177230_c() == Blocks.field_150377_bs);
        FLIGHT_SPEED_UUID = UUID.fromString("08B6A944-A002-4715-BE52-E2DBAF61C4E9");
        MOVE_SPEED_UUID = UUID.fromString("08B6A944-A002-4715-BE52-E2DBAF61C4E9");
    }
}
