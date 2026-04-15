// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data.immersiveengineering;

import net.minecraft.advancements.critereon.MinMaxBounds;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import blusunrize.immersiveengineering.common.util.advancements.MultiblockTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import net.minecraft.advancements.critereon.ItemPredicate;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;
import com.bloodnbonesgaming.triumph.advancements.criterion.data.CriterionTriggerData;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/immersiveengineering/multiblock_formed", classExplaination = "These are the functions which can be called on a immersiveengineering:multiblock_formed criteria trigger. This criteria is triggered by a player forming an Immersive Engineering multiblock.")
public class MultiblockFormationTriggerData extends CriterionTriggerData
{
    private String multiblock;
    ItemPredicate itemPredicate;
    private ItemBlockData itemData;
    
    public MultiblockFormationTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.multiblock = "";
        this.itemPredicate = ItemPredicate.field_192495_a;
        this.itemData = new ItemBlockData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        final ItemPredicate item = (this.itemPredicate == ItemPredicate.field_192495_a) ? this.itemData.buildItemPredicate() : this.itemPredicate;
        return new Criterion((ICriterionInstance)new MultiblockTrigger.Instance(this.multiblock, item));
    }
    
    @ScriptMethodDocumentation(args = "ItemBlockData", usage = "item data", notes = "Sets the required item.")
    public void setItem(final ItemBlockData data) throws Exception {
        this.itemPredicate = data.buildItemPredicate();
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "multiblock id", notes = "Sets the id for the multiblock this trigger will be triggerd by the formation of.")
    public void setMultiblock(final String multiblock) {
        this.multiblock = multiblock;
    }
    
    public ItemBlockData getHammerData() {
        return this.itemData;
    }
    
    public ItemBlockData setHammer(final String itemName) {
        return this.setHammer(itemName, null);
    }
    
    public ItemBlockData setHammer(final String itemName, final Integer meta) {
        this.itemData.setLocation(itemName);
        this.itemData.setMeta((meta != null) ? new MinMaxBounds(Float.valueOf(meta), Float.valueOf(meta)) : MinMaxBounds.field_192516_a);
        return this.itemData;
    }
    
    public ItemBlockData setHammer(final String itemName, final Integer meta, final String nbt) throws Exception {
        this.itemData.setLocation(itemName);
        this.itemData.setMeta((meta != null) ? new MinMaxBounds(Float.valueOf(meta), Float.valueOf(meta)) : MinMaxBounds.field_192516_a);
        this.itemData.setNBT(nbt);
        return this.itemData;
    }
    
    public ItemBlockData setHammerOreDict(final String oreDict) throws Exception {
        this.itemData.setOre(oreDict);
        return this.itemData;
    }
}
