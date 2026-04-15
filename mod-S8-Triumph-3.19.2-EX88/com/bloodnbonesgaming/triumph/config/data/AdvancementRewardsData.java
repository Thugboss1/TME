// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import net.minecraft.advancements.critereon.MinMaxBounds;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.Iterator;
import com.bloodnbonesgaming.triumph.advancements.rewards.ExtendedAdvancementRewards;
import net.minecraft.command.FunctionObject;
import net.minecraft.advancements.AdvancementRewards;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import com.bloodnbonesgaming.triumph.advancements.rewards.SkillableReward;
import net.minecraft.item.ItemStack;
import java.util.List;

public class AdvancementRewardsData
{
    private int experience;
    private List<String> functions;
    private List<ItemStack> itemRewards;
    private List<String> recipes;
    private List<SkillableReward> skillable;
    private List<ResourceLocation> lootTables;
    
    public AdvancementRewardsData() {
        this.functions = new ArrayList<String>();
        this.itemRewards = new ArrayList<ItemStack>();
        this.recipes = new ArrayList<String>();
        this.skillable = new ArrayList<SkillableReward>();
        this.lootTables = new ArrayList<ResourceLocation>();
    }
    
    public AdvancementRewards buildAdvancementRewards() throws Exception {
        final List<FunctionObject.CacheableFunction> functionObjs = new ArrayList<FunctionObject.CacheableFunction>();
        for (final String function : this.functions) {
            functionObjs.add(new FunctionObject.CacheableFunction(new ResourceLocation(function)));
        }
        return new ExtendedAdvancementRewards(this.experience, this.lootTables.toArray(new ResourceLocation[0]), this.buildRecipeRewards(), functionObjs, this.itemRewards, this.skillable);
    }
    
    public ResourceLocation[] buildRecipeRewards() {
        final ResourceLocation[] array = new ResourceLocation[this.recipes.size()];
        for (int i = 0; i < array.length; ++i) {
            array[i] = new ResourceLocation((String)this.recipes.get(i));
        }
        return array;
    }
    
    public void addLootTable(final ResourceLocation table) {
        this.lootTables.add(table);
    }
    
    public void addSkillable(final String skill, final int levels) {
        this.skillable.add(new SkillableReward(skill, levels));
    }
    
    public void addRecipe(final String recipe) throws Exception {
        if (ForgeRegistries.RECIPES.containsKey(new ResourceLocation(recipe))) {
            this.recipes.add(recipe);
            return;
        }
        throw new Exception("No recipe exists with the id " + recipe);
    }
    
    public void setItem(final ItemBlockData item) throws Exception {
        this.addItem(item);
    }
    
    public void setItem(final String itemName) throws Exception {
        this.setItem(itemName, 0);
    }
    
    public void setItem(final String itemName, final int meta) throws Exception {
        this.setItem(itemName, meta, 1);
    }
    
    public void setItem(final String itemName, final int meta, final int amount) throws Exception {
        final ItemBlockData data = new ItemBlockData();
        data.setLocation(itemName);
        data.setMeta(new MinMaxBounds(Float.valueOf(meta), Float.valueOf(meta)));
        data.setCount(new MinMaxBounds(Float.valueOf(amount), Float.valueOf(amount)));
        this.itemRewards.add(data.buildItemStack());
    }
    
    public void setItem(final String itemName, final int meta, final int amount, final String nbtString) throws Exception {
        final ItemBlockData data = new ItemBlockData();
        data.setLocation(itemName);
        data.setMeta(new MinMaxBounds(Float.valueOf(meta), Float.valueOf(meta)));
        data.setCount(new MinMaxBounds(Float.valueOf(amount), Float.valueOf(amount)));
        data.setNBT(nbtString);
        this.itemRewards.add(data.buildItemStack());
    }
    
    public void addItem(final ItemBlockData data) throws Exception {
        this.itemRewards.add(data.buildItemStack());
    }
    
    public void addFunction(final String function) {
        this.functions.add(function);
    }
    
    public void setExperience(final int experience) {
        this.experience = experience;
    }
}
