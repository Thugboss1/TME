// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import net.minecraft.advancements.critereon.MinMaxBounds;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.EnchantedItemTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.MinMaxBoundsData;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import net.minecraft.advancements.critereon.ItemPredicate;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/enchanted_item", classExplaination = "These are the functions which can be called on a minecraft:enchanted_item criteria trigger.")
public class EnchantedItemTriggerData extends CriterionTriggerData
{
    ItemPredicate itemPredicate;
    private ItemBlockData itemData;
    private MinMaxBoundsData levels;
    
    public EnchantedItemTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.itemPredicate = ItemPredicate.field_192495_a;
        this.itemData = new ItemBlockData();
        this.levels = new MinMaxBoundsData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        final ItemPredicate item = (this.itemPredicate == ItemPredicate.field_192495_a) ? this.itemData.buildItemPredicate() : this.itemPredicate;
        return new Criterion((ICriterionInstance)new EnchantedItemTrigger.Instance(item, this.levels.buildBounds()));
    }
    
    @ScriptMethodDocumentation(args = "ItemBlockData", usage = "item data", notes = "Sets the required item.")
    public void setItem(final ItemBlockData data) throws Exception {
        this.itemPredicate = data.buildItemPredicate();
    }
    
    public ItemBlockData getItemData() {
        return this.itemData;
    }
    
    public void setItem(final String itemName) {
        this.setItem(itemName, null);
    }
    
    public void setItem(final String itemName, final Integer meta) {
        this.itemData.setLocation(itemName);
        this.itemData.setMeta((meta != null) ? new MinMaxBounds(Float.valueOf(meta), Float.valueOf(meta)) : MinMaxBounds.field_192516_a);
    }
    
    public void setOreDict(final String oreDict) throws Exception {
        this.itemData.setOre(oreDict);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max level for the enchantment.")
    public void setLevelsMinMax(final float min, final float max) {
        this.levels.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min level for the enchantment.")
    public void setLevelsMin(final float min) {
        this.levels.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max level for the enchantment.")
    public void setLevelsMax(final float max) {
        this.levels.setMax(max);
    }
}
