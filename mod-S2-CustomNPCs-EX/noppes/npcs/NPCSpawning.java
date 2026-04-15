// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import com.google.common.collect.Sets;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.ForgeEventFactory;
import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityList;
import net.minecraft.world.biome.Biome;
import java.util.Random;
import net.minecraft.world.chunk.Chunk;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.Entity;
import noppes.npcs.controllers.data.SpawnData;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.world.World;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.controllers.SpawnController;
import net.minecraft.world.WorldServer;
import net.minecraft.util.math.ChunkPos;
import java.util.Set;

public class NPCSpawning
{
    private static Set<ChunkPos> eligibleChunksForSpawning;
    
    public static void findChunksForSpawning(final WorldServer world) {
        if (SpawnController.instance.data.isEmpty() || world.func_72912_H().func_82573_f() % 400L != 0L) {
            return;
        }
        NPCSpawning.eligibleChunksForSpawning.clear();
        for (int i = 0; i < world.field_73010_i.size(); ++i) {
            final EntityPlayer entityplayer = world.field_73010_i.get(i);
            if (!entityplayer.func_175149_v()) {
                final int j = MathHelper.func_76128_c(entityplayer.field_70165_t / 16.0);
                final int k = MathHelper.func_76128_c(entityplayer.field_70161_v / 16.0);
                final byte size = 7;
                for (int x = -size; x <= size; ++x) {
                    for (int z = -size; z <= size; ++z) {
                        final ChunkPos chunkcoordintpair = new ChunkPos(x + j, z + k);
                        if (!NPCSpawning.eligibleChunksForSpawning.contains(chunkcoordintpair) && world.func_175723_af().func_177730_a(chunkcoordintpair)) {
                            final PlayerChunkMapEntry playerinstance = world.func_184164_w().func_187301_b(chunkcoordintpair.field_77276_a, chunkcoordintpair.field_77275_b);
                            if (playerinstance != null && playerinstance.func_187274_e()) {
                                NPCSpawning.eligibleChunksForSpawning.add(chunkcoordintpair);
                            }
                        }
                    }
                }
            }
        }
        if (countNPCs((World)world) > NPCSpawning.eligibleChunksForSpawning.size() / 16) {
            return;
        }
        final ArrayList<ChunkPos> tmp = new ArrayList<ChunkPos>(NPCSpawning.eligibleChunksForSpawning);
        Collections.shuffle(tmp);
        for (final ChunkPos chunkcoordintpair2 : tmp) {
            final BlockPos chunkposition = getChunk((World)world, chunkcoordintpair2.field_77276_a, chunkcoordintpair2.field_77275_b);
            final int j2 = chunkposition.func_177958_n();
            final int k2 = chunkposition.func_177956_o();
            final int l1 = chunkposition.func_177952_p();
            for (int m = 0; m < 3; ++m) {
                int x2 = j2;
                int y = k2;
                int z2 = l1;
                final byte b1 = 6;
                x2 += world.field_73012_v.nextInt(b1) - world.field_73012_v.nextInt(b1);
                y += world.field_73012_v.nextInt(1) - world.field_73012_v.nextInt(1);
                z2 += world.field_73012_v.nextInt(b1) - world.field_73012_v.nextInt(b1);
                final BlockPos pos = new BlockPos(x2, y, z2);
                final IBlockState state = world.func_180495_p(pos);
                final String name = world.getBiomeForCoordsBody(pos).field_76791_y;
                final SpawnData data = SpawnController.instance.getRandomSpawnData(name, state.func_185904_a() == Material.field_151579_a);
                if (data != null && canCreatureTypeSpawnAtLocation(data, (World)world, pos)) {
                    if (world.func_184137_a((double)x2, (double)y, (double)z2, 24.0, false) == null) {
                        spawnData(data, (World)world, pos);
                    }
                }
            }
        }
    }
    
    public static int countNPCs(final World world) {
        int count = 0;
        final List<Entity> list = world.field_72996_f;
        for (final Entity entity : list) {
            if (entity instanceof EntityNPCInterface) {
                ++count;
            }
        }
        return count;
    }
    
    protected static BlockPos getChunk(final World world, final int x, final int z) {
        final Chunk chunk = world.func_72964_e(x, z);
        final int k = x * 16 + world.field_73012_v.nextInt(16);
        final int l = z * 16 + world.field_73012_v.nextInt(16);
        final int i1 = MathHelper.func_154354_b(chunk.func_177433_f(new BlockPos(k, 0, l)) + 1, 16);
        final int j1 = world.field_73012_v.nextInt((i1 > 0) ? i1 : (chunk.func_76625_h() + 16 - 1));
        return new BlockPos(k, j1, l);
    }
    
    public static void performWorldGenSpawning(final World world, final int x, final int z, final Random rand) {
        final Biome biome = world.getBiomeForCoordsBody(new BlockPos(x + 8, 0, z + 8));
        while (rand.nextFloat() < biome.func_76741_f()) {
            final SpawnData data = SpawnController.instance.getRandomSpawnData(biome.field_76791_y, true);
            if (data == null) {
                continue;
            }
            final int size = 16;
            int j1 = x + rand.nextInt(size);
            int k1 = z + rand.nextInt(size);
            final int l1 = j1;
            final int i2 = k1;
            for (int k2 = 0; k2 < 4; ++k2) {
                final BlockPos pos = world.func_175672_r(new BlockPos(j1, 0, k1));
                if (!canCreatureTypeSpawnAtLocation(data, world, pos)) {
                    for (j1 += rand.nextInt(5) - rand.nextInt(5), k1 += rand.nextInt(5) - rand.nextInt(5); j1 < x || j1 >= x + size || k1 < z || k1 >= z + size; j1 = l1 + rand.nextInt(5) - rand.nextInt(5), k1 = i2 + rand.nextInt(5) - rand.nextInt(5)) {}
                }
                else if (spawnData(data, world, pos)) {
                    break;
                }
            }
        }
    }
    
    private static boolean spawnData(final SpawnData data, final World world, final BlockPos pos) {
        EntityLiving entityliving;
        try {
            final Entity entity = EntityList.func_75615_a(data.compound1, world);
            if (entity == null || !(entity instanceof EntityLiving)) {
                return false;
            }
            entityliving = (EntityLiving)entity;
            if (entity instanceof EntityCustomNpc) {
                final EntityCustomNpc npc = (EntityCustomNpc)entity;
                npc.stats.spawnCycle = 4;
                npc.stats.respawnTime = 0;
                npc.ais.returnToStart = false;
                npc.ais.setStartPos(pos);
            }
            entity.func_70012_b(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
        }
        catch (final Exception exception) {
            exception.printStackTrace();
            return false;
        }
        final Event.Result canSpawn = ForgeEventFactory.canEntitySpawn(entityliving, world, pos.func_177958_n() + 0.5f, (float)pos.func_177956_o(), pos.func_177952_p() + 0.5f);
        if (canSpawn == Event.Result.DENY || (canSpawn == Event.Result.DEFAULT && !entityliving.func_70601_bi())) {
            return false;
        }
        world.func_72838_d((Entity)entityliving);
        return true;
    }
    
    public static boolean canCreatureTypeSpawnAtLocation(final SpawnData data, final World world, final BlockPos pos) {
        if (!world.func_175723_af().func_177746_a(pos)) {
            return false;
        }
        if ((data.type == 1 && world.func_175699_k(pos) > 8) || (data.type == 2 && world.func_175699_k(pos) <= 8)) {
            return false;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (data.liquid) {
            return state.func_185904_a().func_76224_d() && world.func_180495_p(pos.func_177977_b()).func_185904_a().func_76224_d() && !world.func_180495_p(pos.func_177984_a()).func_185915_l();
        }
        final BlockPos blockpos1 = pos.func_177977_b();
        final IBlockState state2 = world.func_180495_p(blockpos1);
        final Block block2 = state2.func_177230_c();
        if (!state2.isSideSolid((IBlockAccess)world, blockpos1, EnumFacing.UP)) {
            return false;
        }
        boolean flag = block2 != Blocks.field_150357_h && block2 != Blocks.field_180401_cv;
        final BlockPos down = blockpos1.func_177977_b();
        flag |= world.func_180495_p(down).func_177230_c().canCreatureSpawn(world.func_180495_p(down), (IBlockAccess)world, down, EntityLiving.SpawnPlacementType.ON_GROUND);
        return flag && !state.func_185915_l() && !state.func_185904_a().func_76224_d() && !world.func_180495_p(pos.func_177984_a()).func_185915_l();
    }
    
    static {
        NPCSpawning.eligibleChunksForSpawning = Sets.newHashSet();
    }
}
