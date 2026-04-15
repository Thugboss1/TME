// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.api.crafting;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import flaxbeard.immersivepetroleum.common.network.MessageReservoirListSync;
import flaxbeard.immersivepetroleum.common.network.IPPacketHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import flaxbeard.immersivepetroleum.common.IPSaveData;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import blusunrize.immersiveengineering.api.DimensionChunkCoords;
import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashMap;

public class PumpjackHandler
{
    public static LinkedHashMap<ReservoirType, Integer> reservoirList;
    private static Map<Integer, HashMap<String, Integer>> totalWeightMap;
    public static HashMap<DimensionChunkCoords, Long> timeCache;
    public static HashMap<DimensionChunkCoords, OilWorldInfo> oilCache;
    public static double oilChance;
    private static int depositSize;
    private static HashMap<Biome, String> biomeNames;
    
    public static int getFluidAmount(final World world, final int chunkX, final int chunkZ) {
        if (world.field_72995_K) {
            return 0;
        }
        final OilWorldInfo info = getOilWorldInfo(world, chunkX, chunkZ);
        if (info == null || info.capacity == 0 || info.getType() == null || info.getType().fluid == null || (info.current == 0 && info.getType().replenishRate == 0)) {
            return 0;
        }
        return info.current;
    }
    
    public static Fluid getFluid(final World world, final int chunkX, final int chunkZ) {
        if (world.field_72995_K) {
            return null;
        }
        final OilWorldInfo info = getOilWorldInfo(world, chunkX, chunkZ);
        if (info == null || info.getType() == null) {
            return null;
        }
        return info.getType().getFluid();
    }
    
    public static int getResidualFluid(final World world, final int chunkX, final int chunkZ) {
        final OilWorldInfo info = getOilWorldInfo(world, chunkX, chunkZ);
        if (info == null || info.getType() == null || info.getType().fluid == null || info.capacity == 0 || (info.current == 0 && info.getType().replenishRate == 0)) {
            return 0;
        }
        final DimensionChunkCoords coords = new DimensionChunkCoords(world.field_73011_w.getDimension(), chunkX / PumpjackHandler.depositSize, chunkZ / PumpjackHandler.depositSize);
        final Long l = PumpjackHandler.timeCache.get(coords);
        if (l == null) {
            PumpjackHandler.timeCache.put(coords, world.func_82737_E());
            return info.getType().replenishRate;
        }
        final long lastTime = world.func_82737_E();
        PumpjackHandler.timeCache.put(coords, world.func_82737_E());
        return (lastTime != l) ? info.getType().replenishRate : 0;
    }
    
    public static OilWorldInfo getOilWorldInfo(final World world, final int chunkX, final int chunkZ) {
        if (world.field_72995_K) {
            return null;
        }
        final int dim = world.field_73011_w.getDimension();
        final DimensionChunkCoords coords = new DimensionChunkCoords(dim, chunkX / PumpjackHandler.depositSize, chunkZ / PumpjackHandler.depositSize);
        OilWorldInfo worldInfo = PumpjackHandler.oilCache.get(coords);
        if (worldInfo == null) {
            ReservoirType res = null;
            final Random r = world.func_72964_e(chunkX / PumpjackHandler.depositSize, chunkZ / PumpjackHandler.depositSize).func_76617_a(90210L);
            final double dd = r.nextDouble();
            final boolean empty = dd > PumpjackHandler.oilChance;
            final double size = r.nextDouble();
            final int query = r.nextInt();
            if (!empty) {
                final Biome biome = world.getBiomeForCoordsBody(new BlockPos(chunkX << 4, 64, chunkZ << 4));
                int weight = Math.abs(query % getTotalWeight(dim, biome));
                for (final Map.Entry<ReservoirType, Integer> e : PumpjackHandler.reservoirList.entrySet()) {
                    if (e.getKey().validDimension(dim) && e.getKey().validBiome(biome)) {
                        weight -= e.getValue();
                        if (weight < 0) {
                            res = e.getKey();
                            break;
                        }
                        continue;
                    }
                }
            }
            int capacity = 0;
            if (res != null) {
                capacity = (int)(size * (res.maxSize - res.minSize)) + res.minSize;
            }
            worldInfo = new OilWorldInfo();
            worldInfo.capacity = capacity;
            worldInfo.current = capacity;
            worldInfo.type = res;
            PumpjackHandler.oilCache.put(coords, worldInfo);
        }
        return worldInfo;
    }
    
    public static void depleteFluid(final World world, final int chunkX, final int chunkZ, final int amount) {
        final OilWorldInfo info = getOilWorldInfo(world, chunkX, chunkZ);
        info.current = Math.max(0, info.current - amount);
        IPSaveData.setDirty(world.field_73011_w.getDimension());
    }
    
    public static int getTotalWeight(final int dim, final Biome biome) {
        if (!PumpjackHandler.totalWeightMap.containsKey(dim)) {
            PumpjackHandler.totalWeightMap.put(dim, new HashMap<String, Integer>());
        }
        final Map<String, Integer> dimMap = PumpjackHandler.totalWeightMap.get(dim);
        final String biomeName = getBiomeName(biome);
        if (dimMap.containsKey(biomeName)) {
            return dimMap.get(biomeName);
        }
        int totalWeight = 0;
        for (final Map.Entry<ReservoirType, Integer> e : PumpjackHandler.reservoirList.entrySet()) {
            if (e.getKey().validDimension(dim) && e.getKey().validBiome(biome)) {
                totalWeight += e.getValue();
            }
        }
        dimMap.put(biomeName, totalWeight);
        return totalWeight;
    }
    
    public static ReservoirType addReservoir(final String name, final String fluid, final int minSize, final int maxSize, final int replenishRate, final int weight) {
        final ReservoirType mix = new ReservoirType(name, fluid, minSize, maxSize, replenishRate);
        PumpjackHandler.reservoirList.put(mix, weight);
        return mix;
    }
    
    public static void recalculateChances(final boolean mutePackets) {
        PumpjackHandler.totalWeightMap.clear();
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER && !mutePackets) {
            final HashMap<ReservoirType, Integer> packetMap = new HashMap<ReservoirType, Integer>();
            for (final Map.Entry<ReservoirType, Integer> e : PumpjackHandler.reservoirList.entrySet()) {
                if (e.getKey() != null && e.getValue() != null) {
                    packetMap.put(e.getKey(), e.getValue());
                }
            }
            IPPacketHandler.INSTANCE.sendToAll((IMessage)new MessageReservoirListSync(packetMap));
        }
    }
    
    public static String getBiomeName(final Biome biome) {
        if (!PumpjackHandler.biomeNames.containsKey(biome)) {
            final String biomeName = (String)ReflectionHelper.getPrivateValue((Class)Biome.class, (Object)biome, 17);
            PumpjackHandler.biomeNames.put(biome, biomeName.replace(" ", "").replace("_", "").toLowerCase());
        }
        return PumpjackHandler.biomeNames.get(biome);
    }
    
    public static String convertConfigName(final String str) {
        return str.replace(" ", "").toUpperCase();
    }
    
    public static String getBiomeDisplayName(final String str) {
        String ret = "";
        for (int i = 0; i < str.length(); ++i) {
            final char c = str.charAt(i);
            if (Character.isUpperCase(c) && i != 0 && str.charAt(i - 1) != ' ') {
                ret = ret + " " + c;
            }
            else {
                ret += c;
            }
        }
        return ret;
    }
    
    static {
        PumpjackHandler.reservoirList = new LinkedHashMap<ReservoirType, Integer>();
        PumpjackHandler.totalWeightMap = new HashMap<Integer, HashMap<String, Integer>>();
        PumpjackHandler.timeCache = new HashMap<DimensionChunkCoords, Long>();
        PumpjackHandler.oilCache = new HashMap<DimensionChunkCoords, OilWorldInfo>();
        PumpjackHandler.oilChance = 100.0;
        PumpjackHandler.depositSize = 1;
        PumpjackHandler.biomeNames = new HashMap<Biome, String>();
    }
    
    public static class ReservoirType
    {
        public String name;
        public String fluid;
        public int minSize;
        public int maxSize;
        public int replenishRate;
        public int[] dimensionWhitelist;
        public int[] dimensionBlacklist;
        public String[] biomeWhitelist;
        public String[] biomeBlacklist;
        private Fluid f;
        
        public ReservoirType(final String name, final String fluid, final int minSize, final int maxSize, final int replenishRate) {
            this.dimensionWhitelist = new int[0];
            this.dimensionBlacklist = new int[0];
            this.biomeWhitelist = new String[0];
            this.biomeBlacklist = new String[0];
            this.name = name;
            this.fluid = fluid;
            this.minSize = minSize;
            this.maxSize = maxSize;
            this.replenishRate = replenishRate;
        }
        
        public Fluid getFluid() {
            if (this.fluid == null) {
                return null;
            }
            if (this.f == null) {
                this.f = FluidRegistry.getFluid(this.fluid);
            }
            return this.f;
        }
        
        public boolean validDimension(final int dim) {
            if (this.dimensionWhitelist != null && this.dimensionWhitelist.length > 0) {
                for (final int white : this.dimensionWhitelist) {
                    if (dim == white) {
                        return true;
                    }
                }
                return false;
            }
            if (this.dimensionBlacklist != null && this.dimensionBlacklist.length > 0) {
                for (final int black : this.dimensionBlacklist) {
                    if (dim == black) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
        
        public boolean validBiome(final Biome biome) {
            if (biome == null) {
                return false;
            }
            if (this.biomeWhitelist != null && this.biomeWhitelist.length > 0) {
                for (final String white : this.biomeWhitelist) {
                    for (final BiomeDictionary.Type biomeType : BiomeDictionary.getTypes(biome)) {
                        if (PumpjackHandler.convertConfigName(white).equals(biomeType.getName())) {
                            return true;
                        }
                    }
                }
                return false;
            }
            if (this.biomeBlacklist != null && this.biomeBlacklist.length > 0) {
                for (final String black : this.biomeBlacklist) {
                    for (final BiomeDictionary.Type biomeType : BiomeDictionary.getTypes(biome)) {
                        if (PumpjackHandler.convertConfigName(black).equals(biomeType.getName())) {
                            return false;
                        }
                    }
                }
                return true;
            }
            return true;
        }
        
        public NBTTagCompound writeToNBT() {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74778_a("name", this.name);
            tag.func_74778_a("fluid", this.fluid);
            tag.func_74768_a("minSize", this.minSize);
            tag.func_74768_a("maxSize", this.maxSize);
            tag.func_74768_a("replenishRate", this.replenishRate);
            tag.func_74783_a("dimensionWhitelist", this.dimensionWhitelist);
            tag.func_74783_a("dimensionBlacklist", this.dimensionBlacklist);
            final NBTTagList wl = new NBTTagList();
            for (final String s : this.biomeWhitelist) {
                wl.func_74742_a((NBTBase)new NBTTagString(s));
            }
            tag.func_74782_a("biomeWhitelist", (NBTBase)wl);
            final NBTTagList bl = new NBTTagList();
            for (final String s2 : this.biomeBlacklist) {
                bl.func_74742_a((NBTBase)new NBTTagString(s2));
            }
            tag.func_74782_a("biomeBlacklist", (NBTBase)wl);
            return tag;
        }
        
        public static ReservoirType readFromNBT(final NBTTagCompound tag) {
            final String name = tag.func_74779_i("name");
            final String fluid = tag.func_74779_i("fluid");
            final int minSize = tag.func_74762_e("minSize");
            final int maxSize = tag.func_74762_e("maxSize");
            final int replenishRate = tag.func_74762_e("replenishRate");
            final ReservoirType res = new ReservoirType(name, fluid, minSize, maxSize, replenishRate);
            res.dimensionWhitelist = tag.func_74759_k("dimensionWhitelist");
            res.dimensionBlacklist = tag.func_74759_k("dimensionBlacklist");
            final NBTTagList wl = (NBTTagList)tag.func_74781_a("biomeWhitelist");
            res.biomeWhitelist = new String[wl.func_74745_c()];
            for (int i = 0; i < wl.func_74745_c(); ++i) {
                res.biomeWhitelist[i] = wl.func_150307_f(i);
            }
            final NBTTagList bl = (NBTTagList)tag.func_74781_a("biomeBlacklist");
            res.biomeBlacklist = new String[bl.func_74745_c()];
            for (int j = 0; j < bl.func_74745_c(); ++j) {
                res.biomeBlacklist[j] = bl.func_150307_f(j);
            }
            return res;
        }
    }
    
    public static class OilWorldInfo
    {
        public ReservoirType type;
        public ReservoirType overrideType;
        public int capacity;
        public int current;
        
        public ReservoirType getType() {
            return (this.overrideType == null) ? this.type : this.overrideType;
        }
        
        public NBTTagCompound writeToNBT() {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a("capacity", this.capacity);
            tag.func_74768_a("oil", this.current);
            if (this.type != null) {
                tag.func_74778_a("type", this.type.name);
            }
            if (this.overrideType != null) {
                tag.func_74778_a("overrideType", this.overrideType.name);
            }
            return tag;
        }
        
        public static OilWorldInfo readFromNBT(final NBTTagCompound tag) {
            final OilWorldInfo info = new OilWorldInfo();
            info.capacity = tag.func_74762_e("capacity");
            info.current = tag.func_74762_e("oil");
            if (tag.func_74764_b("type")) {
                final String s = tag.func_74779_i("type");
                for (final ReservoirType res : PumpjackHandler.reservoirList.keySet()) {
                    if (s.equalsIgnoreCase(res.name)) {
                        info.type = res;
                    }
                }
            }
            else if (info.current > 0) {
                for (final ReservoirType res2 : PumpjackHandler.reservoirList.keySet()) {
                    if (res2.name.equalsIgnoreCase("oil")) {
                        info.type = res2;
                    }
                }
                if (info.type == null) {
                    return null;
                }
            }
            if (tag.func_74764_b("overrideType")) {
                final String s = tag.func_74779_i("overrideType");
                for (final ReservoirType res : PumpjackHandler.reservoirList.keySet()) {
                    if (s.equalsIgnoreCase(res.name)) {
                        info.overrideType = res;
                    }
                }
            }
            return info;
        }
    }
}
