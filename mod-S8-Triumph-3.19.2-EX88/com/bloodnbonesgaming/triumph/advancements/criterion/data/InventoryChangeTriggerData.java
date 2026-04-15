// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import java.util.Iterator;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.InventoryChangeTriggerExtended;
import net.minecraft.advancements.Criterion;
import java.util.ArrayList;
import java.util.HashMap;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import java.util.List;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.advancements.critereon.ItemPredicate;
import java.util.Map;
import com.bloodnbonesgaming.triumph.config.data.MinMaxBoundsData;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/inventory_changed", classExplaination = "These are the functions which can be called on a minecraft:inventory_changed criteria trigger.")
public class InventoryChangeTriggerData extends CriterionTriggerData
{
    private MinMaxBoundsData occupied;
    private MinMaxBoundsData full;
    private MinMaxBoundsData empty;
    Map<ItemPredicate, MinMaxBounds> itemPredicateList;
    private List<ItemBlockData> itemDataList;
    
    public InventoryChangeTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.occupied = new MinMaxBoundsData();
        this.full = new MinMaxBoundsData();
        this.empty = new MinMaxBoundsData();
        this.itemPredicateList = new HashMap<ItemPredicate, MinMaxBounds>();
        this.itemDataList = new ArrayList<ItemBlockData>();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        return new Criterion((ICriterionInstance)new InventoryChangeTriggerExtended(this.occupied.buildBounds(), this.full.buildBounds(), this.empty.buildBounds(), this.buildItemPredicateArray()));
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max values for occupied inventory slots.")
    public void setOccupiedMinMax(final float min, final float max) {
        this.occupied.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min value for occupied inventory slots.")
    public void setOccupiedMin(final float min) {
        this.occupied.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max value for occupied inventory slots.")
    public void setOccupiedMax(final float max) {
        this.occupied.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max values for full inventory slots.")
    public void setFullMinMax(final float min, final float max) {
        this.occupied.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min value for full inventory slots.")
    public void setFullMin(final float min) {
        this.occupied.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max value for full inventory slots.")
    public void setFullMax(final float max) {
        this.occupied.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max values for empty inventory slots.")
    public void setEmptyMinMax(final float min, final float max) {
        this.occupied.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min value for empty inventory slots.")
    public void setEmptyMin(final float min) {
        this.occupied.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max value for empty inventory slots.")
    public void setEmptyMax(final float max) {
        this.occupied.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "ItemBlockData", usage = "item data", notes = "Adds a required item.")
    public void addItem(final ItemBlockData data) throws Exception {
        final MinMaxBounds count = data.count;
        data.setCount(MinMaxBounds.field_192516_a);
        this.itemPredicateList.put(data.buildItemPredicate(), count);
    }
    
    public Map<ItemPredicate, MinMaxBounds> buildItemPredicateArray() throws Exception {
        final Map<ItemPredicate, MinMaxBounds> map = new HashMap<ItemPredicate, MinMaxBounds>();
        for (final ItemBlockData data : this.itemDataList) {
            final MinMaxBounds count = data.count;
            data.setCount(MinMaxBounds.field_192516_a);
            map.put(data.buildItemPredicate(), count);
        }
        map.putAll(this.itemPredicateList);
        return map;
    }
    
    public ItemBlockData addItem() {
        final ItemBlockData data = new ItemBlockData();
        this.itemDataList.add(data);
        return data;
    }
    
    public ItemBlockData addItem(final String itemName) {
        return this.addItem(itemName, null);
    }
    
    public ItemBlockData addItem(final String itemName, final Integer meta) {
        final ItemBlockData data = new ItemBlockData();
        this.itemDataList.add(data);
        data.setLocation(itemName);
        data.setMeta((meta != null) ? new MinMaxBounds(Float.valueOf(meta), Float.valueOf(meta)) : MinMaxBounds.field_192516_a);
        return data;
    }
    
    public ItemBlockData addItem(final String itemName, final Integer meta, final String nbt) throws Exception {
        final ItemBlockData data = new ItemBlockData();
        this.itemDataList.add(data);
        data.setLocation(itemName);
        data.setMeta((meta != null) ? new MinMaxBounds(Float.valueOf(meta), Float.valueOf(meta)) : MinMaxBounds.field_192516_a);
        data.setNBT(nbt);
        return data;
    }
    
    public ItemBlockData addOreDict(final String oreDict) throws Exception {
        final ItemBlockData data = new ItemBlockData();
        this.itemDataList.add(data);
        data.setOre(oreDict);
        return data;
    }
    
    public ItemBlockData setItem() {
        return this.addItem();
    }
    
    public ItemBlockData setItem(final String itemName) {
        return this.addItem(itemName);
    }
    
    public ItemBlockData setItem(final String itemName, final Integer meta) {
        return this.addItem(itemName, meta);
    }
}
