// 
// Decompiled by Procyon v0.6.0
// 

package appeng.worldgen;

import java.util.Iterator;
import appeng.util.Platform;
import net.minecraft.nbt.NBTTagCompound;
import appeng.worldgen.meteorite.IMeteoriteWorld;
import appeng.worldgen.meteorite.ChunkOnly;
import appeng.core.worlddata.WorldData;
import appeng.util.IWorldCallable;
import appeng.hooks.TickHandler;
import appeng.core.AEConfig;
import appeng.api.features.IWorldGen;
import appeng.core.features.registries.WorldGenRegistry;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraftforge.fml.common.IWorldGenerator;

public final class MeteoriteWorldGen implements IWorldGenerator
{
    public void generate(final Random r, final int chunkX, final int chunkZ, final World w, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        if (WorldGenRegistry.INSTANCE.isWorldGenEnabled(IWorldGen.WorldGenType.METEORITES, w)) {
            final int x = r.nextInt(16) + (chunkX << 4);
            final int z = r.nextInt(16) + (chunkZ << 4);
            final int depth = AEConfig.instance().getMeteoriteMaximumSpawnHeight() + r.nextInt(20);
            TickHandler.INSTANCE.addCallable(w, new MeteoriteSpawn(x, depth, z));
        }
        else {
            WorldData.instance().compassData().service().updateArea(w, chunkX, chunkZ);
        }
    }
    
    private boolean tryMeteorite(final World w, int depth, final int x, final int z) {
        for (int tries = 0; tries < 20; ++tries) {
            final MeteoritePlacer mp = new MeteoritePlacer();
            if (mp.spawnMeteorite(new ChunkOnly(w, x >> 4, z >> 4), x, depth, z)) {
                final int px = x >> 4;
                final int pz = z >> 4;
                for (int cx = px - 6; cx < px + 6; ++cx) {
                    for (int cz = pz - 6; cz < pz + 6; ++cz) {
                        if (w.func_72863_F().func_186026_b(cx, cz) != null) {
                            if (px != cx || pz != cz) {
                                if (WorldData.instance().spawnData().hasGenerated(w.field_73011_w.getDimension(), cx, cz)) {
                                    final MeteoritePlacer mp2 = new MeteoritePlacer();
                                    mp2.spawnMeteorite(new ChunkOnly(w, cx, cz), mp.getSettings());
                                }
                            }
                        }
                    }
                }
                return true;
            }
            depth -= 15;
            if (depth < 40) {
                return false;
            }
        }
        return false;
    }
    
    private Iterable<NBTTagCompound> getNearByMeteorites(final World w, final int chunkX, final int chunkZ) {
        return WorldData.instance().spawnData().getNearByMeteorites(w.field_73011_w.getDimension(), chunkX, chunkZ);
    }
    
    private class MeteoriteSpawn implements IWorldCallable<Object>
    {
        private final int x;
        private final int z;
        private final int depth;
        
        public MeteoriteSpawn(final int x, final int depth, final int z) {
            this.x = x;
            this.z = z;
            this.depth = depth;
        }
        
        @Override
        public Object call(final World world) throws Exception {
            final int chunkX = this.x >> 4;
            final int chunkZ = this.z >> 4;
            double minSqDist = Double.MAX_VALUE;
            for (final NBTTagCompound data : MeteoriteWorldGen.this.getNearByMeteorites(world, chunkX, chunkZ)) {
                final MeteoritePlacer mp = new MeteoritePlacer();
                mp.spawnMeteorite(new ChunkOnly(world, chunkX, chunkZ), data);
                minSqDist = Math.min(minSqDist, mp.getSqDistance(this.x, this.z));
            }
            final boolean isCluster = minSqDist < 900.0 && Platform.getRandomFloat() < AEConfig.instance().getMeteoriteClusterChance();
            if (minSqDist > AEConfig.instance().getMinMeteoriteDistanceSq() || isCluster) {
                MeteoriteWorldGen.this.tryMeteorite(world, this.depth, this.x, this.z);
            }
            WorldData.instance().spawnData().setGenerated(world.field_73011_w.getDimension(), chunkX, chunkZ);
            WorldData.instance().compassData().service().updateArea(world, chunkX, chunkZ);
            return null;
        }
    }
}
