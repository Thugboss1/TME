// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import net.minecraft.advancements.critereon.MinMaxBounds;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.ItemDurabilityTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.MinMaxBoundsData;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import net.minecraft.advancements.critereon.ItemPredicate;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/item_durability_changed", classExplaination = "These are the functions which can be called on a minecraft:item_durability_changed criteria trigger.")
public class ItemDurabilityTriggerData extends CriterionTriggerData
{
    ItemPredicate itemPredicate;
    private ItemBlockData itemData;
    private MinMaxBoundsData durability;
    private MinMaxBoundsData delta;
    
    public ItemDurabilityTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.itemPredicate = ItemPredicate.field_192495_a;
        this.itemData = new ItemBlockData();
        this.durability = new MinMaxBoundsData();
        this.delta = new MinMaxBoundsData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        final ItemPredicate item = (this.itemPredicate == ItemPredicate.field_192495_a) ? this.itemData.buildItemPredicate() : this.itemPredicate;
        return new Criterion((ICriterionInstance)new ItemDurabilityTrigger.Instance(item, this.durability.buildBounds(), this.delta.buildBounds()));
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
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max item durability.")
    public void setDurabilityMinMax(final float min, final float max) {
        this.durability.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min item durability.")
    public void setDurabilityMin(final float min) {
        this.durability.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max item durability.")
    public void setDurabilityMax(final float max) {
        this.durability.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max delta.")
    public void setDeltaMinMax(final float min, final float max) {
        this.delta.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min delta.")
    public void setDeltaMin(final float min) {
        this.delta.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max delta.")
    public void setDeltaMax(final float max) {
        this.delta.setMax(max);
    }
}
