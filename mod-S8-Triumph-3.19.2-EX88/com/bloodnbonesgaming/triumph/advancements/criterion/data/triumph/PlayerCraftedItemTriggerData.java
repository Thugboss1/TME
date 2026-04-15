// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data.triumph;

import net.minecraft.advancements.critereon.MinMaxBounds;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.CraftTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import net.minecraft.advancements.critereon.ItemPredicate;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;
import com.bloodnbonesgaming.triumph.advancements.criterion.data.CriterionTriggerData;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/triumph/player_crafted_item", classExplaination = "These are the functions which can be called on a triumph:player_crafted_item criteria trigger.")
public class PlayerCraftedItemTriggerData extends CriterionTriggerData
{
    ItemPredicate itemPredicate;
    private ItemBlockData itemData;
    
    public PlayerCraftedItemTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.itemPredicate = ItemPredicate.field_192495_a;
        this.itemData = new ItemBlockData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        final ItemPredicate item = (this.itemPredicate == ItemPredicate.field_192495_a) ? this.itemData.buildItemPredicate() : this.itemPredicate;
        return new Criterion((ICriterionInstance)new CraftTrigger.Instance(item));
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
}
