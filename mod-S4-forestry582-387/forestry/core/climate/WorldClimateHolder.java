// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.climate;

import forestry.api.core.INbtWritable;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.MathHelper;
import forestry.api.climate.Position2D;
import java.util.Set;
import net.minecraft.util.math.ChunkPos;
import java.util.HashSet;
import net.minecraft.util.math.BlockPos;
import forestry.api.climate.IClimateTransformer;
import java.util.Arrays;
import forestry.api.climate.IClimateState;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.nbt.NBTTagLongArray;
import net.minecraft.nbt.NBTBase;
import java.util.Map;
import net.minecraft.nbt.NBTTagList;
import forestry.core.utils.NBTUtilForestry;
import net.minecraft.nbt.NBTTagCompound;
import it.unimi.dsi.fastutil.longs.Long2LongArrayMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import forestry.api.climate.IWorldClimateHolder;
import net.minecraft.world.storage.WorldSavedData;

public class WorldClimateHolder extends WorldSavedData implements IWorldClimateHolder
{
    private static final TransformerData DEFAULT_DATA;
    static final String NAME = "forestry_climate";
    private static final String TRANSFORMERS_KEY = "Transformers";
    private static final String CHUNK_KEY = "Chunk";
    private static final String TRANSFORMERS_DATA_KEY = "Data";
    private static final String STATE_DATA_KEY = "Data";
    private static final String POS_KEY = "Pos";
    private static final String RANGE_KEY = "Range";
    private static final String CIRCULAR_KEY = "circular";
    private static final String CHUNKS_KEY = "Chunks";
    private final Long2ObjectMap<TransformerData> transformers;
    private final Long2ObjectMap<long[]> transformersByChunk;
    private final Long2LongMap chunkUpdates;
    @Nullable
    private World world;
    
    public WorldClimateHolder(final String name) {
        super(name);
        this.transformers = (Long2ObjectMap<TransformerData>)new Long2ObjectOpenHashMap();
        this.transformersByChunk = (Long2ObjectMap<long[]>)new Long2ObjectOpenHashMap();
        this.chunkUpdates = (Long2LongMap)new Long2LongArrayMap();
    }
    
    public void setWorld(@Nullable final World world) {
        this.world = world;
    }
    
    public void func_76184_a(final NBTTagCompound nbt) {
        this.transformers.clear();
        final NBTTagList transformerData = nbt.func_150295_c("Transformers", 10);
        for (int i = 0; i < transformerData.func_74745_c(); ++i) {
            final NBTTagCompound tagCompound = transformerData.func_150305_b(i);
            final TransformerData data = new TransformerData(tagCompound);
            this.transformers.put(data.position, (Object)data);
        }
        final NBTTagList chunkData = nbt.func_150295_c("Chunk", 10);
        for (int j = 0; j < chunkData.func_74745_c(); ++j) {
            final NBTTagCompound tagCompound2 = chunkData.func_150305_b(j);
            final long pos = tagCompound2.func_74763_f("Pos");
            final long[] chunkTransformers = NBTUtilForestry.getLongArray(tagCompound2.func_74781_a("Data"));
            this.transformersByChunk.put(pos, (Object)chunkTransformers);
        }
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound compound) {
        final NBTTagList transformerData = new NBTTagList();
        for (final Map.Entry<Long, TransformerData> entry : this.transformers.entrySet()) {
            final TransformerData data = entry.getValue();
            transformerData.func_74742_a((NBTBase)data.writeToNBT(new NBTTagCompound()));
        }
        compound.func_74782_a("Transformers", (NBTBase)transformerData);
        final NBTTagList chunkData = new NBTTagList();
        for (final Map.Entry<Long, long[]> entry2 : this.transformersByChunk.entrySet()) {
            final NBTTagCompound tagCompound = new NBTTagCompound();
            tagCompound.func_74772_a("Pos", (long)entry2.getKey());
            tagCompound.func_74782_a("Data", (NBTBase)new NBTTagLongArray((long[])entry2.getValue()));
            chunkData.func_74742_a((NBTBase)tagCompound);
        }
        compound.func_74782_a("Chunk", (NBTBase)chunkData);
        return compound;
    }
    
    public IClimateState getClimate(final long position) {
        return ((TransformerData)this.transformers.getOrDefault((Object)position, (Object)WorldClimateHolder.DEFAULT_DATA)).climateState;
    }
    
    public void addTransformer(final long chunkPos, final long transformerPos) {
        final long[] oldData = (long[])this.transformersByChunk.get(chunkPos);
        long[] newData;
        if (oldData != null) {
            for (final long pos : oldData) {
                if (pos == transformerPos) {
                    return;
                }
            }
            newData = Arrays.copyOf(oldData, oldData.length + 1);
        }
        else {
            newData = new long[] { 0L };
        }
        newData[newData.length - 1] = transformerPos;
        this.transformersByChunk.put(chunkPos, (Object)newData);
        this.func_76186_a(true);
        this.markChunkUpdate(chunkPos);
    }
    
    public void removeTransformer(final long chunkPos, final long transformerPos) {
        final long[] oldData = (long[])this.transformersByChunk.get(chunkPos);
        if (oldData == null) {
            return;
        }
        for (final long pos : oldData) {
            if (pos == transformerPos) {
                if (oldData.length == 1) {
                    this.transformersByChunk.remove(chunkPos);
                    this.chunkUpdates.remove(chunkPos);
                }
                else {
                    final long[] newData = Arrays.copyOf(oldData, oldData.length - 1);
                    this.transformersByChunk.put(chunkPos, (Object)newData);
                }
                this.func_76186_a(true);
                this.markChunkUpdate(chunkPos);
                return;
            }
        }
    }
    
    private void markChunkUpdate(final long chunkPos) {
        if (this.world != null) {
            this.chunkUpdates.put(chunkPos, this.world.func_82737_E());
        }
    }
    
    public void updateTransformer(final IClimateTransformer transformer) {
        final BlockPos position = transformer.getCoordinates();
        final long longPos = position.func_177986_g();
        final TransformerData data = (TransformerData)this.transformers.get(longPos);
        if (data != null) {
            final boolean needChunkUpdate = data.range != transformer.getRange() || data.circular != transformer.isCircular() || data.chunks.length == 0;
            final boolean needClimateUpdate = !data.climateState.equals(transformer.getCurrent());
            data.climateState = transformer.getCurrent().toImmutable();
            if (needChunkUpdate) {
                data.circular = transformer.isCircular();
                data.range = transformer.getRange();
                data.chunks = this.updateTransformerChunks(transformer, needClimateUpdate);
            }
            else if (needClimateUpdate) {
                for (final long chunkPos : data.chunks) {
                    this.markChunkUpdate(chunkPos);
                }
            }
        }
        else {
            final long[] transformerChunks = this.updateTransformerChunks(transformer, false);
            this.transformers.put(longPos, (Object)new TransformerData(longPos, transformer.getCurrent().toImmutable(), transformer.getRange(), transformer.isCircular(), transformerChunks));
        }
        this.func_76186_a(true);
    }
    
    private long[] updateTransformerChunks(final IClimateTransformer transformer, final boolean forceDirty) {
        final BlockPos transformerPos = transformer.getCoordinates();
        final long longPos = transformerPos.func_177986_g();
        final int range = transformer.getRange();
        final Set<Long> chunkSet = new HashSet<Long>();
        for (int x = transformerPos.func_177958_n() - range; x <= transformerPos.func_177958_n() + range; x += 16) {
            for (int z = transformerPos.func_177952_p() - range; z <= transformerPos.func_177952_p() + range; z += 16) {
                final int chunkX = x >> 4;
                final int chunkZ = z >> 4;
                final long chunkPos = ChunkPos.func_77272_a(chunkX, chunkZ);
                this.addTransformer(chunkPos, longPos);
                chunkSet.add(chunkPos);
                if (forceDirty) {
                    this.markChunkUpdate(chunkPos);
                }
            }
        }
        return chunkSet.stream().mapToLong(l -> l).toArray();
    }
    
    public void removeTransformer(final IClimateTransformer transformer) {
        this.removeTransformerChunks(transformer);
        this.transformers.remove(transformer.getCoordinates().func_177986_g());
        this.func_76186_a(true);
    }
    
    private void removeTransformerChunks(final IClimateTransformer transformer) {
        final BlockPos transformerPos = transformer.getCoordinates();
        final long longPos = transformerPos.func_177986_g();
        final TransformerData data = (TransformerData)this.transformers.get(longPos);
        if (data == null) {
            return;
        }
        for (final long chunkPos : data.chunks) {
            this.removeTransformer(chunkPos, longPos);
        }
    }
    
    public int getRange(final long position) {
        return ((TransformerData)this.transformers.getOrDefault((Object)position, (Object)WorldClimateHolder.DEFAULT_DATA)).range;
    }
    
    public boolean isCircular(final long position) {
        return ((TransformerData)this.transformers.getOrDefault((Object)position, (Object)WorldClimateHolder.DEFAULT_DATA)).circular;
    }
    
    public boolean isPositionInTransformerRange(final long position, final Position2D blockPos) {
        final BlockPos pos = BlockPos.func_177969_a(position);
        final int range = this.getRange(position);
        if (this.isCircular(position)) {
            final double distance = (double)Math.round(blockPos.getDistance(pos));
            return range > 0.0f && distance <= range;
        }
        return MathHelper.func_76130_a(blockPos.getX() - pos.func_177958_n()) <= range && MathHelper.func_76130_a(blockPos.getZ() - pos.func_177952_p()) <= range;
    }
    
    public IClimateState getState(final BlockPos pos) {
        final long chunkPos = ChunkPos.func_77272_a(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
        if (!this.transformersByChunk.containsKey(chunkPos)) {
            return ClimateStateHelper.INSTANCE.absent();
        }
        double transformerCount = 0.0;
        IClimateState state = ClimateStateHelper.INSTANCE.mutableZero();
        for (final long transformerPos : (long[])this.transformersByChunk.get(chunkPos)) {
            if (this.isPositionInTransformerRange(transformerPos, new Position2D((Vec3i)pos))) {
                state = state.add(this.getClimate(transformerPos));
                ++transformerCount;
            }
        }
        return (transformerCount > 0.0) ? state.multiply(1.0 / transformerCount).toImmutable() : ClimateStateHelper.INSTANCE.absent();
    }
    
    public boolean hasTransformers(final BlockPos pos) {
        return this.transformersByChunk.containsKey(ChunkPos.func_77272_a(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4));
    }
    
    public long getLastUpdate(final BlockPos pos) {
        return this.getLastUpdate(ChunkPos.func_77272_a(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4));
    }
    
    public long getLastUpdate(final long chunkPos) {
        return this.chunkUpdates.get(chunkPos);
    }
    
    static {
        DEFAULT_DATA = new TransformerData(0L, ClimateStateHelper.INSTANCE.absent(), 0, false, new long[0]);
    }
    
    private static class TransformerData implements INbtWritable
    {
        private IClimateState climateState;
        private int range;
        private boolean circular;
        private long position;
        private long[] chunks;
        
        private TransformerData(final long position, final IClimateState climateState, final int range, final boolean circular, final long[] chunks) {
            this.climateState = ClimateStateHelper.INSTANCE.absent();
            this.chunks = new long[0];
            this.position = position;
            this.climateState = climateState;
            this.range = range;
            this.circular = circular;
            this.chunks = chunks;
        }
        
        private TransformerData(final NBTTagCompound nbt) {
            this.climateState = ClimateStateHelper.INSTANCE.absent();
            this.chunks = new long[0];
            this.position = nbt.func_74763_f("Pos");
            this.range = nbt.func_74762_e("Range");
            this.climateState = ClimateStateHelper.INSTANCE.create(nbt.func_74775_l("Data"));
            this.circular = nbt.func_74767_n("circular");
            this.chunks = NBTUtilForestry.getLongArray(nbt.func_74781_a("Chunks"));
        }
        
        @Override
        public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
            nbt.func_74772_a("Pos", this.position);
            nbt.func_74782_a("Data", (NBTBase)ClimateStateHelper.INSTANCE.writeToNBT(new NBTTagCompound(), this.climateState));
            nbt.func_74768_a("Range", this.range);
            nbt.func_74757_a("circular", this.circular);
            nbt.func_74782_a("Chunks", (NBTBase)new NBTTagLongArray(this.chunks));
            return nbt;
        }
    }
}
