// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.world.worldgen;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import com.google.common.collect.Lists;
import net.minecraft.util.math.ChunkPos;
import java.util.Map;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import java.util.List;
import net.minecraft.world.storage.WorldSavedData;

public class SlimeIslandData extends WorldSavedData
{
    private final List<StructureBoundingBox> islands;
    private final Map<ChunkPos, Long> chunksToGenerate;
    
    public SlimeIslandData(final String name) {
        super(name);
        this.islands = Lists.newArrayList();
        this.chunksToGenerate = new ConcurrentHashMap<ChunkPos, Long>();
    }
    
    public void markChunkForGeneration(final int chunkX, final int chunkZ, final long seed) {
        this.chunksToGenerate.put(new ChunkPos(chunkX, chunkZ), seed);
    }
    
    public Optional<Long> getSeedForChunkToGenerate(final int chunkX, final int chunkZ) {
        return Optional.ofNullable(this.chunksToGenerate.get(new ChunkPos(chunkX, chunkZ)));
    }
    
    public boolean markChunkAsGenerated(final int chunkX, final int chunkZ) {
        return this.chunksToGenerate.remove(new ChunkPos(chunkX, chunkZ)) != null;
    }
    
    public List<StructureBoundingBox> getIslands() {
        return this.islands;
    }
    
    public void func_76184_a(@Nonnull final NBTTagCompound nbt) {
        this.islands.clear();
        final NBTTagList tagList = nbt.func_150295_c("slimeislands", 11);
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            this.islands.add(new StructureBoundingBox(tagList.func_150306_c(i)));
        }
    }
    
    @Nonnull
    public NBTTagCompound func_189551_b(@Nonnull final NBTTagCompound nbt) {
        final NBTTagList tagList = new NBTTagList();
        for (final StructureBoundingBox sbb : this.islands) {
            tagList.func_74742_a((NBTBase)sbb.func_151535_h());
        }
        nbt.func_74782_a("slimeislands", (NBTBase)tagList);
        return nbt;
    }
}
