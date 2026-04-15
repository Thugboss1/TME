// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import java.util.HashSet;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.api.IEApi;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.IESaveData;
import java.util.Random;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.util.network.MessageMineralListSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.Map;
import java.util.Set;
import blusunrize.immersiveengineering.api.DimensionChunkCoords;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class ExcavatorHandler
{
    public static LinkedHashMap<MineralMix, Integer> mineralList;
    public static HashMap<DimensionChunkCoords, MineralWorldInfo> mineralCache;
    private static HashMap<Integer, Set<MineralMix>> dimensionPermittedMinerals;
    public static int mineralVeinCapacity;
    public static double mineralChance;
    public static int[] defaultDimensionBlacklist;
    public static boolean allowPackets;
    
    public static MineralMix addMineral(final String name, final int mineralWeight, final float failChance, final String[] ores, final float[] chances) {
        assert ores.length == chances.length;
        final MineralMix mix = new MineralMix(name, failChance, ores, chances);
        ExcavatorHandler.mineralList.put(mix, mineralWeight);
        return mix;
    }
    
    public static void recalculateChances(final boolean mutePackets) {
        for (final Map.Entry<MineralMix, Integer> e : ExcavatorHandler.mineralList.entrySet()) {
            e.getKey().recalculateChances();
        }
        ExcavatorHandler.dimensionPermittedMinerals.clear();
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER && ExcavatorHandler.allowPackets && !mutePackets) {
            final HashMap<MineralMix, Integer> packetMap = new HashMap<MineralMix, Integer>();
            for (final Map.Entry<MineralMix, Integer> e2 : ExcavatorHandler.mineralList.entrySet()) {
                if (e2.getKey() != null && e2.getValue() != null) {
                    packetMap.put(e2.getKey(), e2.getValue());
                }
            }
            ImmersiveEngineering.packetHandler.sendToAll((IMessage)new MessageMineralListSync(packetMap));
        }
    }
    
    public static MineralMix getRandomMineral(final World world, final int chunkX, final int chunkZ) {
        if (world.field_72995_K) {
            return null;
        }
        final MineralWorldInfo info = getMineralWorldInfo(world, chunkX, chunkZ);
        if (info == null || (info.mineral == null && info.mineralOverride == null)) {
            return null;
        }
        if (ExcavatorHandler.mineralVeinCapacity >= 0 && info.depletion > ExcavatorHandler.mineralVeinCapacity) {
            return null;
        }
        return (info.mineralOverride != null) ? info.mineralOverride : info.mineral;
    }
    
    public static MineralWorldInfo getMineralWorldInfo(final World world, final int chunkX, final int chunkZ) {
        return getMineralWorldInfo(world, new DimensionChunkCoords(world.field_73011_w.getDimension(), chunkX, chunkZ), false);
    }
    
    public static MineralWorldInfo getMineralWorldInfo(final World world, final DimensionChunkCoords chunkCoords, final boolean guaranteed) {
        if (world.field_72995_K) {
            return null;
        }
        MineralWorldInfo worldInfo = ExcavatorHandler.mineralCache.get(chunkCoords);
        if (worldInfo == null) {
            MineralMix mix = null;
            final Random r = world.func_72964_e(chunkCoords.field_77276_a, chunkCoords.field_77275_b).func_76617_a(940610L);
            final double dd = r.nextDouble();
            final boolean empty = !guaranteed && dd > ExcavatorHandler.mineralChance;
            if (!empty) {
                final MineralSelection selection = new MineralSelection(world, chunkCoords, 2);
                if (selection.getTotalWeight() > 0) {
                    int weight = selection.getRandomWeight(r);
                    for (final Map.Entry<MineralMix, Integer> e : selection.getMinerals()) {
                        weight -= e.getValue();
                        if (weight < 0) {
                            mix = e.getKey();
                            break;
                        }
                    }
                }
            }
            worldInfo = new MineralWorldInfo();
            worldInfo.mineral = mix;
            ExcavatorHandler.mineralCache.put(chunkCoords, worldInfo);
        }
        return worldInfo;
    }
    
    public static void depleteMinerals(final World world, final int chunkX, final int chunkZ) {
        final MineralWorldInfo mineralWorldInfo;
        final MineralWorldInfo info = mineralWorldInfo = getMineralWorldInfo(world, chunkX, chunkZ);
        ++mineralWorldInfo.depletion;
        IESaveData.setDirty(world.field_73011_w.getDimension());
    }
    
    static {
        ExcavatorHandler.mineralList = new LinkedHashMap<MineralMix, Integer>();
        ExcavatorHandler.mineralCache = new HashMap<DimensionChunkCoords, MineralWorldInfo>();
        ExcavatorHandler.dimensionPermittedMinerals = new HashMap<Integer, Set<MineralMix>>();
        ExcavatorHandler.mineralVeinCapacity = 0;
        ExcavatorHandler.mineralChance = 0.0;
        ExcavatorHandler.defaultDimensionBlacklist = new int[0];
        ExcavatorHandler.allowPackets = false;
    }
    
    public static class MineralMix
    {
        public String name;
        public float failChance;
        public String[] ores;
        public float[] chances;
        public NonNullList<ItemStack> oreOutput;
        public float[] recalculatedChances;
        boolean isValid;
        public HashMap<String, String> replacementOres;
        public int[] dimensionWhitelist;
        public int[] dimensionBlacklist;
        
        public MineralMix(final String name, final float failChance, final String[] ores, final float[] chances) {
            this.isValid = false;
            this.dimensionWhitelist = new int[0];
            this.dimensionBlacklist = new int[0];
            this.name = name;
            this.failChance = failChance;
            this.ores = ores;
            this.chances = chances;
            this.dimensionBlacklist = ExcavatorHandler.defaultDimensionBlacklist.clone();
        }
        
        public MineralMix addReplacement(final String original, final String replacement) {
            if (this.replacementOres == null) {
                this.replacementOres = new HashMap<String, String>();
            }
            this.replacementOres.put(original, replacement);
            return this;
        }
        
        public void recalculateChances() {
            double chanceSum = 0.0;
            final NonNullList<ItemStack> existing = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            final ArrayList<Double> reChances = new ArrayList<Double>();
            for (int i = 0; i < this.ores.length; ++i) {
                String ore = this.ores[i];
                if (this.replacementOres != null && !ApiUtils.isExistingOreName(ore) && this.replacementOres.containsKey(ore)) {
                    ore = this.replacementOres.get(ore);
                }
                if (ore != null && !ore.isEmpty() && ApiUtils.isExistingOreName(ore)) {
                    final ItemStack preferredOre = IEApi.getPreferredOreStack(ore);
                    if (!preferredOre.func_190926_b()) {
                        existing.add((Object)preferredOre);
                        reChances.add((double)this.chances[i]);
                        chanceSum += this.chances[i];
                    }
                }
            }
            this.isValid = (existing.size() > 0);
            this.oreOutput = existing;
            this.recalculatedChances = new float[reChances.size()];
            for (int i = 0; i < reChances.size(); ++i) {
                this.recalculatedChances[i] = (float)(reChances.get(i) / chanceSum);
            }
        }
        
        public ItemStack getRandomOre(final Random rand) {
            float r = rand.nextFloat();
            for (int i = 0; i < this.recalculatedChances.length; ++i) {
                r -= this.recalculatedChances[i];
                if (r < 0.0f) {
                    return (ItemStack)this.oreOutput.get(i);
                }
            }
            return ItemStack.field_190927_a;
        }
        
        public boolean isValid() {
            return this.isValid;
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
        
        public NBTTagCompound writeToNBT() {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74778_a("name", this.name);
            tag.func_74776_a("failChance", this.failChance);
            NBTTagList tagList = new NBTTagList();
            for (final String ore : this.ores) {
                tagList.func_74742_a((NBTBase)new NBTTagString(ore));
            }
            tag.func_74782_a("ores", (NBTBase)tagList);
            tagList = new NBTTagList();
            for (final float chance : this.chances) {
                tagList.func_74742_a((NBTBase)new NBTTagFloat(chance));
            }
            tag.func_74782_a("chances", (NBTBase)tagList);
            tagList = new NBTTagList();
            if (this.oreOutput != null) {
                for (final ItemStack output : this.oreOutput) {
                    tagList.func_74742_a((NBTBase)output.func_77955_b(new NBTTagCompound()));
                }
            }
            tag.func_74782_a("oreOutput", (NBTBase)tagList);
            tagList = new NBTTagList();
            for (final float chance : this.recalculatedChances) {
                tagList.func_74742_a((NBTBase)new NBTTagFloat(chance));
            }
            tag.func_74782_a("recalculatedChances", (NBTBase)tagList);
            tag.func_74757_a("isValid", this.isValid);
            tag.func_74783_a("dimensionWhitelist", this.dimensionWhitelist);
            tag.func_74783_a("dimensionBlacklist", this.dimensionBlacklist);
            return tag;
        }
        
        public static MineralMix readFromNBT(final NBTTagCompound tag) {
            final String name = tag.func_74779_i("name");
            final float failChance = tag.func_74760_g("failChance");
            NBTTagList tagList = tag.func_150295_c("ores", 8);
            final String[] ores = new String[tagList.func_74745_c()];
            for (int i = 0; i < ores.length; ++i) {
                ores[i] = tagList.func_150307_f(i);
            }
            tagList = tag.func_150295_c("chances", 5);
            final float[] chances = new float[tagList.func_74745_c()];
            for (int j = 0; j < chances.length; ++j) {
                chances[j] = tagList.func_150308_e(j);
            }
            tagList = tag.func_150295_c("oreOutput", 10);
            final NonNullList<ItemStack> oreOutput = (NonNullList<ItemStack>)NonNullList.func_191197_a(tagList.func_74745_c(), (Object)ItemStack.field_190927_a);
            for (int k = 0; k < oreOutput.size(); ++k) {
                oreOutput.set(k, (Object)new ItemStack(tagList.func_150305_b(k)));
            }
            tagList = tag.func_150295_c("recalculatedChances", 5);
            final float[] recalculatedChances = new float[tagList.func_74745_c()];
            for (int l = 0; l < recalculatedChances.length; ++l) {
                recalculatedChances[l] = tagList.func_150308_e(l);
            }
            final boolean isValid = tag.func_74767_n("isValid");
            final MineralMix mix = new MineralMix(name, failChance, ores, chances);
            mix.oreOutput = oreOutput;
            mix.recalculatedChances = recalculatedChances;
            mix.isValid = isValid;
            mix.dimensionWhitelist = tag.func_74759_k("dimensionWhitelist");
            mix.dimensionBlacklist = tag.func_74759_k("dimensionBlacklist");
            return mix;
        }
    }
    
    public static class MineralWorldInfo
    {
        public MineralMix mineral;
        public MineralMix mineralOverride;
        public int depletion;
        
        public NBTTagCompound writeToNBT() {
            final NBTTagCompound tag = new NBTTagCompound();
            if (this.mineral != null) {
                tag.func_74778_a("mineral", this.mineral.name);
            }
            if (this.mineralOverride != null) {
                tag.func_74778_a("mineralOverride", this.mineralOverride.name);
            }
            tag.func_74768_a("depletion", this.depletion);
            return tag;
        }
        
        public static MineralWorldInfo readFromNBT(final NBTTagCompound tag) {
            final MineralWorldInfo info = new MineralWorldInfo();
            if (tag.func_74764_b("mineral")) {
                final String s = tag.func_74779_i("mineral");
                for (final MineralMix mineral : ExcavatorHandler.mineralList.keySet()) {
                    if (s.equalsIgnoreCase(mineral.name)) {
                        info.mineral = mineral;
                    }
                }
            }
            if (tag.func_74764_b("mineralOverride")) {
                final String s = tag.func_74779_i("mineralOverride");
                for (final MineralMix mineral : ExcavatorHandler.mineralList.keySet()) {
                    if (s.equalsIgnoreCase(mineral.name)) {
                        info.mineralOverride = mineral;
                    }
                }
            }
            info.depletion = tag.func_74762_e("depletion");
            return info;
        }
    }
    
    public static class MineralSelection
    {
        private final int totalWeight;
        private final Set<Map.Entry<MineralMix, Integer>> validMinerals;
        
        public MineralSelection(final World world, final DimensionChunkCoords chunkCoords, final int radius) {
            final Set<MineralMix> surrounding = new HashSet<MineralMix>();
            for (int xx = -radius; xx <= radius; ++xx) {
                for (int zz = -radius; zz <= radius; ++zz) {
                    if (xx != 0 || zz != 0) {
                        final DimensionChunkCoords offset = chunkCoords.withOffset(xx, zz);
                        final MineralWorldInfo worldInfo = ExcavatorHandler.mineralCache.get(offset);
                        if (worldInfo != null && worldInfo.mineral != null) {
                            surrounding.add(worldInfo.mineral);
                        }
                    }
                }
            }
            int weight = 0;
            this.validMinerals = new HashSet<Map.Entry<MineralMix, Integer>>();
            for (final Map.Entry<MineralMix, Integer> e : ExcavatorHandler.mineralList.entrySet()) {
                if (e.getKey().isValid() && e.getKey().validDimension(chunkCoords.dimension) && !surrounding.contains(e.getKey())) {
                    this.validMinerals.add(e);
                    weight += e.getValue();
                }
            }
            this.totalWeight = weight;
        }
        
        public int getTotalWeight() {
            return this.totalWeight;
        }
        
        public int getRandomWeight(final Random random) {
            return Math.abs(random.nextInt() % this.totalWeight);
        }
        
        public Set<Map.Entry<MineralMix, Integer>> getMinerals() {
            return this.validMinerals;
        }
    }
}
