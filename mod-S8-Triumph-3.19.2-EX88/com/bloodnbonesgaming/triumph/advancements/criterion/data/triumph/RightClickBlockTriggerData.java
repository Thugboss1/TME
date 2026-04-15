// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data.triumph;

import com.bloodnbonesgaming.lib.util.script.ArgType;
import com.bloodnbonesgaming.lib.util.script.ScriptArgs;
import net.minecraft.advancements.critereon.MinMaxBounds;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.LocationPredicate;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.RightClickBlockTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.LocationData;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import net.minecraft.util.EnumFacing;
import com.bloodnbonesgaming.lib.util.data.BlockPredicate;
import net.minecraft.advancements.critereon.ItemPredicate;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;
import com.bloodnbonesgaming.triumph.advancements.criterion.data.CriterionTriggerData;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/triumph/right_click_block", classExplaination = "These are the functions which can be called on a triumph:right_click_block criteria trigger. This criteria is triggered by a player right clicking a block.")
public class RightClickBlockTriggerData extends CriterionTriggerData
{
    ItemPredicate itemPredicate;
    BlockPredicate blockPredicate;
    private EnumFacing face;
    private final ItemBlockData blockData;
    private final LocationData locationData;
    private final ItemBlockData itemData;
    private final LocationData hitData;
    
    public RightClickBlockTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.itemPredicate = ItemPredicate.field_192495_a;
        this.blockPredicate = BlockPredicate.ANY;
        this.face = null;
        this.blockData = new ItemBlockData();
        this.locationData = new LocationData();
        this.itemData = new ItemBlockData();
        this.hitData = new LocationData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        final BlockPredicate block = (this.blockPredicate == BlockPredicate.ANY) ? this.blockData.buildBlockPredicate() : this.blockPredicate;
        final ItemPredicate item = (this.itemPredicate == ItemPredicate.field_192495_a) ? this.itemData.buildItemPredicate() : this.itemPredicate;
        return new Criterion((ICriterionInstance)new RightClickBlockTrigger.Instance(block, this.locationData.buildLocationPredicate(), item, this.face, this.hitData.buildLocationPredicate()));
    }
    
    @ScriptMethodDocumentation(args = "ItemBlockData", usage = "item data", notes = "Sets the required item.")
    public void setItem(final ItemBlockData data) throws Exception {
        this.itemPredicate = data.buildItemPredicate();
    }
    
    @ScriptMethodDocumentation(args = "ItemBlockData", usage = "block data", notes = "Sets the required block.")
    public void setBlock(final ItemBlockData data) throws Exception {
        this.blockPredicate = data.buildBlockPredicate();
    }
    
    public void setFace(final String face) {
        this.face = EnumFacing.valueOf(face.toUpperCase());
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
    
    public void setBlockOreDict(final String oreDict) throws Exception {
        this.blockData.setOre(oreDict);
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the LocationData object so functions can be called on it.")
    public LocationData getLocationData() {
        return this.locationData;
    }
    
    @ScriptArgs(args = { ArgType.NON_NULL_BIOME_ID })
    @ScriptMethodDocumentation(usage = "biome id", notes = "Sets the biome id. Can be an int or String.")
    public void setBiome(final int id) {
        this.locationData.setBiome(id);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "feature id", notes = "Sets the feature id. Used for things like structures.")
    public void setFeature(final String feature) {
        this.locationData.setFeature(feature);
    }
    
    @ScriptMethodDocumentation(args = "int", usage = "dimension id", notes = "Sets the dimension id.")
    public void setDimID(final int dimID) {
        this.locationData.setDimID(dimID);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "WorldType id", notes = "Sets the WorldType id.")
    public void setWorldType(final String worldType) {
        this.locationData.setWorldType(worldType);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "generator string", notes = "Sets the generator options string.")
    public void setGeneratorOptions(final String generatorOptions) {
        this.locationData.setGeneratorOptions(generatorOptions);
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
    
    public ItemBlockData setItem(final String itemName, final Integer meta, final String nbt) throws Exception {
        this.itemData.setLocation(itemName);
        this.itemData.setMeta((meta != null) ? new MinMaxBounds(Float.valueOf(meta), Float.valueOf(meta)) : MinMaxBounds.field_192516_a);
        this.itemData.setNBT(nbt);
        return this.itemData;
    }
    
    public void setItemOreDict(final String oreDict) throws Exception {
        this.itemData.setOre(oreDict);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max X coordinates for the interaction location on the block.")
    public void setHitXMinMax(final float min, final float max) {
        this.hitData.setXMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min X coordinate for the interaction location on the block.")
    public void setHitXMin(final float min) {
        this.hitData.setXMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max X coordinate for the interaction location on the block.")
    public void setHitXMax(final float max) {
        this.hitData.setXMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max Y coordinates for the interaction location on the block.")
    public void setHitYMinMax(final float min, final float max) {
        this.hitData.setYMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min Y coordinate for the interaction location on the block.")
    public void setHitYMin(final float min) {
        this.hitData.setYMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max Y coordinate for the interaction location on the block.")
    public void setHitYMax(final float max) {
        this.hitData.setYMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max Z coordinates for the interaction location on the block.")
    public void setHitZMinMax(final float min, final float max) {
        this.hitData.setZMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min Z coordinate for the interaction location on the block.")
    public void setHitZMin(final float min) {
        this.hitData.setZMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max Z coordinate for the interaction location on the block.")
    public void setHitZMax(final float max) {
        this.hitData.setZMax(max);
    }
}
