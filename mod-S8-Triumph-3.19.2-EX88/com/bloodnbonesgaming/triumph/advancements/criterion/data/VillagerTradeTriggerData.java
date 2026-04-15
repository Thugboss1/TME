// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import net.minecraft.advancements.critereon.MinMaxBounds;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.VillagerTradeTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import net.minecraft.advancements.critereon.ItemPredicate;
import com.bloodnbonesgaming.triumph.config.data.EntityData;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/villager_trade", classExplaination = "These are the functions which can be called on a minecraft:villager_trade criteria trigger.")
public class VillagerTradeTriggerData extends CriterionTriggerData
{
    private final EntityData entityData;
    ItemPredicate itemPredicate;
    private ItemBlockData itemData;
    
    public VillagerTradeTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.entityData = new EntityData();
        this.itemPredicate = ItemPredicate.field_192495_a;
        this.itemData = new ItemBlockData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        final ItemPredicate item = (this.itemPredicate == ItemPredicate.field_192495_a) ? this.itemData.buildItemPredicate() : this.itemPredicate;
        return new Criterion((ICriterionInstance)new VillagerTradeTrigger.Instance(this.entityData.buildPredicate(), item));
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the EntityData object so functions can be called on it.")
    public EntityData getEntityData() {
        return this.entityData;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "entity type", notes = "Sets the entity type.")
    public void setEntityType(final String type) {
        this.entityData.setType(type);
    }
    
    @ScriptMethodDocumentation(args = "ItemBlockData", usage = "item data", notes = "Sets the required item that must be traded for from the villager.")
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
}
