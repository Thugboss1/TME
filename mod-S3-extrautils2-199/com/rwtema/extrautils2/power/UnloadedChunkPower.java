// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power;

import net.minecraft.world.gen.ChunkProviderServer;
import java.util.Map;
import javax.annotation.Nonnull;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.DimensionManager;
import gnu.trove.map.hash.TObjectFloatHashMap;
import net.minecraft.util.math.ChunkPos;
import java.util.HashMap;
import com.rwtema.extrautils2.blocks.BlockPassiveGenerator;
import com.google.common.collect.HashBiMap;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Iterator;
import gnu.trove.map.hash.TIntObjectHashMap;
import com.google.common.collect.BiMap;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.INBTSerializable;

public class UnloadedChunkPower implements INBTSerializable<NBTTagList>
{
    static final BiMap<String, IWorldPowerMultiplier> passiveRegistry;
    static final BiMap<IWorldPowerMultiplier, String> passiveRegistryInv;
    public TIntObjectHashMap<FreqData> freqs;
    boolean dirty;
    
    public UnloadedChunkPower() {
        this.freqs = (TIntObjectHashMap<FreqData>)new TIntObjectHashMap();
        this.dirty = true;
    }
    
    public void rebuild() {
        this.freqs.retainEntries((a, b) -> {
            b.clearLoadedChunks();
            return !b.isEmpty();
        });
        final PowerManager instance = PowerManager.instance;
        for (final IPower powerHandler : instance.assignedValues.keySet()) {
            if (!powerHandler.isLoaded()) {
                continue;
            }
            final World world = powerHandler.world();
            final BlockPos location = powerHandler.getLocation();
            if (world == null) {
                continue;
            }
            if (location == null) {
                continue;
            }
            final IWorldPowerMultiplier multiplier = powerHandler.getMultiplier();
            if (!UnloadedChunkPower.passiveRegistryInv.containsKey((Object)multiplier)) {
                continue;
            }
            final float power = powerHandler.getPower();
            if (power == 0.0f) {
                continue;
            }
            if (Float.isNaN(power)) {
                continue;
            }
            final int frequency = powerHandler.frequency();
            FreqData freqData = (FreqData)this.freqs.get(frequency);
            if (freqData == null) {
                freqData = new FreqData();
                this.freqs.put(frequency, (Object)freqData);
            }
            freqData.addPowerEntry(world, location, multiplier, power);
        }
        PowerSettings.instance.markDirty();
    }
    
    public NBTTagList serializeNBT() {
        final NBTTagList freqList = new NBTTagList();
        this.freqs.forEachEntry((a, b) -> {
            final NBTTagCompound freqData = new NBTTagCompound();
            freqData.func_74768_a("Freq", a);
            freqData.func_74782_a("Data", (NBTBase)b.serializeNBT());
            freqList.func_74742_a((NBTBase)freqData);
            return true;
        });
        return freqList;
    }
    
    public void deserializeNBT(final NBTTagList nbt) {
        this.freqs.clear();
        for (int i = 0; i < nbt.func_74745_c(); ++i) {
            final NBTTagCompound freqData = nbt.func_150305_b(i);
            final int freq = freqData.func_74762_e("Freq");
            final FreqData data = new FreqData();
            data.deserializeNBT(freqData.func_74775_l("Data"));
            this.freqs.put(freq, (Object)data);
        }
    }
    
    static {
        passiveRegistry = (BiMap)HashBiMap.create();
        passiveRegistryInv = UnloadedChunkPower.passiveRegistry.inverse();
        UnloadedChunkPower.passiveRegistry.put((Object)"Constant", (Object)IWorldPowerMultiplier.CONSTANT);
        UnloadedChunkPower.passiveRegistry.put((Object)"Solar", (Object)BlockPassiveGenerator.GeneratorType.SOLAR);
        UnloadedChunkPower.passiveRegistry.put((Object)"Lunar", (Object)BlockPassiveGenerator.GeneratorType.LUNAR);
        UnloadedChunkPower.passiveRegistry.put((Object)"Wind", (Object)BlockPassiveGenerator.GeneratorType.WIND);
        UnloadedChunkPower.passiveRegistry.put((Object)"Water", (Object)BlockPassiveGenerator.GeneratorType.WATER);
        UnloadedChunkPower.passiveRegistry.put((Object)"Lava", (Object)BlockPassiveGenerator.GeneratorType.LAVA);
        UnloadedChunkPower.passiveRegistry.put((Object)"Fire", (Object)BlockPassiveGenerator.GeneratorType.FIRE);
        UnloadedChunkPower.passiveRegistry.put((Object)"Dragon", (Object)BlockPassiveGenerator.GeneratorType.DRAGON_EGG);
    }
    
    public static class FreqData implements INBTSerializable<NBTTagCompound>
    {
        TIntObjectHashMap<HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>>> worldChunkDataCreators;
        TIntObjectHashMap<HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>>> worldChunkDataDrainers;
        private TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>> unloadedPowerCreators;
        private TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>> unloadedPowerDrainers;
        
        public FreqData() {
            this.worldChunkDataCreators = (TIntObjectHashMap<HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>>>)new TIntObjectHashMap();
            this.worldChunkDataDrainers = (TIntObjectHashMap<HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>>>)new TIntObjectHashMap();
            this.unloadedPowerCreators = (TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>>)new TIntObjectHashMap();
            this.unloadedPowerDrainers = (TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>>)new TIntObjectHashMap();
        }
        
        public float getPowerCreated() {
            return this.getPower(this.unloadedPowerCreators);
        }
        
        public float getPowerDrained() {
            return this.getPower(this.unloadedPowerDrainers);
        }
        
        public void getPowerCreated(final TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>> rawTypeCreators) {
            this.getPower(this.unloadedPowerCreators, rawTypeCreators);
        }
        
        public void getPowerDrained(final TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>> rawTypeDrainers) {
            this.getPower(this.unloadedPowerDrainers, rawTypeDrainers);
        }
        
        public float getPower(final TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>> unloadedPowerMap) {
            float t = 0.0f;
            for (final int dim : unloadedPowerMap.keys()) {
                final TObjectFloatHashMap<IWorldPowerMultiplier> map = (TObjectFloatHashMap<IWorldPowerMultiplier>)unloadedPowerMap.get(dim);
                final WorldServer world = DimensionManager.getWorld(dim);
                if (world == null) {
                    if (map.containsKey((Object)IWorldPowerMultiplier.CONSTANT)) {
                        t += map.get((Object)IWorldPowerMultiplier.CONSTANT);
                    }
                }
                else {
                    for (final IWorldPowerMultiplier multiplier : map.keySet()) {
                        t += multiplier.multiplier((World)world) * map.get((Object)multiplier);
                    }
                }
            }
            return t;
        }
        
        public void getPower(final TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>> unloadedPowerMap, final TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>> rawTypeMap) {
            for (final int dim : unloadedPowerMap.keys()) {
                final TObjectFloatHashMap<IWorldPowerMultiplier> map = (TObjectFloatHashMap<IWorldPowerMultiplier>)unloadedPowerMap.get(dim);
                TObjectFloatHashMap<IWorldPowerMultiplier> worldMap = (TObjectFloatHashMap<IWorldPowerMultiplier>)rawTypeMap.get(dim);
                if (worldMap == null) {
                    rawTypeMap.put(dim, (Object)(worldMap = (TObjectFloatHashMap<IWorldPowerMultiplier>)new TObjectFloatHashMap()));
                }
                for (final IWorldPowerMultiplier worldPowerMultiplier : map.keySet()) {
                    final float v = map.get((Object)worldPowerMultiplier);
                    worldMap.adjustOrPutValue((Object)worldPowerMultiplier, v, v);
                }
            }
        }
        
        public void clearLoadedChunks() {
            this.unload(this.worldChunkDataCreators, this.unloadedPowerCreators);
            this.unload(this.worldChunkDataDrainers, this.unloadedPowerDrainers);
        }
        
        public void unload(final TIntObjectHashMap<HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>>> worldChunkData, final TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>> unloadedPower) {
            unloadedPower.clear();
            worldChunkData.retainEntries((dimension, chunkMap) -> {
                final WorldServer world = DimensionManager.getWorld(dimension);
                if (world == null) {
                    return true;
                }
                final ChunkProviderServer chunkProvider = world.func_72863_F();
                final Iterator<Map.Entry<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>>> iterator = chunkMap.entrySet().iterator();
                while (iterator.hasNext()) {
                    final Map.Entry<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>> entry = iterator.next();
                    final ChunkPos key = entry.getKey();
                    final TObjectFloatHashMap<IWorldPowerMultiplier> powerMap = entry.getValue();
                    final long l = ChunkPos.func_77272_a(key.field_77276_a, key.field_77275_b);
                    if (chunkProvider.field_73244_f.containsKey(l)) {
                        iterator.remove();
                    }
                    else {
                        powerMap.forEachEntry((a, b) -> {
                            TObjectFloatHashMap<IWorldPowerMultiplier> worldMap = (TObjectFloatHashMap<IWorldPowerMultiplier>)unloadedPower.get(dimension);
                            if (worldMap == null) {
                                worldMap = (TObjectFloatHashMap<IWorldPowerMultiplier>)new TObjectFloatHashMap();
                                unloadedPower.put(dimension, (Object)worldMap);
                            }
                            worldMap.adjustOrPutValue((Object)a, b, b);
                            return true;
                        });
                    }
                }
                return !chunkMap.isEmpty();
            });
        }
        
        public boolean isEmpty() {
            return this.worldChunkDataCreators.isEmpty() && this.worldChunkDataDrainers.isEmpty();
        }
        
        public void addPowerEntry(final World world, final BlockPos location, final IWorldPowerMultiplier multiplier, float power) {
            final int dim = world.field_73011_w.getDimension();
            final ChunkPos pos = new ChunkPos(location);
            if (power == 0.0f || Float.isNaN(power)) {
                return;
            }
            TIntObjectHashMap<HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>>> worldChunkData;
            if (power < 0.0f) {
                power *= -1.0f;
                worldChunkData = this.worldChunkDataCreators;
            }
            else {
                worldChunkData = this.worldChunkDataDrainers;
            }
            HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>> chunkMap = (HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>>)worldChunkData.get(dim);
            if (chunkMap == null) {
                worldChunkData.put(dim, (Object)(chunkMap = new HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>>()));
            }
            final TObjectFloatHashMap<IWorldPowerMultiplier> powers = chunkMap.computeIfAbsent(pos, chunkPos -> new TObjectFloatHashMap());
            powers.adjustOrPutValue((Object)multiplier, power, power);
        }
        
        public NBTTagCompound serializeNBT() {
            final NBTTagCompound data = new NBTTagCompound();
            data.func_74782_a("Creators", (NBTBase)this.serializeList(this.worldChunkDataCreators));
            data.func_74782_a("Drainers", (NBTBase)this.serializeList(this.worldChunkDataDrainers));
            return data;
        }
        
        @Nonnull
        public NBTTagList serializeList(final TIntObjectHashMap<HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>>> worldChunkDataCreators) {
            final NBTTagList worldList = new NBTTagList();
            worldChunkDataCreators.forEachEntry((dimension, chunkMap) -> {
                final NBTTagCompound worldData = new NBTTagCompound();
                final NBTTagList chunkList = new NBTTagList();
                chunkMap.forEach((chunkCoord, powerMap) -> {
                    final NBTTagCompound chunkData = new NBTTagCompound();
                    chunkData.func_74768_a("CoordX", chunkCoord.field_77276_a);
                    chunkData.func_74768_a("CoordZ", chunkCoord.field_77275_b);
                    powerMap.keySet().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final IWorldPowerMultiplier multiplier = iterator.next();
                        final String s = (String)UnloadedChunkPower.passiveRegistryInv.get((Object)multiplier);
                        chunkData.func_74776_a(s, powerMap.get((Object)multiplier));
                    }
                    chunkList.func_74742_a((NBTBase)chunkData);
                    return;
                });
                worldData.func_74782_a("Chunks", (NBTBase)chunkList);
                worldData.func_74768_a("Dim", dimension);
                worldList.func_74742_a((NBTBase)worldData);
                return true;
            });
            return worldList;
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            this.deserialize(nbt, "Creators", this.worldChunkDataCreators);
            this.deserialize(nbt, "Drainers", this.worldChunkDataDrainers);
        }
        
        public void deserialize(final NBTTagCompound nbt, final String creators, final TIntObjectHashMap<HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>>> worldChunkData) {
            worldChunkData.clear();
            final NBTTagList worldList = nbt.func_150295_c(creators, 10);
            for (int i = 0; i < worldList.func_74745_c(); ++i) {
                final NBTTagCompound worldData = worldList.func_150305_b(i);
                final int dim = worldData.func_74762_e("Dim");
                final NBTTagList chunkList = worldData.func_150295_c("Chunks", 10);
                final HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>> chunkMap = new HashMap<ChunkPos, TObjectFloatHashMap<IWorldPowerMultiplier>>();
                for (int j = 0; j < chunkList.func_74745_c(); ++j) {
                    final NBTTagCompound chunkData = chunkList.func_150305_b(j);
                    final TObjectFloatHashMap<IWorldPowerMultiplier> multipliers = (TObjectFloatHashMap<IWorldPowerMultiplier>)new TObjectFloatHashMap();
                    for (final Map.Entry<String, IWorldPowerMultiplier> entry : UnloadedChunkPower.passiveRegistry.entrySet()) {
                        if (chunkData.func_74764_b((String)entry.getKey())) {
                            multipliers.put((Object)entry.getValue(), chunkData.func_74760_g((String)entry.getKey()));
                        }
                    }
                    final ChunkPos coord = new ChunkPos(chunkData.func_74762_e("CoordX"), chunkData.func_74762_e("CoordZ"));
                    chunkMap.put(coord, multipliers);
                }
                worldChunkData.put(dim, (Object)chunkMap);
            }
        }
    }
}
