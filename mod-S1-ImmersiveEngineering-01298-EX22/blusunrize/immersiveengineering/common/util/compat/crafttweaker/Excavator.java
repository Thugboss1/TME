// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.crafttweaker;

import java.util.HashMap;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import java.util.Map;
import java.util.ArrayList;
import java.util.Iterator;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.Excavator")
public class Excavator
{
    @ZenMethod
    public static void addMineral(final String name, final int mineralWeight, final double failChance, final String[] ores, final double[] chances, @Optional final int[] dimensionWhitelist, @Optional final boolean blacklist) {
        final float[] fChances = new float[chances.length];
        for (int i = 0; i < chances.length; ++i) {
            fChances[i] = (float)chances[i];
        }
        CraftTweakerAPI.apply((IAction)new AddMineral(name, mineralWeight, (float)failChance, ores, fChances, dimensionWhitelist, blacklist));
    }
    
    @ZenMethod
    public static void removeMineral(final String name) {
        CraftTweakerAPI.apply((IAction)new RemoveMineral(name));
    }
    
    @ZenMethod
    public static MTMineralMix getMineral(final String name) {
        for (final ExcavatorHandler.MineralMix mix : ExcavatorHandler.mineralList.keySet()) {
            if (mix.name.equalsIgnoreCase(name)) {
                return new MTMineralMix(mix, ExcavatorHandler.mineralList.get(mix));
            }
        }
        return null;
    }
    
    private static class AddMineral implements IAction
    {
        private final String name;
        private final int mineralWeight;
        private final float failChance;
        private final String[] ores;
        private final float[] chances;
        private final int[] dimensions;
        private final boolean blacklist;
        ExcavatorHandler.MineralMix mineral;
        
        public AddMineral(final String name, final int mineralWeight, final float failChance, final String[] ores, final float[] chances, final int[] dimensions, final boolean blacklist) {
            this.name = name;
            this.mineralWeight = mineralWeight;
            this.failChance = failChance;
            this.ores = ores;
            this.chances = chances;
            this.dimensions = dimensions;
            this.blacklist = blacklist;
        }
        
        public void apply() {
            this.mineral = ExcavatorHandler.addMineral(this.name, this.mineralWeight, this.failChance, this.ores, this.chances);
            if (this.dimensions != null) {
                if (this.blacklist) {
                    this.mineral.dimensionBlacklist = this.dimensions;
                }
                else {
                    this.mineral.dimensionWhitelist = this.dimensions;
                }
            }
        }
        
        public String describe() {
            return "Adding MineralMix: " + this.name + " with weight " + this.mineralWeight;
        }
    }
    
    private static class RemoveMineral implements IAction
    {
        private final String name;
        ArrayList<ExcavatorHandler.MineralMix> mix;
        ArrayList<Integer> weight;
        
        public RemoveMineral(final String name) {
            this.name = name;
            this.mix = new ArrayList<ExcavatorHandler.MineralMix>();
            this.weight = new ArrayList<Integer>();
        }
        
        public void apply() {
            this.mix.clear();
            this.weight.clear();
            final Iterator<Map.Entry<ExcavatorHandler.MineralMix, Integer>> it = ExcavatorHandler.mineralList.entrySet().iterator();
            while (it.hasNext()) {
                final Map.Entry<ExcavatorHandler.MineralMix, Integer> e = it.next();
                if (e.getKey().name.equalsIgnoreCase(this.name) && !this.mix.contains(e.getKey())) {
                    this.mix.add(e.getKey());
                    this.weight.add(e.getValue());
                    it.remove();
                }
            }
        }
        
        public String describe() {
            return "Removing MineralMix: " + this.name;
        }
    }
    
    @ZenClass("mods.immersiveengineering.MineralMix")
    public static class MTMineralMix
    {
        ExcavatorHandler.MineralMix mix;
        int weight;
        
        public MTMineralMix(final ExcavatorHandler.MineralMix mix, final int weight) {
            this.mix = mix;
            this.weight = weight;
        }
        
        @ZenGetter("failChance")
        public double getFailChance() {
            return this.mix.failChance;
        }
        
        @ZenSetter("failChance")
        public void setFailChance(final double chance) {
            this.mix.failChance = (float)chance;
        }
        
        @ZenMethod
        public void addOre(final String ore, final double chance) {
            final String[] newOres = new String[this.mix.ores.length + 1];
            final float[] newChances = new float[newOres.length];
            System.arraycopy(this.mix.ores, 0, newOres, 0, this.mix.ores.length);
            System.arraycopy(this.mix.chances, 0, newChances, 0, this.mix.chances.length);
            newOres[this.mix.ores.length] = ore;
            newChances[this.mix.ores.length] = (float)chance;
            this.mix.ores = newOres;
            this.mix.chances = newChances;
        }
        
        @ZenMethod
        public void removeOre(final String ore) {
            final HashMap<String, Float> map = new HashMap<String, Float>();
            for (int i = 0; i < this.mix.ores.length; ++i) {
                map.put(this.mix.ores[i], this.mix.chances[i]);
            }
            map.remove(ore);
            this.mix.ores = new String[map.size()];
            this.mix.chances = new float[map.size()];
            int i = 0;
            for (final Map.Entry<String, Float> e : map.entrySet()) {
                this.mix.ores[i] = e.getKey();
                this.mix.chances[i] = e.getValue();
                ++i;
            }
        }
    }
}
