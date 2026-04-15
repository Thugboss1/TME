// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import net.minecraft.advancements.critereon.MinMaxBounds;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.EnterBlockTriggerInstanceExtended;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import com.bloodnbonesgaming.lib.util.data.BlockPredicate;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/enter_block", classExplaination = "These are the functions which can be called on a minecraft:enter_block criteria trigger.")
public class EnterBlockTriggerData extends CriterionTriggerData
{
    BlockPredicate blockPredicate;
    private final ItemBlockData blockData;
    
    public EnterBlockTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.blockPredicate = BlockPredicate.ANY;
        this.blockData = new ItemBlockData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        final BlockPredicate block = (this.blockPredicate == BlockPredicate.ANY) ? this.blockData.buildBlockPredicate() : this.blockPredicate;
        return new Criterion((ICriterionInstance)new EnterBlockTriggerInstanceExtended(block));
    }
    
    @ScriptMethodDocumentation(args = "ItemBlockData", usage = "block data", notes = "Sets the required block.")
    public void setBlock(final ItemBlockData data) throws Exception {
        this.blockPredicate = data.buildBlockPredicate();
    }
    
    public ItemBlockData getBlock() {
        return this.blockData;
    }
    
    public void setBlock(final String blockName) {
        this.setBlock(blockName, null);
    }
    
    public void setBlock(final String blockName, final Integer meta) {
        this.blockData.setLocation(blockName);
        this.blockData.setMeta((meta != null) ? new MinMaxBounds(Float.valueOf(meta), Float.valueOf(meta)) : MinMaxBounds.field_192516_a);
    }
    
    public void setOreDict(final String oreDict) throws Exception {
        this.blockData.setOre(oreDict);
    }
}
