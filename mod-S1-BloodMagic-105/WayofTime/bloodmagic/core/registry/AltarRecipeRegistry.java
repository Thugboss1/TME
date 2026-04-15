// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.core.registry;

import org.apache.commons.lang3.builder.ToStringBuilder;
import java.util.Collections;
import java.util.Map;
import com.google.common.collect.HashBiMap;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Iterator;
import WayofTime.bloodmagic.altar.AltarTier;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.util.BMLog;
import WayofTime.bloodmagic.util.ItemStackWrapper;
import java.util.List;
import com.google.common.collect.BiMap;

public class AltarRecipeRegistry
{
    private static BiMap<List<ItemStackWrapper>, AltarRecipe> recipes;
    
    public static void registerRecipe(final AltarRecipe altarRecipe) {
        if (!AltarRecipeRegistry.recipes.containsValue((Object)altarRecipe) && altarRecipe.getInput().size() > 0) {
            AltarRecipeRegistry.recipes.put((Object)altarRecipe.getInput(), (Object)altarRecipe);
        }
        else {
            BMLog.DEFAULT.error("Error adding altar recipe for input [{}].", altarRecipe.toString());
        }
    }
    
    public static void registerFillRecipe(final ItemStack orbStack, final AltarTier tier, final int maxForOrb, final int consumeRate, final int drainRate) {
        registerRecipe(new AltarRecipe(orbStack, orbStack, tier, maxForOrb, consumeRate, drainRate, true));
    }
    
    public static void removeRecipe(final AltarRecipe altarRecipe) {
        AltarRecipeRegistry.recipes.remove((Object)altarRecipe.getInput());
    }
    
    public static AltarRecipe getRecipeForInput(final List<ItemStack> input) {
        final List<ItemStackWrapper> wrapperList = ItemStackWrapper.toWrapperList(input);
        if (AltarRecipeRegistry.recipes.keySet().contains(wrapperList)) {
            return (AltarRecipe)AltarRecipeRegistry.recipes.get((Object)wrapperList);
        }
        return null;
    }
    
    public static AltarRecipe getRecipeForInput(final ItemStack input) {
        for (final AltarRecipe recipe : AltarRecipeRegistry.recipes.values()) {
            if (recipe.doesRequiredItemMatch(input, recipe.getMinTier())) {
                return recipe;
            }
        }
        return null;
    }
    
    public static AltarRecipe getRecipeForInput(final String input) {
        return getRecipeForInput((List<ItemStack>)OreDictionary.getOres(input));
    }
    
    public static BiMap<List<ItemStackWrapper>, AltarRecipe> getRecipes() {
        return (BiMap<List<ItemStackWrapper>, AltarRecipe>)HashBiMap.create((Map)AltarRecipeRegistry.recipes);
    }
    
    static {
        AltarRecipeRegistry.recipes = (BiMap<List<ItemStackWrapper>, AltarRecipe>)HashBiMap.create();
    }
    
    public static class AltarRecipe
    {
        private final List<ItemStackWrapper> input;
        private final ItemStack output;
        private final AltarTier minTier;
        private final int syphon;
        private final int consumeRate;
        private final int drainRate;
        private final boolean fillable;
        
        public AltarRecipe(final List<ItemStack> input, final ItemStack output, final AltarTier minTier, final int syphon, final int consumeRate, final int drainRate, final boolean fillable) {
            this.input = ItemStackWrapper.toWrapperList(input);
            this.output = output;
            this.minTier = minTier;
            this.syphon = ((syphon < 0) ? (-syphon) : syphon);
            this.consumeRate = ((consumeRate < 0) ? (-consumeRate) : consumeRate);
            this.drainRate = ((drainRate < 0) ? (-drainRate) : drainRate);
            this.fillable = fillable;
        }
        
        public AltarRecipe(final List<ItemStack> input, final ItemStack output, final AltarTier minTier, final int syphon, final int consumeRate, final int drainRate) {
            this(input, output, minTier, syphon, consumeRate, drainRate, false);
        }
        
        public AltarRecipe(final ItemStack input, final ItemStack output, final AltarTier minTier, final int syphon, final int consumeRate, final int drainRate, final boolean fillable) {
            this(Collections.singletonList(input), output, minTier, syphon, consumeRate, drainRate, fillable);
        }
        
        public AltarRecipe(final ItemStack input, final ItemStack output, final AltarTier minTier, final int syphon, final int consumeRate, final int drainRate) {
            this(Collections.singletonList(input), output, minTier, syphon, consumeRate, drainRate, false);
        }
        
        public AltarRecipe(final String inputEntry, final ItemStack output, final AltarTier minTier, final int syphon, final int consumeRate, final int drainRate, final boolean fillable) {
            this((List<ItemStack>)((OreDictionary.doesOreNameExist(inputEntry) && OreDictionary.getOres(inputEntry).size() > 0) ? OreDictionary.getOres(inputEntry) : Collections.emptyList()), output, minTier, syphon, consumeRate, drainRate, fillable);
        }
        
        public AltarRecipe(final String inputEntry, final ItemStack output, final AltarTier minTier, final int syphon, final int consumeRate, final int drainRate) {
            this((List<ItemStack>)((OreDictionary.doesOreNameExist(inputEntry) && OreDictionary.getOres(inputEntry).size() > 0) ? OreDictionary.getOres(inputEntry) : Collections.emptyList()), output, minTier, syphon, consumeRate, drainRate, false);
        }
        
        public boolean doesRequiredItemMatch(final ItemStack comparedStack, final AltarTier tierCheck) {
            if (comparedStack == null || this.input == null) {
                return false;
            }
            if (tierCheck.ordinal() < this.minTier.ordinal()) {
                return false;
            }
            for (final ItemStackWrapper stack : this.input) {
                if (comparedStack.func_77969_a(stack.toStack())) {
                    return true;
                }
                if (comparedStack.func_77973_b() == stack.item && stack.meta == 32767) {
                    return true;
                }
            }
            return false;
        }
        
        public List<ItemStackWrapper> getInput() {
            return this.input;
        }
        
        public ItemStack getOutput() {
            return this.output;
        }
        
        public AltarTier getMinTier() {
            return this.minTier;
        }
        
        public int getSyphon() {
            return this.syphon;
        }
        
        public int getConsumeRate() {
            return this.consumeRate;
        }
        
        public int getDrainRate() {
            return this.drainRate;
        }
        
        public boolean isFillable() {
            return this.fillable;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof AltarRecipe)) {
                return false;
            }
            final AltarRecipe that = (AltarRecipe)o;
            if (this.syphon != that.syphon) {
                return false;
            }
            if (this.consumeRate != that.consumeRate) {
                return false;
            }
            if (this.drainRate != that.drainRate) {
                return false;
            }
            if (this.fillable != that.fillable) {
                return false;
            }
            Label_0108: {
                if (this.input != null) {
                    if (this.input.equals(that.input)) {
                        break Label_0108;
                    }
                }
                else if (that.input == null) {
                    break Label_0108;
                }
                return false;
            }
            if (this.output != null) {
                if (this.output.equals(that.output)) {
                    return this.minTier == that.minTier;
                }
            }
            else if (that.output == null) {
                return this.minTier == that.minTier;
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            int result = (this.input != null) ? this.input.hashCode() : 0;
            result = 31 * result + ((this.output != null) ? this.output.hashCode() : 0);
            result = 31 * result + ((this.minTier != null) ? this.minTier.hashCode() : 0);
            result = 31 * result + this.syphon;
            result = 31 * result + this.consumeRate;
            result = 31 * result + this.drainRate;
            result = 31 * result + (this.fillable ? 1 : 0);
            return result;
        }
        
        @Override
        public String toString() {
            return new ToStringBuilder((Object)this).append("input", (Object)this.input).append("output", (Object)this.output).append("minTier", (Object)this.minTier).append("syphon", this.syphon).append("consumeRate", this.consumeRate).append("drainRate", this.drainRate).append("fillable", this.fillable).toString();
        }
    }
}
